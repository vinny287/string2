public class Task4 {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("I like Pythin");
        int typoIndex = text.indexOf("Pythin") + 4; // позиция неверной буквы 'i'
        text.setCharAt(typoIndex, 'o');
        System.out.println(text);
    }
}