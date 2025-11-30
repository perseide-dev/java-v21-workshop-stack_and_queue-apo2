public class CustomerStack {
    private CustomerNode head;
    private CustomerNode top;

    public CustomerStack() {
        this.head = null;
        this.top = null;
    }

    public void setHead(CustomerNode head) {
        this.head = head;
    }

    public void setTop(CustomerNode top) {
        this.top = top;
    }

    public CustomerNode getHead() {
        return head;
    }

    public CustomerNode getTop() {
        return top;
    }

    public void pushCustomer(Customer customer) {
        CustomerNode newNode = new CustomerNode(customer);
        if(head == null){
            head = newNode;
        }else{
            CustomerNode curr = head;
            while(curr.getLink() != null){
                curr = curr.getLink();
            }
            curr.setLink(newNode);
            top = newNode;
        }
    }

    public void pop(){
        if(head == null){
            System.out.println("There are no customers in the queue.");
        }else{
            CustomerNode prev = head;
            CustomerNode curr = head.getLink();

            while( curr.getLink() == null){
                prev = curr;
                curr = curr.getLink();
            }
            prev.setLink(null);
        }
    }

}
