package dao;

import conexion.ConexionBD;
import modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductoDAO {

    public boolean agregarProducto(Producto producto) {

        String sql =
                "INSERT INTO productos(nombre, precio, cantidad) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getCantidad());

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al agregar producto: " + e.getMessage()
            );

            return false;
        }
    }


    public void listarProductos() {

        String sql = "SELECT * FROM productos";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet resultado = ps.executeQuery()) {

            System.out.println("\n===== LISTA DE PRODUCTOS =====");

            while (resultado.next()) {

                System.out.println(
                        "ID: " + resultado.getInt("id") +
                                " | Nombre: " + resultado.getString("nombre") +
                                " | Precio: " + resultado.getDouble("precio") +
                                " | Cantidad: " + resultado.getInt("cantidad")
                );
            }

            System.out.println("==============================\n");

        } catch (SQLException e) {

            System.out.println(
                    "Error al listar productos: " + e.getMessage()
            );
        }
    }


    public boolean actualizarProducto(Producto producto) {

        String sql =
                "UPDATE productos SET nombre=?, precio=?, cantidad=? WHERE id=?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getCantidad());
            ps.setInt(4, producto.getId());

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar producto: " + e.getMessage()
            );

            return false;
        }
    }


    public boolean eliminarProducto(int id) {

        String sql =
                "DELETE FROM productos WHERE id=?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al eliminar producto: " + e.getMessage()
            );

            return false;
        }
    }
}