public class ReverseStack {
    public static void main(String[] args) {
        Stack s1 = new Stack();
        Stack s2 = new Stack();

        s1.push(10);
        s1.push(20);
        s1.push(30);

        System.out.println("Original Stack:");
        s1.display();

        while (!s1.isEmpty()) {
            s2.push(s1.pop());
        }

        System.out.println("Reversed Stack:");
        s2.display();
    }
}