package exercise1;

public class Stack {

    private Node top;

    public Stack() {
        top = null;
    }

    // STEP 1: Push onto the top of the linked list
    public void push(String value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    // STEP 2: Pop and return the top element, or null if empty
    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String value = top.data;
        top = top.next;
        return value;
    }

    // STEP 3: Inspect the top element without removing it
    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    // STEP 4: Check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = top;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}
