package omnia.hibernatedemo1;

import omnia.hibernatedemo1.domain.Person;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        EntityManagerFactory factory=Persistence.createEntityManagerFactory("hibernate-demo");
        EntityManager em=factory.createEntityManager();

        em.getTransaction().begin();

        em.getTransaction().commit();

        factory.close();

    }
}