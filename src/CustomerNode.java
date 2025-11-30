public class CustomerNode {

    private Customer value;
    private CustomerNode link;

    public CustomerNode(Customer value) {
        this.value = value;
        this.link = null;
    }

    public Customer getValue() {
        return value;
    }

    public CustomerNode getLink() {
        return link;
    }

    public void setValue(Customer value) {
        this.value = value;
    }

    public void setLink(CustomerNode link) {
        this.link = link;
    }

}


