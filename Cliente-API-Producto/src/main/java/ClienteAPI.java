import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClienteAPI {

    static String baseUrl = "http://localhost:8080/api/productos";
    static String categoriasUrl = "http://localhost:8080/api/categorias";
    private static final Logger log = LogManager.getLogger(ClienteAPI.class);
    public static void main(String[] args) {
        log.debug("Juan José Díaz");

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
            log.info("Opción seleccionada: " + opcion);
            try{
                switch (opcion) {
                    case 1 -> getProductos();
                    case 2 -> getCategorias();
                    case 3 -> getProductoPorId(sc);
                    case 4 -> getPorCategoria(sc);
                    case 5 -> postProducto(sc);
                    case 6-> putProducto(sc);
                    case 7 -> deleteProducto(sc);

                    case 8 -> System.out.println("Saliendo...");
                    default -> {
                        System.out.println("Opción no válida");
                        log.warn("Opción Invalida");
                    }
                }
            }
            catch (Exception e){
                log.error(e.getMessage());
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
        log.info("ID del producto elegido: " + id);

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
        log.info("Categoría elegida: " + categoria);
        int id = 0;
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
                }
            }
        }
        System.out.println();
        br.close();
        con.disconnect();
        HttpURLConnection con2 = (HttpURLConnection)
                new URL(baseUrl+ "/"+"categoria"+"/"+ id).openConnection();
        con2.setRequestMethod("GET");
        BufferedReader br2 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
        while ((linea = br2.readLine()) != null) {
            System.out.println(linea);
        }
        br2.close();
        con2.disconnect();
    }

    // ===== POST /api/productos =====
    public static void postProducto(Scanner sc) throws Exception {
        System.out.println("Nombre del producto: ");
        String nombre = sc.nextLine();
        log.info("Nombre del producto elegido: " + nombre);
        System.out.println("Precio del producto: ");
        float precio = sc.nextFloat();
        sc.nextLine();
        log.info("Precio del producto elegido: " + precio);
        System.out.println("Categoria del producto: ");
        String categoria = sc.nextLine().toLowerCase();
        log.info("Categoria del producto elegida: " + categoria);
        int id = 0;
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
                }
            }
        }
        System.out.println();
        br.close();
        con.disconnect();

        HttpURLConnection con2 = (HttpURLConnection)
                new URL(baseUrl).openConnection();
        con2.setRequestMethod("POST");
        con2.setRequestProperty("Content-Type", "application/json");
        con2.setDoOutput(true);
        OutputStream os = con2.getOutputStream();
        String json = "{\"nombreProducto\":\""+nombre+"\",\"precio\":"+precio+",\"categoriaId\":"+id+"}";
        os.write(json.getBytes());
        os.flush();
        os.close();

        BufferedReader br2 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
        String linea2;
        while ((linea2 = br2.readLine()) != null) {
            System.out.println(linea2);
        }
        br2.close();
        con2.disconnect();
    }

    // ===== PUT /api/productos/{id} =====
    public static void putProducto(Scanner sc) throws Exception {

        //TODO
        getProductos();

        System.out.println("Introduce el ID del producto: ");
        int id = sc.nextInt();
        log.info("ID del producto elegido: " + id);
        sc.nextLine();
        System.out.println("Introduce el nuevo nombre del producto: ");
        String nombre = sc.nextLine();
        log.info("Nombre del producto elegido: " + nombre);
        System.out.println("Introduce el nuevo precio del producto: ");
        float precio = sc.nextFloat();
        sc.nextLine();
        log.info("Precio del producto elegido: " + precio);
        System.out.println("Introduce la nueva categoría del producto: ");
        String categoria = sc.nextLine().toLowerCase();
        log.info("Categoria del producto elegida: " + categoria);

        int idCategoría = 0;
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
                    idCategoría = Integer.parseInt(list.get(i).split(":")[1].split(",")[0]);
                }
            }
        }
        System.out.println();
        br.close();
        con.disconnect();
        HttpURLConnection con2 =(HttpURLConnection)
                new URL(baseUrl+"/"+id).openConnection();
        con2.setRequestMethod("PUT");
        con2.setRequestProperty("Content-Type", "application/json");
        con2.setDoOutput(true);

        String json = "{\"nombreProducto\":\""+nombre+"\",\"precio\":"+precio+",\"categoriaId\":"+idCategoría+"}";

        OutputStream os = con2.getOutputStream();
        os.write(json.getBytes());
        os.flush();
        os.close();

        BufferedReader br2 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
        String linea2;
        while ((linea2 = br2.readLine()) != null) {
            System.out.println(linea2);
        }
    }

    // ===== DELETE /api/productos/{id} =====
    public static void deleteProducto(Scanner sc) throws Exception {

        //TODO
        System.out.println("Introduce el nombre del producto a eliminar: ");
        String nombreProducto = sc.nextLine().toLowerCase();
        log.info("Nombre del producto elegido: " + nombreProducto);

        int id = 0;
        HttpURLConnection con = (HttpURLConnection)
                new URL(baseUrl).openConnection();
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
                if (list.get(i).toLowerCase().contains(nombreProducto)) {
                    id = Integer.parseInt(list.get(i).split(":")[1].split(",")[0]);
                }
            }
        }
        br.close();
        con.disconnect();
        HttpURLConnection con2 =(HttpURLConnection)
                new URL(baseUrl+"/"+id).openConnection();
        con2.setRequestMethod("DELETE");
        BufferedReader br2 = new BufferedReader(new InputStreamReader(con2.getInputStream()));
        String linea2;
        while ((linea2 = br2.readLine()) != null) {
            System.out.println(linea2);
        }
    }

}
