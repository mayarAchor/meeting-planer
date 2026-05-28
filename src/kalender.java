import java.util.ArrayList;

public class kalender {
    ArrayList<meeting> meetings = new ArrayList<>();

    public void addMeeting(meeting m) {
        for (meeting existing : meetings) {
            if (existing.getStatus().equals("akzeptiert") &&
                    m.ueberlappMit(existing)) {
                System.out.println("⚠️  WARNUNG: " + m.titel +
                        " überlappt mit akzeptiertem Termin: " + existing.titel);
            }
        }
        meetings.add(m);
    }

    public void zeigeAlle() {
        System.out.println("KALENDER");
        for (meeting m : meetings) {
            m.anzeigen();
        }
    }

    public void zeigeAkzeptiert() {
        System.out.println("AKZEPTIERTE TERMINE");
        for (meeting m : meetings) {
            if (m.getStatus().equals("akzeptiert")) {
                m.anzeigen();
            }
        }
    }
}