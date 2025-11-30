//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CustomerQueue queue = new CustomerQueue();
        CustomerStack stack = new CustomerStack();

        int option;

        do {
            System.out.println("\n"
                    + "┌──────────────────────────────────────────┐\n"
                    + "│        CUSTOMER SERVICE SYSTEM           │\n"
                    + "├──────────────────────────────────────────┤\n"
                    + "│  1. Register customer in queue           │\n"
                    + "│  2. Attend customer                      │\n"
                    + "│  3. Show queue                           │\n"
                    + "│  4. Show attended customers (stack)      │\n"
                    + "│  5. Search attended customer by document │\n"
                    + "│  6. Clear data structures                │\n"
                    + "│  7. Exit                                 │\n"
                    + "└──────────────────────────────────────────┘");
            System.out.print("Select an option: ");

            option = sc.nextInt();

            switch (option) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter document (DNI): ");
                    int dni = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter process type: ");
                    String process = sc.nextLine();

                    queue.enqueue(new Customer(name, dni, process));
                    System.out.println("Customer added to queue.");
                    break;

                case 2:
                    Customer attended = queue.dequeue();
                    if (attended != null) {
                        System.out.println("\nAttending customer:");
                        System.out.println("Name: " + attended.getName());
                        System.out.println("Document: " + attended.getDni());
                        System.out.println("Process: " + attended.getProcess());

                        stack.push(attended);
                    }
                    break;

                case 3:
                    queue.show();
                    break;

                case 4:
                    stack.show();
                    break;

                case 5:
                    System.out.print("Enter document (DNI) to search: ");
                    int searchDni = sc.nextInt();
                    int pos = stack.searchByDni(searchDni);

                    if (pos == -1) {
                        System.out.println("Customer not found in the stack.");
                    } else {
                        System.out.println("Customer found " + pos + " position(s) below the top.");
                    }
                    break;

                case 6:
                    System.out.println("1. Clear queue");
                    System.out.println("2. Clear stack");
                    int clearOption = sc.nextInt();

                    if (clearOption == 1) {
                        queue.clear();
                        System.out.println("Queue cleared.");
                    } else if (clearOption == 2) {
                        stack.clear();
                        System.out.println("Stack cleared.");
                    }
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (option != 7);
    }
}
