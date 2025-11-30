public class CustomerQueue {
    private CustomerNode front;
    private CustomerNode back;

    //constructor


    public CustomerQueue() {
        this.front = null;
        this.back = null;
    }

    public CustomerNode getFront() {
        return front;
    }

    public CustomerNode getBack() {
        return back;
    }

    public void setFront(CustomerNode front) {
        this.front = front;
    }

    public void setBack(CustomerNode back) {
        this.back = back;
    }

    public boolean isEmpty(){
      if(front == null){
          return true;
      }else{
          return false;
      }
    }

    public void addCustomer(Customer CustomerDta){
        CustomerNode newNode  = new CustomerNode(CustomerDta);
        if(isEmpty()){
            front = newNode;
            back = newNode;
        }else{
            back.setLink(newNode);
            back =  newNode;
        }

    }

    public Customer removeCustomer(){
        if(isEmpty()){
            System.out.println("there are no customers in the queue");
            return null;
        }else{
           Customer customer = front.getValue();
           front = front.getLink();
           if(front == null){
               back = null;
           }
           return customer;
        }
    }
}