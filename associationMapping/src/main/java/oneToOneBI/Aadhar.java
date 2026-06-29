package oneToOneBI;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "AADHAR")
public class Aadhar {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "aadhar_number", unique = true)
	private String number;

	@Column(name = "dob")
	private LocalDate dateOfBirth;

	// Bidirectional - Aadhar owns the FK (only one can be owned class )
	// @JoinColumn puts the FK column user_id in AADHAR table which is new coloumn
	// for the FC
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "user_id", unique = true)
	private User user;

	public Aadhar() {
	}

	public Aadhar(String number, LocalDate dateOfBirth) {
		this.number = number;
		this.dateOfBirth = dateOfBirth;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "Aadhar [id=" + id + ", number=" + number + ", dob=" + dateOfBirth + "]";
	}
}
