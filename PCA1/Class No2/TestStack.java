// class p1 {
//     private int maxSize;
//     private int[] stackArray;
//     private int top;

//     public p1(int size) {
//         maxSize = size;
//         stackArray = new int[maxSize];
//         top = -1;
//     }

//     public void push(int value) {
//         if (top >= maxSize - 1) {
//             System.out.println("Stack Overflow");
//             return;
//         }
//         stackArray[++top] = value;
//     }

   
//     public int pop() {
//         if (top < 0) {
//             System.out.println("Stack Underflow");
//             return -1;
//         }
//         return stackArray[top--];
//     }

//     public int peek() {
//         if (top < 0) {
//             System.out.println("Stack is Empty");
//             return -1;
//         }
//         return stackArray[top];
//     }

  
//     public boolean isEmpty() {
//         return (top == -1);
//     }

   
//     public void display() {
//         if (isEmpty()) {
//             System.out.println("Stack is empty");
//             return;
//         }
//         System.out.print("Stack: ");
//         for (int i = 0; i <= top; i++) {
//             System.out.print(stackArray[i] + " ");
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         p1 stack = new p1(5);

//         stack.push(10);
//         stack.push(20);
//         stack.push(30);

//         stack.display(); // Output: Stack: 10 20 30

//         System.out.println("Popped: " + stack.pop()); // Output: Popped: 30
//         System.out.println("Top: " + stack.peek());   // Output: Top: 20

//         stack.display(); // Output: Stack: 10 20
//     }
// }


class Stack {

    int stack[] = new int[10];
    int tos;

    Stack() {
        tos = -1;
    }

    void push(int item) {
        if (tos == 9)
            System.out.println("stack full");
        else
            stack[++tos] = item;

    }

    int pop() {
        if (tos == 0) {
            System.out.println("empty");
            return 0;
        } else
            return stack[tos--];

    }

}

class TestStack {
    public static void main(String[] args) {
        Stack s1 = new Stack();
        // Stack s2 = new Stack();
        int popped;
        s1.push(5);
        s1.push(10);
        popped = s1.pop();
        System.out.println(popped);

    }
}