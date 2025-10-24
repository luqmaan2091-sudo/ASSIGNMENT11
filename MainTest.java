public class MainTest {
    public static void main(String[] args) {

        MyStack<Integer> stack1 = new MyStack<>(2);
        stack1.push(10000);
        stack1.push(20000);
        stack1.push(30000);

        stack1.display();

        System.out.println(" ");
        int removed = stack1.pop();
        System.out.println("Removed element: " + removed);
        System.out.println("Top element: " + stack1.peek());
        System.out.println("Stack size: " + stack1.size());
        System.out.println("Is empty: " + stack1.isEmpty());


        System.out.println("\nMyExample");
        MyExample<String> example1 = new MyExample<>();
        example1.setData("Hello Abdi Malik");
        System.out.println("Stored value: " + example1.getData());
    }
}
