public class Main {
    public static void main(String[] args) {

        Queue<Client> clientQueue = new Queue<>();

        clientQueue.add(new Client("Diego", "555.555.555-55"));
        clientQueue.add(new Client("Graci", "444.444.444-44"));

        System.out.println("Client Queue:");
        clientQueue.list();

        System.out.println("First client:");
        System.out.println(clientQueue.first());

        System.out.println("Removing next client:");
        System.out.println(clientQueue.next());

        System.out.println("Client Queue after removal:");
        clientQueue.list();

        System.out.println("Number of clients: " + clientQueue.size());

        System.out.println();

        Queue<Called> ticketQueue = new Queue<>();

        ticketQueue.add(new Called(1, "Computer won't start"));
        ticketQueue.add(new Called(2, "System error"));

        System.out.println("Ticket Queue:");
        ticketQueue.list();

        System.out.println("First ticket:");
        System.out.println(ticketQueue.first());

        System.out.println("Removing next ticket:");
        System.out.println(ticketQueue.next());

        System.out.println("Ticket Queue after removal:");
        ticketQueue.list();

        System.out.println("Number of tickets: " + ticketQueue.size());

        System.out.println();

        Queue<Order> orderQueue = new Queue<>();

        orderQueue.add(new Order(1, 350.50));
        orderQueue.add(new Order(2, 430));

        System.out.println("Order Queue:");
        orderQueue.list();

        System.out.println("First order:");
        System.out.println(orderQueue.first());

        System.out.println("Removing next order:");
        System.out.println(orderQueue.next());

        System.out.println("Order Queue after removal:");
        orderQueue.list();

        System.out.println("Number of orders: " + orderQueue.size());
    }
}