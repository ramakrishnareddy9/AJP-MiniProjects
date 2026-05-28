package datetime;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Real-world scenario: A hospital appointment management system.
 *
 * Java 8 replaced the legacy java.util.Date and Calendar with a new, immutable,
 * thread-safe API in java.time:
 *   - LocalDate          -> date only (no time, no timezone)
 *   - LocalTime          -> time only (no date, no timezone)
 *   - LocalDateTime      -> date + time (no timezone)
 *   - ZonedDateTime      -> date + time + timezone (for global apps)
 *   - Period / Duration  -> measure of time between two points
 *   - DateTimeFormatter  -> format/parse date strings safely
 */
public class DateTimeExample {

    public static void main(String[] args) {

        // --------------------------------------------------------
        // 1. LocalDate — Book an appointment for a specific date
        // --------------------------------------------------------
        LocalDate today = LocalDate.now();
        LocalDate appointmentDate = today.plusDays(7);   // Schedule 1 week from now

        System.out.println("--- 1. LocalDate: Scheduling an Appointment ---");
        System.out.println("Today          : " + today);
        System.out.println("Appointment on : " + appointmentDate);

        // Check if the appointment falls on a weekend
        boolean isWeekend = appointmentDate.getDayOfWeek() == DayOfWeek.SATURDAY
                || appointmentDate.getDayOfWeek() == DayOfWeek.SUNDAY;
        System.out.println("Weekend slot?  : " + isWeekend);

        // --------------------------------------------------------
        // 2. LocalTime — Set appointment timeslot
        // --------------------------------------------------------
        LocalTime morningShift  = LocalTime.of(9, 30);
        LocalTime eveningShift  = LocalTime.of(17, 0);
        LocalTime requestedTime = LocalTime.of(10, 15);

        System.out.println("\n--- 2. LocalTime: Validating Time Slot ---");
        boolean isValid = requestedTime.isAfter(morningShift) && requestedTime.isBefore(eveningShift);
        System.out.println("Requested time : " + requestedTime);
        System.out.println("Is within clinic hours (09:30–17:00)? " + isValid);

        // --------------------------------------------------------
        // 3. LocalDateTime — Exact appointment record
        // --------------------------------------------------------
        LocalDateTime appointmentDateTime = LocalDateTime.of(appointmentDate, requestedTime);

        System.out.println("\n--- 3. LocalDateTime: Full Appointment Record ---");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy 'at' hh:mm a");
        System.out.println("Appointment Confirmed: " + appointmentDateTime.format(formatter));

        // --------------------------------------------------------
        // 4. Period — How many days until the appointment?
        // --------------------------------------------------------
        Period daysUntil = Period.between(today, appointmentDate);

        System.out.println("\n--- 4. Period: Days Until Appointment ---");
        System.out.println("Days remaining : " + daysUntil.getDays() + " day(s)");

        // --------------------------------------------------------
        // 5. Duration — How long is the consultation?
        // --------------------------------------------------------
        LocalTime consultStart = LocalTime.of(10, 15);
        LocalTime consultEnd   = LocalTime.of(10, 45);
        Duration consultLength = Duration.between(consultStart, consultEnd);

        System.out.println("\n--- 5. Duration: Consultation Length ---");
        System.out.println("Consultation duration: " + consultLength.toMinutes() + " minutes");

        // --------------------------------------------------------
        // 6. ZonedDateTime — Patient in a different timezone (global hospital)
        // --------------------------------------------------------
        ZonedDateTime indiaTime   = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime londonTime  = indiaTime.withZoneSameInstant(ZoneId.of("Europe/London"));

        System.out.println("\n--- 6. ZonedDateTime: Multi-Timezone Appointment Reminder ---");
        System.out.println("Appointment time (India) : " + indiaTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm z")));
        System.out.println("Same time in London      : " + londonTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm z")));

        // --------------------------------------------------------
        // 7. ChronoUnit — Calculate exact age from date of birth
        // --------------------------------------------------------
        LocalDate patientDob = LocalDate.of(1990, Month.JUNE, 15);
        long patientAge = ChronoUnit.YEARS.between(patientDob, today);

        System.out.println("\n--- 7. ChronoUnit: Patient Age Calculation ---");
        System.out.println("Patient Date of Birth : " + patientDob);
        System.out.println("Patient Age           : " + patientAge + " years");
    }
}
