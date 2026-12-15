package com.duoc.floristeriayvivero.Dao;

import com.duoc.floristeriayvivero.DataBase.ConexionDB;
import com.duoc.floristeriayvivero.Model.Arbusto;
import com.duoc.floristeriayvivero.Model.Flor;
import com.duoc.floristeriayvivero.Model.Planta;
import com.duoc.floristeriayvivero.Model.PlantaFrutal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PlantaDaoImpl implements PlantaDao {

    private static final String COLUMNAS =
            "id, tiene_maceta, descripcion, altura_cm, precio, " +
                    "es_perfumada, tipo_flor, tiene_espinas, tipo_arbusto, " +
                    "tipo_fruta, esta_en_produccion, meses_para_cosecha, diametro_tronco_cm, tipo_planta";

    private static final String SQL_LISTAR =
            "SELECT " + COLUMNAS + " FROM plantas ORDER BY id";

    private static final String SQL_BUSCAR_ID =
            "SELECT " + COLUMNAS + " FROM plantas WHERE id = ?";

    private static final String SQL_CREAR =
            "INSERT INTO plantas (tiene_maceta, descripcion, altura_cm, precio, " +
                    "es_perfumada, tipo_flor, tiene_espinas, tipo_arbusto, " +
                    "tipo_fruta, esta_en_produccion, meses_para_cosecha, diametro_tronco_cm, tipo_planta) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE plantas SET tiene_maceta = ?, descripcion = ?, altura_cm = ?, precio = ?, " +
                    "es_perfumada = ?, tipo_flor = ?, tiene_espinas = ?, tipo_arbusto = ?, " +
                    "tipo_fruta = ?, esta_en_produccion = ?, meses_para_cosecha = ?, diametro_tronco_cm = ?, tipo_planta = ? " +
                    "WHERE id = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM plantas WHERE id = ?";

    @Override
    public List<Planta> obtenerPlantas() throws PlantaDaoException {
        List<Planta> lista = new ArrayList<>();
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearPlanta(rs));
            }
        } catch (SQLException e) {
            throw new PlantaDaoException("Error al listar plantas: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Planta obtenerPlantaPorId(Long id) throws PlantaDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_ID)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearPlanta(rs);
                }
            }
        } catch (SQLException e) {
            throw new PlantaDaoException("Error al buscar planta por ID: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public void crearPlanta(Planta planta) throws PlantaDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_CREAR)) {

            cargarParametros(ps, planta);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PlantaDaoException("Error al crear planta: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizarPlanta(Long id, Planta planta) throws PlantaDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)) {

            cargarParametros(ps, planta);
            ps.setLong(14, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PlantaDaoException("Error al actualizar planta: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminarPlantaPorId(Long id) throws PlantaDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PlantaDaoException("Error al eliminar planta: " + e.getMessage(), e);
        }
    }

    private void cargarParametros(PreparedStatement ps, Planta planta) throws SQLException {
        ps.setBoolean(1, planta.getTieneMaceta());
        ps.setString(2, planta.getDescripcion());
        ps.setDouble(3, planta.getAlturaCm());
        ps.setDouble(4, planta.getPrecio());

        if (planta instanceof Flor f) {
            ps.setBoolean(5, f.getEsPerfumada());
            ps.setString(6, f.getTipoFlor());
            ps.setBoolean(7, false);
            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.VARCHAR);
            ps.setBoolean(10, false);
            ps.setNull(11, Types.INTEGER);
            ps.setNull(12, Types.DOUBLE);
            ps.setString(13, "flor");
        } else if (planta instanceof Arbusto a) {
            ps.setBoolean(5, false);
            ps.setNull(6, Types.VARCHAR);
            ps.setBoolean(7, a.getTieneEspinas());
            ps.setString(8, a.getTipoArbusto());
            ps.setNull(9, Types.VARCHAR);
            ps.setBoolean(10, false);
            ps.setNull(11, Types.INTEGER);
            ps.setNull(12, Types.DOUBLE);
            ps.setString(13, "arbusto");
        } else if (planta instanceof PlantaFrutal pf) {
            ps.setBoolean(5, false);
            ps.setNull(6, Types.VARCHAR);
            ps.setBoolean(7, false);
            ps.setNull(8, Types.VARCHAR);
            ps.setString(9, pf.getTipoFruta());
            ps.setBoolean(10, pf.getEstaEnProduccion());
            ps.setInt(11, pf.getMesesParaCosecha());
            ps.setDouble(12, pf.getDiametroTroncoCm());
            ps.setString(13, "frutal");
        }
    }

    private Planta mapearPlanta(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        boolean tieneMaceta = rs.getBoolean("tiene_maceta");
        String descripcion = rs.getString("descripcion");
        double alturaCm = rs.getDouble("altura_cm");
        double precio = rs.getDouble("precio");
        String tipoPlanta = rs.getString("tipo_planta");

        if ("flor".equalsIgnoreCase(tipoPlanta)) {
            boolean esPerfumada = rs.getBoolean("es_perfumada");
            String tipoFlor = rs.getString("tipo_flor");
            return new Flor(id, tieneMaceta, descripcion, alturaCm, precio, esPerfumada, tipoFlor);
        } else if ("arbusto".equalsIgnoreCase(tipoPlanta)) {
            boolean tieneEspinas = rs.getBoolean("tiene_espinas");
            String tipoArbusto = rs.getString("tipo_arbusto");
            return new Arbusto(id, tieneMaceta, descripcion, alturaCm, precio, tieneEspinas, tipoArbusto);
        } else {
            String tipoFruta = rs.getString("tipo_fruta");
            boolean estaEnProduccion = rs.getBoolean("esta_en_produccion");
            int mesesParaCosecha = rs.getInt("meses_para_cosecha");
            double diametroTroncoCm = rs.getDouble("diametro_tronco_cm");
            return new PlantaFrutal(id, tieneMaceta, descripcion, alturaCm, precio,
                    tipoFruta, estaEnProduccion, mesesParaCosecha, diametroTroncoCm);
        }
    }
}