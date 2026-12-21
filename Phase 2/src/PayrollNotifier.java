public class PayrollNotifier implements Observer {

    @Override
    public void update(EventType eventType, String employeeID) {
        String action;
        switch (eventType) {
            case ABSENT:          action = "deduct full day pay";        break;
            case LATE_ARRIVAL:    action = "deduct late-arrival penalty";   break;
            case EARLY_DEPARTURE: action = "deduct early-departure penalty"; break;
            default:              action = "review payroll record";
        }
        System.out.println(" Payroll dept notified: Employee "
                + employeeID + " -- action: " + action);
    }
}