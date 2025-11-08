package StringArrayStack;

public class Tester {
    public static void main(String[] args) {
        ArrayStack stack1 = new ArrayStack(4);
        stack1.push("Apple");
        stack1.push("Banana");
        stack1.push("Cherry");
        stack1.push("Mango");
        stack1.push("Watermelon");


        stack1.display();

        System.out.println("-----------------------");

        String out = stack1.pop();
        System.out.println("Removed element: " + out);
        System.out.println("The last element: " + stack1.peek());
        System.out.println("The size of the stack: " + stack1.size());
        System.out.println("Is the stack empty? " + stack1.isempty());
    }
}
