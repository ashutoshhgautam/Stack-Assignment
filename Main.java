class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

class Stack {
    Node top = null;
    int count = 0;

    void push(int d) {
        Node newNode = new Node(d);
        newNode.next = top;
        top = newNode;
        count++;
    }

    int pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int value = top.data;
        top = top.next;
        count--;
        return value;
    }

    int peek() {
        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    boolean isEmpty() {
        return top == null;
    }

    int size() {
        return count;
    }

    void display() {
        Node temp = top;

        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null)
                System.out.print(" -> ");

            temp = temp.next;
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();
        System.out.println(s.peek());
        System.out.println(s.pop() + " removed");

        s.display();
        System.out.println(s.size());
        System.out.println(s.isEmpty());

        System.out.println(s.pop() + " removed");
        System.out.println(s.pop() + " removed");

        System.out.println(s.isEmpty());
        s.pop();
    }
}
