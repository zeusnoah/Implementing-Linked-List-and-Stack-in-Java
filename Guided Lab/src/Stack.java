public class Stack {
    private LinkedList list;

    public Stack() {
        this.list = new LinkedList();
    }

    public void push(int data) {
        list.addFirst(data);
        System.out.println("Pushed: " + data);
    }

    public int pop() {
        int data = list.removeFirst();
        System.out.println("Popped: " + data);
        return data;
    }

    public boolean isEmpty() {
        return (list.head == null);
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Cannot peek at an empty stack.");
        }
        return list.head.data;
    }

    public void displayStack() {
        System.out.print("Stack (top -> bottom): ");
        list.displayList();
    }

    public static void testStack() {
        System.out.println("Testing Stack");
        Stack myStack = new Stack();

        System.out.println("Pushing elements...");
        myStack.push(100);
        myStack.push(200);
        myStack.push(300);

        System.out.println("\nCurrent Stack State:");
        myStack.displayStack();


        System.out.println("\nStarting to pop...");
        myStack.pop();
        myStack.displayStack();

        myStack.pop();
        myStack.displayStack();

        myStack.pop();
        myStack.displayStack();

        System.out.println("Is stack empty? " + myStack.isEmpty());
        System.out.println();
    }
}