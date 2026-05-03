package omnia.hibernatedemo1;

import omnia.hibernatedemo1.domain.Book;
import omnia.hibernatedemo1.domain.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class testRemove {
    static EntityManagerFactory factory= Persistence.createEntityManagerFactory("hibernate-demo");

    private void persist(){
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();
        Book b=new Book("2345","Spring..");
        Person person1= new Person("Omnia","Alwan");
        em.persist(person1);
        em.persist(b);
        em.getTransaction().commit();
        em.close();

    }

    private void removeNotManaged(){
        persist();
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();
        System.out.println("1................");
        //surrogate key =null -> no select
        //Person p=new Person("Omnia","Alwan");
//      natural key -> select statement
       // Book b=new Book("2345","Spring..");
        //Book b= em.find(Book.class,"2345");
        Person p= em.find(Person.class,1L);
        em.detach(p);
        System.out.println("2................");
        em.remove(p);
        System.out.println("3................");
        em.getTransaction().commit();
        System.out.println("4................");
        em.close();
    }
    private void removeManaged(){
        persist();
        EntityManager em=factory.createEntityManager();
        em.getTransaction().begin();
        System.out.println("1................");
        //Person p=em.find(Person.class,1L);
        Person p=em.getReference(Person.class,1L);
        //Book b=em.find(Book.class,"2345");
        //Book b=em.getReference(Book.class,"2345");
        System.out.println("2................");
        em.remove(p);
        System.out.println("3................");
        em.getTransaction().commit();
        System.out.println("4................");
        em.close();
    }

    public static void main(String[] args){
        testRemove main= new testRemove();

        main.removeManaged();
        factory.close();
    }
}
