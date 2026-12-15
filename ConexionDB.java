package com.duoc.floristeriayvivero.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionDB {

    // XEPDB1 = Oracle 21c XE local | Si usas Docker cambia a: jdbc:oracle:thin:@//localhost:1521/FREEPDB1
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";    private static final String USER = "system";
    private static final String PASS = "TuPassword123"; // Ajusta la clave si en tu PC pusiste otra (ej: TuPassword123)

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Ejecuta este main UNA vez para crear la tabla en Oracle
    public static void main(String[] args) {
        String sqlCrear = "CREATE TABLE plantas ("
                + "id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY, "
                + "tiene_maceta NUMBER(1) NOT NULL, "
                + "descripcion VARCHAR2(255) NOT NULL, "
                + "altura_cm NUMBER(10, 2) NOT NULL, "
                + "precio NUMBER(10, 2) NOT NULL, "
                + "es_perfumada NUMBER(1) DEFAULT 0 NOT NULL, "
                + "tipo_flor VARCHAR2(50), "
                + "tiene_espinas NUMBER(1) DEFAULT 0 NOT NULL, "
                + "tipo_arbusto VARCHAR2(50), "
                + "tipo_fruta VARCHAR2(50), "
                + "esta_en_produccion NUMBER(1) DEFAULT 0 NOT NULL, "
                + "meses_para_cosecha NUMBER(5), "
                + "diametro_tronco_cm NUMBER(10, 2), "
                + "tipo_planta VARCHAR2(20) NOT NULL"
                + ")";

        String sqlAlter = "ALTER TABLE plantas ADD ("
                + "tipo_fruta VARCHAR2(50), "
                + "esta_en_produccion NUMBER(1) DEFAULT 0 NOT NULL, "
                + "meses_para_cosecha NUMBER(5), "
                + "diametro_tronco_cm NUMBER(10, 2)"
                + ")";

        try (Connection con = obtenerConexion();
             Statement st = con.createStatement()) {
            try {
                st.execute(sqlCrear);
                System.out.println("Tabla 'plantas' creada exitosamente.");
            } catch (SQLException e) {
                if (e.getErrorCode() == 955) { // ORA-00955: la tabla ya existía -> agregamos las 4 columnas
                    st.execute(sqlAlter);
                    System.out.println("Columnas de PlantaFrutal agregadas exitosamente.");
                } else {
                    throw e;
                }
            }
        } catch (SQLException e) {
            System.out.println("Aviso Oracle: " + e.getMessage());
        }
    }
}