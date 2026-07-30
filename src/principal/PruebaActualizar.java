package principal;

import dao.ProductoDAO;
import modelo.Producto;

public class PruebaActualizar {

    public static void main(String[] args) {

        int idProducto = 4;

        Producto producto = new Producto(
                idProducto,
                "Base liquida Pure Beauty Actualizada",
                50000,
                15
        );

        ProductoDAO dao = new ProductoDAO();

        boolean resultado =
                dao.actualizarProducto(producto);

        if (resultado) {

            System.out.println(
                    "UPDATE: Producto actualizado correctamente."
            );

        } else {

            System.out.println(
                    "UPDATE: No se encontró el producto con ID "
                            + idProducto
            );
        }
    }
}