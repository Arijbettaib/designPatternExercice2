package org.example;

public class FactoryImplA extends AbstractFactory {
    @Override
    public AbstractPlugin getInstance() {
        return new PluginImplA();
    }
}
