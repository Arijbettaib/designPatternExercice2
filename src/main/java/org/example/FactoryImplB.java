package org.example;

public class FactoryImplB extends AbstractFactory {
    @Override
    public AbstractPlugin getInstance() {
        return new PluginImplB();
    }
}
