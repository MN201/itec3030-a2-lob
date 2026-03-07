package ca.yorku.cmg.lob.stockexchange.events;

import java.util.ArrayList;
import ca.yorku.cmg.lob.stockexchange.tradingagent.INewsObserver;

/**
 * Observer pattern: NewsSubject (Subject) maintains a list of observers
 * It registers observers
 * Removes them
 * Notifies all of them when an event happens.
 */
public class NewsSubject {

    private ArrayList<INewsObserver> observers = new ArrayList<>();

    public void registerObserver(INewsObserver o) {
        observers.add(o);
    }

    public void removeObserver(INewsObserver o) {
        observers.remove(o);
    }

    public void notifyObservers(Event e) {
        for (INewsObserver o : observers) {
            o.update(e);
        }
    }
}
