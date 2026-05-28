import javax.swing.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class meeting   {
    String titel;
    LocalDateTime startzeit;
    LocalDateTime endzeit;
    String ort;
    String teilnehmer;
    String status;

    public meeting(String titel, LocalDateTime startzeit, int dauerMinuten, String ort, String teilnehmer){
        this.titel = titel;
        this.startzeit = startzeit;
        this.endzeit = startzeit.plusMinutes(dauerMinuten);
        this.ort = ort;
        this.teilnehmer = teilnehmer;
        this.status = "abgelehnt";
    }

    public LocalDateTime getStartzeit() {
        return startzeit;
    }

    public LocalDateTime getEndzeit() {
        return endzeit;
    }

    public int getDauerMinuten() {
        return (int) Duration.between(startzeit, endzeit).toMinutes();
    }

    public String getStatus() {
        return status;
    }

    public boolean ueberlappMit(meeting anderes) {
        return !(this.endzeit.isBefore(anderes.startzeit) ||
                this.startzeit.isAfter(anderes.endzeit));
    }

    public void pruefen(ArrayList<meeting> alleMeetings) {
        for (meeting m : alleMeetings) {
            if (m.getStatus().equals("akzeptiert") &&
            this.ueberlappMit(m) &&
            !m.equals(this)) {
                System.out.println("-" + this.titel + " wurde abgelehnt.");
                System.out.println(" Grund: Überlappung mit " + m.titel);
                return;
            }
        }
        this.status = "akzeptiert";
        System.out.println("-" + this.titel + " wurde aktzeptiert.");
    }

    public void anzeigen() {
        System.out.println("Meeting");
        System.out.println("Titel: " + titel + " [" + status.toUpperCase() + "]");
        System.out.println("Zeit: " + startzeit + " - " + endzeit);
        System.out.println("Dauer: " + getDauerMinuten() + " Minuten");
        System.out.println("Teilnehmer: " + teilnehmer);
        System.out.println();
    }
}
