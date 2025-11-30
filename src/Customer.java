public class Customer {
    private String name;
    private Integer dni;
    private String process;

    public Customer(String name, Integer dni, String process) {
        this.name = name;
        this.dni = dni;
        this.process = process;
    }

    public String getName() {
        return name;
    }

    public Integer getDni() {
        return dni;
    }

    public String getProcess() {
        return process;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDni(Integer dni) {
        this.dni = dni;
    }

    public void setProcess(String process) {
        this.process = process;
    }
}