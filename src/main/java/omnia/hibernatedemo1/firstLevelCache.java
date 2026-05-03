package omnia.hibernatedemo1;

import omnia.hibernatedemo1.domain.Book;
import omnia.hibernatedemo1.domain.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class firstLevelCache {
    static EntityManagerFactory factory= Persistence.createEntityManagerFactory("hibernate-demo");

    private void persist(){
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();
        Book b=new Book("2345","Spring..");

        Person person1= new Person("Omnia","Alwan");
        System.out.println("1...............");
        em.persist(b);
        System.out.println("2...............");
        em.getTransaction().commit();
        System.out.println("3...............");
        em.close();

    }
    private void retrieval(){
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();
        Book b=new Book("2345","Spring..");

        System.out.println("1...............");
        em.persist(b);
        System.out.println("2...............");
        Book b2=em.find(Book.class,"2345");
        b2.setTitle("Hibernate");
        System.out.println("3."+b2.getTitle());
        em.getTransaction().commit();
        System.out.println("4...............");
        em.close();

    }
    private void update(){
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();
        Book b=new Book("2345","Spring..");
        Person person1= new Person("Omnia","Alwan");
        System.out.println("1...............");
        em.persist(person1);
        System.out.println("2...............");
        //b.setTitle("Hibernate");
        person1.setFirstName("Ali");
        System.out.println("3................"+ person1.getFirstName());
        em.getTransaction().commit();
        System.out.println("4...............");
        em.close();

    }

    private void remove(){
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();
        Book b=new Book("2345","Spring..");
        Person person1= new Person("Omnia","Alwan");
        System.out.println("1...............");
        em.persist(person1);
        System.out.println("2...............");
        person1.setFirstName("Ali");
        System.out.println("3................");
        em.remove(person1);
        System.out.println("4................."+em.contains(person1));
        em.getTransaction().commit();
        System.out.println("5...............");
        em.close();

    }



    public static void main(String[] args){
        firstLevelCache main=new firstLevelCache();
        //main.retrieval();
        //main.update();
        //main.remove();
        //main.persist();
        factory.close();
    }
}
