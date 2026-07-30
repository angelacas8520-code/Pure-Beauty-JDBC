package principal;

import conexion.ConexionBD;

import java.sql.Connection;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion != null) {
                System.out.println(
                        "CONEXIÓN EXITOSA A LA BASE DE DATOS PURE_BEAUTY"
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "ERROR DE CONEXIÓN: " + e.getMessage()
            );
        }
    }
}