package Stacks;

import java.util.Stack;

public class BasicSTLofStacks {
    public static void main(String[] args) {
        Stack<String>st = new Stack<>();
        st.push("Akash");
        st.push("Vishal");
        st.push("Gopal");
        st.push("Dhoni");
        st.push("Devil");
        System.out.println(st.size());
        System.out.println(st); // A.S = O(n)
        st.pop();
        System.out.println(st + " "+ st.size());
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.pop()); // it returns the topmost element and then removes it

    }
}
