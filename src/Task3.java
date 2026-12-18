public class Task3 {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Hello beautiful world");
        int start = text.indexOf("beautiful");
        // удаляем "beautiful" вместе с пробелом после него
        text.delete(start, start + "beautiful".length() + 1);
        System.out.println(text);
    }
}
