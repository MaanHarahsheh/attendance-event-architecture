import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class AttendanceSystem {

    public static void main(String[] args) {

        System.out.println(" ============= TASK 1 -- Observer Pattern Demo =================\n");

        AttendanceEventPublisher publisher = new AttendanceEventPublisher();

        Observer managerNotifier = new ManagerNotifier("Dr. Khaldoun Al-Zoubi");
        Observer payrollNotifier = new PayrollNotifier();

        publisher.attach(managerNotifier);
        publisher.attach(payrollNotifier);

        publisher.publishEvent(EventType.ABSENT,          "EMP-1001");
        publisher.publishEvent(EventType.LATE_ARRIVAL,    "EMP-1002");
        publisher.publishEvent(EventType.EARLY_DEPARTURE, "EMP-1003");

        System.out.println();
        publisher.detach(payrollNotifier);
        publisher.publishEvent(EventType.ABSENT, "EMP-1004");

        System.out.println("\n============= TASK 2 -- Builder Pattern Demo =================\n");

        AttendanceReport report1 = new AttendanceReport.AttendanceReportBuilder()
                .setReportID("RPT-2026-001")
                .setStartDate(new Date(2026 - 1900, 4, 1))
                .setEndDate(new Date(2026 - 1900, 4, 31))
                .setTotalWorkingHours(176.5)
                .setNumberOfAbsentDays(2)
                .build();

        System.out.println("\nReport 1:");
        System.out.println(report1);

        AttendanceReport report2 = new AttendanceReport.AttendanceReportBuilder()
                .setReportID("RPT-2026-002")
                .setStartDate(new Date(2026 - 1900, 3, 1))
                .setEndDate(new Date(2026 - 1900, 3, 30))
                .setTotalWorkingHours(152.0)
                .setNumberOfAbsentDays(5)
                .build();

        System.out.println("Report 2:");
        System.out.println(report2);

        System.out.println("Accessing getters on Report 2:");
        System.out.println("  getReportID()           = " + report2.getReportID());
        System.out.println("  getTotalWorkingHours()  = " + report2.getTotalWorkingHours());
        System.out.println("  getNumberOfAbsentDays() = " + report2.getNumberOfAbsentDays());
    }
}