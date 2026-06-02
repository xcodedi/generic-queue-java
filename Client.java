public class Client {
    private String name;
    private String cpf;

    public Client(String name, String cpf) {
        this.name = name;
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "Client: " + name + " - CPF: " + cpf;
    }
}