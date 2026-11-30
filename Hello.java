class Hello {
    static String mensaje() {
        return "Hola desde Jenkins";
    }

    public static void main(String[] args) {
        System.out.println("<!doctype html><meta charset=\"utf-8\"><h1>"
                + mensaje() + "</h1>");
    }
}