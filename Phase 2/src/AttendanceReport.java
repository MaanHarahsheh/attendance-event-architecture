import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class AttendanceReport {

    private final String reportID;
    private final Date   startDate;
    private final Date   endDate;
    private final double totalWorkingHours;
    private final int    numberOfAbsentDays;

    private AttendanceReport(AttendanceReportBuilder builder) {
        this.reportID           = builder.reportID;
        this.startDate          = builder.startDate;
        this.endDate            = builder.endDate;
        this.totalWorkingHours  = builder.totalWorkingHours;
        this.numberOfAbsentDays = builder.numberOfAbsentDays;
    }

    public String getReportID(){ 
        return reportID; 
    }
    public Date   getStartDate(){ 
        return startDate;
     }
    public Date   getEndDate(){
         return endDate;
         }
    public double getTotalWorkingHours(){ 
        return totalWorkingHours;
     }
    public int    getNumberOfAbsentDays() {
        return numberOfAbsentDays; }

    @Override
    public String toString() {
        return "AttendanceReport {\n"
             + "  reportID           = " + reportID           + "\n"
             + "  startDate          = " + startDate          + "\n"
             + "  endDate            = " + endDate            + "\n"
             + "  totalWorkingHours  = " + totalWorkingHours  + "\n"
             + "  numberOfAbsentDays = " + numberOfAbsentDays + "\n"
             + "}";
    }
    static class AttendanceReportBuilder {

        private String reportID;
        private Date   startDate;
        private Date   endDate;
        private double totalWorkingHours;
        private int    numberOfAbsentDays;

        public AttendanceReportBuilder setReportID(String reportID) {
            this.reportID = reportID;
            return this;
        }

        public AttendanceReportBuilder setStartDate(Date startDate) {
            this.startDate = startDate;
            return this;
        }

        public AttendanceReportBuilder setEndDate(Date endDate) {
            this.endDate = endDate;
            return this;
        }

        public AttendanceReportBuilder setTotalWorkingHours(double hours) {
            this.totalWorkingHours = hours;
            return this;
        }

        public AttendanceReportBuilder setNumberOfAbsentDays(int days) {
            this.numberOfAbsentDays = days;
            return this;
        }

        public AttendanceReport build() {
            return new AttendanceReport(this);
        }
    }
}