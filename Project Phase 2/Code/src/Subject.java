import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public abstract class Subject {
    private List<Observer> observers = new ArrayList<>();

    public void attach(Observer observer) {
        observers.add(observer);
        System.out.println("Observer attached: "
                + observer.getClass().getSimpleName());
    }

    public void detach(Observer observer) {
        observers.remove(observer);
        System.out.println("Observer detached: "
                + observer.getClass().getSimpleName());
    }


    protected void notifyObservers(EventType eventType, String employeeID) {
        for (Observer observer : observers) {
            observer.update(eventType, employeeID);
        }
    }
}