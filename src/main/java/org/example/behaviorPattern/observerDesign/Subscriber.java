package org.example.behaviorPattern.observerDesign;

// Here subscriber is an observer
public class Subscriber implements ObserverInterface {

    private Object maessage;
    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(Object messsage) {
        this.maessage = messsage;
    }

    public String getMessage() {
        return name + " " + maessage;
    }

}
