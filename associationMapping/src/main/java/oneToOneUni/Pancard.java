package oneToOneUni;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "PANCARD")
public class Pancard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "pan_number", unique = true)
    private String number;

    @Column(name = "dob")
    private LocalDate dateOfBirth;

    public Pancard() {}

    public Pancard(String number, LocalDate dateOfBirth) {
        this.number = number;
        this.dateOfBirth = dateOfBirth;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    @Override
    public String toString() {
        return "Pancard [id=" + id + ", number=" + number + ", dob=" + dateOfBirth + "]";
    }
}