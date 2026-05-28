import java.time.LocalDateTime;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        kalender kalender = new kalender();

        meeting m1 = new meeting("Team-Besprechung",
                LocalDateTime.of(2026, 5, 28, 10, 0), 60, "Raum 42", "Max, Anna, Tim");

        meeting m2 = new meeting("Kundenmeeting",
                LocalDateTime.of(2026, 5, 28, 10, 30), 90, "Online", "Meier GmbH");

        meeting m3 = new meeting("Jour Fixe",
                LocalDateTime.of(2026, 5, 28, 14, 0), 45, "Raum A", "Abteilungsleiter");

        meeting m4 = new meeting("Lunch Meeting",
                LocalDateTime.of(2026, 5, 28, 10, 15), 30, "Cafeteria", "Projekt-Team");

        kalender.addMeeting(m1);
        kalender.addMeeting(m2);
        kalender.addMeeting(m3);
        kalender.addMeeting(m4);

        for (meeting m : kalender.meetings) {
            m.pruefen(kalender.meetings);
        }

        kalender.zeigeAlle();
    }
}