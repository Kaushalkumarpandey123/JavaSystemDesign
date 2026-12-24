package org.example.behaviorPattern.observerDesign;

import java.util.ArrayList;
import java.util.List;

// Here YoutubeChannel is an obserable subject
public class YoutubeChannel  implements ObserableInterface {

    List<ObserverInterface> observersList;
    Object message;

    public YoutubeChannel() {
        this.observersList = new ArrayList<>();
    }

    @Override
    public void addObserver(ObserverInterface observer) {
        observersList.add(observer);
    }

    @Override
    public void removeObserver(ObserverInterface observer) {
        observersList.remove(observer);
    }

    @Override
    public void notifyObservers() {
          for (ObserverInterface observer : observersList) {
              observer.update(message);
          }
    }

    @Override
    public void setMessage(String message) {
        this.message = message;
        notifyObservers();
    }

    public int countObservers() {
        return observersList.size();
    }

}
