package principal;

import dao.ProductoDAO;

public class PruebaEliminar {

    public static void main(String[] args) {

        int idProducto = 4;

        ProductoDAO dao = new ProductoDAO();

        boolean resultado =
                dao.eliminarProducto(idProducto);

        if (resultado) {

            System.out.println(
                    "DELETE: Producto eliminado correctamente."
            );

        } else {

            System.out.println(
                    "DELETE: No se encontró el producto con ID "
                            + idProducto
            );
        }
    }
}