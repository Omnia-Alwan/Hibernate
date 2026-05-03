package omnia.hibernatedemo1;

import omnia.hibernatedemo1.domain.Book;
import omnia.hibernatedemo1.domain.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class clearCloseDemo {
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
    private void clear(){
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();
        Book b=new Book("2345","Spring..");
        Person person1= new Person("Omnia","Alwan");
        System.out.println("1...............");
        em.persist(b);
        System.out.println("2...............");
        b.setTitle("Hibernate");
        System.out.println("3................");
        em.flush();
        System.out.println("4..................");
        em.clear();
        System.out.println("5................."+em.contains(b));
        em.getTransaction().commit();
        System.out.println("6...............");
        em.close();

    }
    public static void main(String[] args){
        clearCloseDemo main= new clearCloseDemo();
        //main.clear();

    }


}
