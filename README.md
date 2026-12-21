# Attendance Events with Java Observer and Builder

A Java console application models employee attendance events. Observer separates event delivery from notification handling. Builder assembles an attendance report from independently supplied fields.

## Architecture

A single JVM runs a console demonstration, event delivery and report construction. The demo creates manager and payroll handlers, registers them on the publisher, emits events and constructs reports independently. The handlers do not call an external payroll or notification service.

The [system context](diagrams/system-context.png) shows the wider academic design. The example runs in a single JVM.

## Observer and Builder

Observer lets the publisher deliver the same typed event to every registered recipient without choosing a concrete notifier. `AttendanceEventPublisher` extends `Subject`. `Subject` keeps the subscribers and calls `Observer.update` on each. `ManagerNotifier` and `PayrollNotifier` implement that contract.

Builder lets the caller assemble report identifiers, dates, total hours and absence counts one field at a time. The nested `AttendanceReportBuilder` creates the `AttendanceReport`; the report is independent of subscriber delivery.

See the [original Observer class design](diagrams/attendance-observer-class-diagram.png) and the [Java publisher](src/AttendanceEventPublisher.java).

Compare the [original Builder class design](diagrams/attendance-report-builder-class-diagram.png) with the [nested builder in AttendanceReport](src/AttendanceReport.java).

The [academic event-notification diagram](diagrams/attendance-event-communication.png) describes the design. The [runnable example](src/AttendanceSystem.java) shows the actual registration, notification and detachment order.

## Source and original diagrams

- [Primary Java source](src/)
- [Original Observer diagram](diagrams/attendance-observer-class-diagram.png)
- [Design diagram collection](diagrams/)

### Attendance system design

These figures document the original system design.

#### Use cases and system boundaries

![Attendance use cases](diagrams/attendance-use-cases.png)

![System context](diagrams/system-context.png)

![Interface context](diagrams/interface-context.png)

#### Domain relationships and attributes

![Domain class relationships](diagrams/domain-class-relationships.png)

![Domain class attributes](diagrams/domain-class-attributes.png)

![Detailed attendance domain class model](diagrams/attendance-domain-class-diagram.png)

#### Badge scans, event detection and reporting

![Badge scan and attendance recording](diagrams/badge-scan-communication.png)

![Event detection and notification](diagrams/attendance-event-communication.png)

![Attendance report generation](diagrams/report-generation-communication.png)

#### Observer and Builder class designs

![Observer class design](diagrams/attendance-observer-class-diagram.png)

![Attendance report Builder class design](diagrams/attendance-report-builder-class-diagram.png)

### Alternate design exports

- [Alternate attendance use cases](diagrams/attendance-use-cases-alternate.png)
- [Alternate interface context](diagrams/interface-context-alternate.png)

## Run the example

Install a JDK and check `javac -version` and `java -version`. JDK 25 was tested. The demo uses the Java standard library. From the repository root in PowerShell, compile the source files and run its main class:
```powershell
$out = Join-Path $env:TEMP "attendance-classes"
New-Item -ItemType Directory -Force $out | Out-Null
javac -d $out (Get-ChildItem "src/*.java").FullName
java -cp $out AttendanceSystem
```
Expect observer attachment and attendance-event notifications, removal of an observer, and two constructed attendance reports.

## Verification and limits

The consolidated eight-file source tree compiled and the console demonstration ran. The event demonstrations and report getters were exercised. Notifications are in-process method calls; no external payroll or messaging integration is demonstrated.


## Contributors

Maa'n Harahsheh and Laith Bitar worked together through the project phases.
