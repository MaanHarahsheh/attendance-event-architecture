# Attendance Events with Java Observer and Builder

Two Java implementations model employee attendance events. Observer separates event delivery from notification handling. Builder assembles an attendance report from independently supplied fields.

## Architecture

A single JVM runs a console demonstration, event delivery and report construction. The demo creates manager and payroll handlers, registers them on the publisher, emits events and constructs reports independently. The handlers do not call an external payroll or notification service.

The [system context](diagram/Untitled%20Diagram-Page-2.drawio.png) shows the wider academic design. Each Java example runs in a single JVM.

## Observer and Builder

Observer lets the publisher deliver the same typed event to every registered recipient without choosing a concrete notifier. `AttendanceEventPublisher` extends `Subject`. `Subject` keeps the subscribers and calls `Observer.update` on each. `ManagerNotifier` and `PayrollNotifier` implement that contract.

Builder lets the caller assemble report identifiers, dates, total hours and absence counts one field at a time. The nested `AttendanceReportBuilder` creates the `AttendanceReport`; the report is independent of subscriber delivery.

See the [original Observer class design](diagram/opserver.drawio.png) and the [Java publisher](Phase%202/src/AttendanceEventPublisher.java).

Compare the [original Builder class design](diagram/attendance-report-builder.png) with the [nested builder in AttendanceReport](Phase%202/src/AttendanceReport.java).

The [academic event-notification diagram](diagram/Untitled%20Diagram-Page-7.drawio.png) describes the design. The [runnable example](Phase%202/src/AttendanceSystem.java) shows the actual registration, notification and detachment order.

## Source and original diagrams

- [Primary Java source](Phase%202/src/)
- [Alternative Java implementation](Project%20Phase%202/Code/src/)
- [Original Observer diagram](diagram/opserver.drawio.png)
- [Design diagram collection](diagram/)

### Attendance system design

These figures document the original system design.

#### Use cases and system boundaries

![Attendance use cases](diagram/Untitled%20Diagram.drawio.png)

![System context](diagram/Untitled%20Diagram-Page-2.drawio.png)

![Interface context](diagram/Untitled%20Diagram-Page-3.drawio.png)

#### Domain relationships and attributes

![Domain class relationships](diagram/Untitled%20Diagram-Page-4.drawio.png)

![Domain class attributes](diagram/Untitled%20Diagram-Page-5.drawio.png)

![Detailed attendance domain class model](diagram/attendance-domain-classes.png)

#### Badge scans, event detection and reporting

![Badge scan and attendance recording](diagram/Untitled%20Diagram-Page-6.drawio.png)

![Event detection and notification](diagram/Untitled%20Diagram-Page-7.drawio.png)

![Attendance report generation](diagram/Untitled%20Diagram-Page-9.drawio.png)

#### Observer and Builder class designs

![Observer class design](diagram/opserver.drawio.png)

![Attendance report Builder class design](diagram/attendance-report-builder.png)

## Run the example

Install a JDK and check `javac -version` and `java -version`. JDK 25 was tested. The demo uses the Java standard library. From the repository root in PowerShell, compile one source layout and run its main class:
```powershell
$out = Join-Path $env:TEMP "attendance-classes"
New-Item -ItemType Directory -Force $out | Out-Null
javac -d $out (Get-ChildItem "Phase 2/src/*.java").FullName
java -cp $out AttendanceSystem
```
`Project Phase 2/Code/src/` is the alternative source tree. Expect observer attachment and attendance-event notifications, removal of an observer, and two constructed attendance reports.

## Verification and limits

Both source layouts compiled and ran independently. The event demonstrations and report getters were exercised. Notifications are in-process method calls; no external payroll or messaging integration is demonstrated.


## Compare the source layouts

`Phase 2/src/` and `Project Phase 2/Code/src/` each contain the same eight Java source files. A byte comparison matched every pair, including `Subject.java` and `AttendanceReport.java`. Compile one layout at a time to avoid duplicate class definitions. Both source layouts compiled and ran independently in the recorded checks.

## Contributors

Maa'n Harahsheh and Laith Bitar worked together through the project phases.
