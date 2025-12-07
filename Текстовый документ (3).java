import java.util.*;

public class ChatBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            String msg = sc.nextLine().toLowerCase();

            if (msg.contains("hi")) System.out.println("Hello!");
            else if (msg.contains("time")) System.out.println(new Date());
            else if (msg.contains("bye")) { 
                System.out.println("Goodbye!"); 
                break; 
            }
            else System.out.println("I don't understand.");
        }
    }
}
