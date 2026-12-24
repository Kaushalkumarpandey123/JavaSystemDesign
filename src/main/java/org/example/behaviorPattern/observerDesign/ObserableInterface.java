package org.example.behaviorPattern.observerDesign;

public interface ObserableInterface {

    void addObserver(ObserverInterface observer);
    void removeObserver(ObserverInterface observer);
    void notifyObservers();
    void setMessage(String message);

}