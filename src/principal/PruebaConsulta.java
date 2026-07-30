package principal;

import dao.ProductoDAO;

public class PruebaConsulta {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        System.out.println(
                "SELECT: Consultando productos..."
        );

        dao.listarProductos();
    }
}