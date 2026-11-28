public class MiddleElement {
    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);

        Node slow = s.top;
        Node fast = s.top;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        if (slow != null)
            System.out.println("Middle: " + slow.data);
        else
            System.out.println("Stack is empty");
    }
}