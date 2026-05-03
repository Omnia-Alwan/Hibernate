package omnia.hibernatedemo1;

import omnia.hibernatedemo1.domain.Book;
import omnia.hibernatedemo1.domain.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class testMerge {

    static EntityManagerFactory factory=Persistence.createEntityManagerFactory("hibernate-demo");

    private void persistence(){
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();

        Person person1= new Person("Omnia","Alwan");
        em.persist(person1);
        em.getTransaction().commit();
        em.close();

    }
    private void merge(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();

        Person person1= em.find(Person.class, 1L);

        em.detach(person1);

        Person person2= em.find(Person.class, 1L);

        person1.setFirstName("Othman");
        person1=em.merge(person1);

        person1.setFirstName("Kholy");
        em.getTransaction().commit();
        em.close();
    }
    private void merge2(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();

        Person person1= new Person("Noha","Ali");
        person1=em.merge(person1);
        //only one hit to db, since it's surrogate key(ID=null)

        Book b1= new Book("111","Hibernate");
        b1=em.merge(b1);
        //two hits to db since it already has a natural key(ID!=Null), so it needs to check its existence in db(1st query)
        //then create it if not existent (2nd query)
        em.getTransaction().commit();
        em.close();
    }
    private void mergeVSpersist(){
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();

        Book b1= new Book("111","Hibernate");
        em.persist(b1);

        Book b2= new Book("111","Spring");
        em.persist(b2);
        //throws EntityExistsException

        /*Book b1= new Book("111","Hibernate");
        b1=em.merge(b1);

        Book b2= new Book("111","Spring");
        b2=em.merge(b2);
        //it updates existent book*/
        em.getTransaction().commit();
        em.close();
    }
    public static void main(String[] args) {
        testMerge main= new testMerge();

        main.mergeVSpersist();
        /*main.persistence();
        main.merge();*/

        factory.close();
    }
}
