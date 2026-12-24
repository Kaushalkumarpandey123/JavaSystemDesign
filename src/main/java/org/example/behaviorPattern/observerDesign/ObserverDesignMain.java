package org.example.behaviorPattern.observerDesign;

/*
    The Observer Design Pattern defines a one-to-many relationship between objects.
    When one object changes its state, all its dependent objects are automatically notified.

    In simple words:
    When one object publishes an update, all registered subscribers receive that update automatically.

    - Strategy = Which algorithm should I execute?
    - Observer = Who should be notified when something changes?

 */

import java.util.Observable;

public class ObserverDesignMain {

    public static void main(String[] args) {

       YoutubeChannel yc = new YoutubeChannel();

       Subscriber s1 = new Subscriber("Kaushal");
       Subscriber s2 = new Subscriber("Srishti");

       yc.addObserver(s1);
       yc.addObserver(s2);

       System.out.println("Number of user subscribed: " + yc.countObservers());

       yc.setMessage("Subscribed the channel successfylly.");

       System.out.println(s1.getMessage());
       System.out.println(s2.getMessage());

    }

}
