public class HelloTest {
    public static void main(String[] args) {
        if (!"Hola desde Jenkins".equals(Hello.mensaje())) {
            throw new AssertionError("El mensaje es incorrecto");
        }
        System.out.println("Prueba aprobada: el mensaje coincide");
    }
}