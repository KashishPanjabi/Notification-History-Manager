import java.util.Scanner;

class Notification {
    int id; String app; String message; String time;
    Notification(int id, String app, String message, String time) {
        this.id = id; this.app = app; this.message = message; this.time = time;
    }
    public String toString() {
        return "#" + id + " [" + app + "] " + message + " (" + time + ")";
    }
}

class NotificationStack {
    private Notification[] data;
    private int top = -1;
    NotificationStack(int capacity) { data = new Notification[capacity]; }

    boolean isEmpty() { return top == -1; }
    boolean isFull()  { return top == data.length - 1; }
    int size()        { return top + 1; }

    void push(Notification n) {
        if (isFull()) { System.out.println("Stack Overflow: history full!"); return; }
        data[++top] = n;
        System.out.println("Received: " + n);
    }
    Notification pop() {
        if (isEmpty()) { System.out.println("Stack Underflow: no notifications."); return null; }
        return data[top--];
    }
    Notification peek() {
        if (isEmpty()) { System.out.println("No notifications."); return null; }
        return data[top];
    }
    void display() {
        if (isEmpty()) { System.out.println("History is empty."); return; }
        System.out.println("--- Notification History (latest first) ---");
        for (int i = top; i >= 0; i--) System.out.println(data[i]);
    }
    void clearAll() { top = -1; System.out.println("History cleared."); }
}

public class NotificationHistoryManager {
    static int counter = 1;
    public static void main(String[] args) {
        NotificationStack stack = new NotificationStack(5);
        Scanner sc = new Scanner(System.in);
        int ch;
        do {
            System.out.println("\n===== NOTIFICATION HISTORY MANAGER =====");
            System.out.println("1. Receive notification  2. View latest  3. Dismiss latest");
            System.out.println("4. View all  5. Count  6. Clear all  0. Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1:
                    System.out.print("App name: "); String app = sc.nextLine();
                    System.out.print("Message: "); String msg = sc.nextLine();
                    stack.push(new Notification(counter++, app, msg,
                        java.time.LocalTime.now().withNano(0).toString()));
                    break;
                case 2: Notification p = stack.peek();
                        if (p != null) System.out.println("Latest: " + p); break;
                case 3: Notification r = stack.pop();
                        if (r != null) System.out.println("Dismissed: " + r); break;
                case 4: stack.display(); break;
                case 5: System.out.println("Total notifications: " + stack.size()); break;
                case 6: stack.clearAll(); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (ch != 0);
    }
}
