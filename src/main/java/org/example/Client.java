package org.example;

public class Client {
    private AbstractFactory factory;
    private AbstractPlugin plugin;

    public Client(AbstractFactory factory) {
        this.factory = factory;
        this.plugin = factory.getInstance();
    }

    public void execute() {
        plugin.operation();
    }

    public static void main(String[] args) {
        AbstractFactory factoryA = new FactoryImplA();
        Client clientA = new Client(factoryA);
        clientA.execute();

        AbstractFactory factoryB = new FactoryImplB();
        Client clientB = new Client(factoryB);
        clientB.execute();
    }
}
