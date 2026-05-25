public class Main {
    public static void main(String[] args) {
        // Crear 6 productos
        java.util.List<Producto> productos = java.util.Arrays.asList(
            new Producto("Laptop X", "Electrónica", 75000),
            new Producto("Smartphone Z", "Electrónica", 45000),
            new Producto("Silla Oficina", "Muebles", 12000),
            new Producto("Mesa Comedor", "Muebles", 52000),
            new Producto("Televisor 4K", "Electrónica", 88000),
            new Producto("Zapatos Deportivos", "Ropa", 60000)
        );

        // Contar productos por categoría -> Map<String, Long>
        java.util.Map<String, Long> conteoPorCategoria = productos.stream()
            .collect(java.util.stream.Collectors.groupingBy(Producto::getCategoria, java.util.stream.Collectors.counting()));

        // Encontrar el más caro -> Optional<Producto>
        java.util.Optional<Producto> masCaro = productos.stream()
            .max(java.util.Comparator.comparingDouble(Producto::getPrecio));

        // Obtener lista de nombres de los que cuestan más de 50000 -> List<String>
        java.util.List<String> nombresMasDe50000 = productos.stream()
            .filter(p -> p.getPrecio() > 50000)
            .map(Producto::getNombre)
            .collect(java.util.stream.Collectors.toList());

        // Imprimir resultados
        System.out.println("Conteo por categoría: " + conteoPorCategoria);
        System.out.println("Más caro: " + masCaro.orElse(null));
        System.out.println("Nombres con precio > 50000: " + nombresMasDe50000);
    }
}

