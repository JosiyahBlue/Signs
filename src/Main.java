public class Main {
    public static void main(String[] args) {
        Sign welcome = new Sign("Everything on sale, please come in", 20);
        System.out.println(welcome.numberOfLines());
        System.out.println(welcome.getLines());
    }
}
