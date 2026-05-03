package omnia.hibernatedemo1.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.engine.loading.internal.LoadContexts;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Date;
@Setter
@Getter
@AllArgsConstructor
@Entity
public class Person  {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    //@Column(name = "fname")
    private String firstName;
    //@Column(name = "lname", length = 20)
    private String lastName;
    public Person(String fname, String lname){
        this.firstName=fname;
        this.lastName=lname;
    }


}
