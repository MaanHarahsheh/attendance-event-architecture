public class ManagerNotifier implements Observer {

    private String managerName;

    public ManagerNotifier(String managerName) {
        this.managerName = managerName;
    }

    @Override
    public void update(EventType eventType, String employeeID) {
        System.out.println("Manager \"" + managerName
                + "\" notified: Employee " + employeeID
                + " has a " + eventType + " event.");
    }
}