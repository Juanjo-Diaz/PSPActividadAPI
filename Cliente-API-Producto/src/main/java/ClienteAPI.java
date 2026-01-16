import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClienteAPI {

    static String baseUrl = "http://localhost:8080/api/productos";
    static String categoriasUrl = "http://localhost:8080/api/categorias";

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENU PRODUCTOS ===");
            System.out.println("1. Listar productos");
            System.out.println("2. Listar categorías");
            System.out.println("3. Consultar producto por ID");
            System.out.println("4. Listar productos por categoría");
            System.out.println("5. Crear producto (por nombre de categoría)");
            System.out.println("6. Modificar producto (por nombre de categoría)");
            System.out.println("7. Eliminar producto");

            System.out.println("8. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> getProductos();
                case 2 -> getCategorias();
                case 3 -> getProductoPorId(sc);
                case 4 -> getPorCategoria(sc);
                case 5 -> postProducto(sc);
                case 6-> putProducto(sc);
                case 7 -> deleteProducto(sc);

                case 8 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 8);
    }

    // ===== GET /api/productos =====
    public static void getProductos() throws Exception {
        HttpURLConnection con = (HttpURLConnection) new URL(baseUrl).openConnection();
        con.setRequestMethod("GET");

        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String linea;
        while ((linea = br.readLine()) != null) {
            System.out.println(linea);
        }

        br.close();
        con.disconnect();
    }

    // ===== NUEVO: GET /api/categorias =====
    public static void getCategorias() throws Exception {

        HttpURLConnection con = (HttpURLConnection)
                new URL(categoriasUrl).openConnection();

        con.setRequestMethod("GET");

        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String linea;

        while ((linea = br.readLine()) != null) {
            System.out.println(linea);
        }

        br.close();
        con.disconnect();
    }

    public static void getProductoPorId(Scanner sc) throws Exception {

        System.out.print("ID del producto: ");
        int id = sc.nextInt();
        sc.nextLine();

        HttpURLConnection con = (HttpURLConnection)
                new URL(baseUrl + "/" + id).openConnection();

        con.setRequestMethod("GET");

        BufferedReader br = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String linea;
        while ((linea = br.readLine()) != null) {
            System.out.println(linea);
        }

        br.close();
        con.disconnect();
    }


    // ===== GET /api/productos/categoria=====
    public static void getPorCategoria(Scanner sc) throws Exception {
        System.out.println("Introduce la categoría: ");
        String categoria = sc.nextLine();
        int id;
        int id2;
        HttpURLConnection con = (HttpURLConnection)
                new URL(categoriasUrl).openConnection();
        con.setRequestMethod("GET");
        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String linea = br.readLine();
        List<String> list = new ArrayList();
        if (linea != null) {

            String partes[] = linea.split("},");
            for (String parte : partes) {
                list.add(parte);
            }
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).contains(categoria)) {
                    id = Integer.parseInt(list.get(i).split(":")[1].split(",")[0]);
                    System.out.println(id);
                }
            }
        }
        System.out.println();
        br.close();
        con.disconnect();
    }

    // ===== POST /api/productos =====
    public static void postProducto(Scanner sc) throws Exception {

        //TODO
    }

    // ===== PUT /api/productos/{id} =====
    public static void putProducto(Scanner sc) throws Exception {

        //TODO
    }

    // ===== DELETE /api/productos/{id} =====
    public static void deleteProducto(Scanner sc) throws Exception {

        //TODO
    }

}
