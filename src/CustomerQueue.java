public class CustomerQueue {

    private CustomerNode front;
    private CustomerNode back;

    public CustomerQueue() {
        this.front = null;
        this.back = null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(Customer customer) {
        CustomerNode newNode = new CustomerNode(customer);
        if (isEmpty()) {
            front = back = newNode;
        } else {
            back.setLink(newNode);
            back = newNode;
        }
    }

    public Customer dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }

        Customer customer = front.getValue();
        front = front.getLink();

        if (front == null) {
            back = null;
        }

        return customer;
    }

    public void show() {
        CustomerNode current = front;
        System.out.println("Current Queue (FIFO):");

        while (current != null) {
            Customer c = current.getValue();
            System.out.println("Name: " + c.getName() +
                    " | Document: " + c.getDni() +
                    " | Process: " + c.getProcess());
            current = current.getLink();
        }
    }

    public void clear() {
        front = null;
        back = null;
    }
}