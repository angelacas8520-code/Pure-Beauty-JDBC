package principal;

import dao.ProductoDAO;
import modelo.Producto;

public class PruebaProducto {

    public static void main(String[] args) {

        Producto producto = new Producto(
                "Base liquida Pure Beauty",
                45000,
                10
        );

        ProductoDAO dao = new ProductoDAO();

        boolean resultado =
                dao.agregarProducto(producto);

        if (resultado) {

            System.out.println(
                    "INSERT: Producto agregado correctamente."
            );

        } else {

            System.out.println(
                    "INSERT: No fue posible agregar el producto."
            );
        }
    }
}
