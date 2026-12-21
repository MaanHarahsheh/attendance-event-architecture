public class AttendanceEventPublisher extends Subject {

    public void publishEvent(EventType eventType, String employeeID) {
        System.out.println("\nEvent detected => "
                + eventType + " | Employee: " + employeeID);
        notifyObservers(eventType, employeeID);
    }
}