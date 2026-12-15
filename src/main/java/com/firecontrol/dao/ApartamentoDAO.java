package com.firecontrol.dao;

import com.firecontrol.config.DatabaseConnection;
import com.firecontrol.model.Apartamento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApartamentoDAO {
    public void registrar(Apartamento a) throws SQLException {
        String sqlApartamento = "INSERT INTO apartamento " +
            "(numero, torre, estado, nombre_residente, telefono_residente) VALUES (?, ?, ?, ?, ?)";
        String sqlDispositivo = "INSERT INTO dispositivo " +
            "(tipo, serial, estado, fecha_instalacion, id_apartamento) VALUES (?, ?, ?, NOW(), ?)";

        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement apartamentoStmt = connection.prepareStatement(sqlApartamento, Statement.RETURN_GENERATED_KEYS)) {
                apartamentoStmt.setString(1, a.getNumero());
                apartamentoStmt.setString(2, a.getTorre());
                apartamentoStmt.setString(3, a.getEstado());
                apartamentoStmt.setString(4, a.getResidente());
                apartamentoStmt.setString(5, a.getTelefono());
                apartamentoStmt.executeUpdate();

                try (ResultSet keys = apartamentoStmt.getGeneratedKeys()) {
                    if (!keys.next()) throw new SQLException("No fue posible obtener el identificador del apartamento.");
                    int idApartamento = keys.getInt(1);
                    try (PreparedStatement dispositivoStmt = connection.prepareStatement(sqlDispositivo)) {
                        dispositivoStmt.setString(1, a.getTipoDispositivo());
                        dispositivoStmt.setString(2, a.getCodigoDispositivo());
                        dispositivoStmt.setString(3, a.getEstado());
                        dispositivoStmt.setInt(4, idApartamento);
                        dispositivoStmt.executeUpdate();
                    }
                }
                connection.commit();
            } catch (SQLException ex) {
                connection.rollback();
                throw ex;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public List<Apartamento> listar() throws SQLException {
        String sql = "SELECT a.id_apartamento, a.torre, a.numero, a.nombre_residente, " +
            "a.telefono_residente, a.estado, d.serial, d.tipo, d.estado AS estado_dispositivo " +
            "FROM apartamento a LEFT JOIN dispositivo d ON d.id_apartamento = a.id_apartamento " +
            "ORDER BY a.torre, a.numero";
        List<Apartamento> resultado = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Apartamento a = new Apartamento();
                a.setId(rs.getInt("id_apartamento"));
                a.setTorre(rs.getString("torre"));
                a.setNumero(rs.getString("numero"));
                a.setResidente(rs.getString("nombre_residente"));
                a.setTelefono(rs.getString("telefono_residente"));
                a.setEstado(rs.getString("estado"));
                a.setCodigoDispositivo(rs.getString("serial"));
                a.setTipoDispositivo(rs.getString("tipo"));
                a.setEstadoDispositivo(rs.getString("estado_dispositivo"));
                resultado.add(a);
            }
        }
        return resultado;
    }
}
