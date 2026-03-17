package b4.subject;

import b4.observer.Observer;

public interface Subject {

    void attach(Observer o);
    void detach(Observer o);
    void notifyObservers();

}