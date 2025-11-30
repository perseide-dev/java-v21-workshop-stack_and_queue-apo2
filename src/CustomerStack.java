public class CustomerStack {

    private CustomerNode top;

    public CustomerStack() {
        this.top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(Customer customer) {
        CustomerNode newNode = new CustomerNode(customer);
        newNode.setLink(top);
        top = newNode;
    }

    public Customer pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }

        Customer customer = top.getValue();
        top = top.getLink();
        return customer;
    }

    public void show() {
        CustomerNode current = top;
        System.out.println("Attended Customers (LIFO Stack):");

        while (current != null) {
            Customer c = current.getValue();
            System.out.println("Name: " + c.getName() +
                    " | Document: " + c.getDni() +
                    " | Process: " + c.getProcess());
            current = current.getLink();
        }
    }

    public void clear() {
        top = null;
    }

    // Returns how many positions below the top the customer is.
    public int searchByDni(int dni) {
        int position = 0;
        CustomerNode current = top;

        while (current != null) {
            if (current.getValue().getDni() == dni) {
                return position;
            }
            current = current.getLink();
            position++;
        }

        return -1;
    }
}

