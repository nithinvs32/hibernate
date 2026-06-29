package oneToOneUni;

import javax.persistence.*;

@Entity
@Table(name = "PERSON")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "phone")
    private String phone;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pancard_id")
    private Pancard pancard;

    public Person() {}

    public Person(String name, String phone, Pancard pancard) {
        this.name = name;
        this.phone = phone;
        this.pancard = pancard;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Pancard getPancard() { return pancard; }
    public void setPancard(Pancard pancard) { this.pancard = pancard; }

    @Override
    public String toString() {
        return "Person [id=" + id + ", name=" + name + 
               ", phone=" + phone + ", pancard=" + pancard + "]";
    }
}