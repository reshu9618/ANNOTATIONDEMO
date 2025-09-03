package reshma.AnnotationDemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        // Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Employee.class)   // Register Entity
                .buildSessionFactory();

        // Create Session
        Session session = factory.openSession();

        try {
            Transaction tx = session.beginTransaction();

            // Create Employee object
            Employee e1 = new Employee();
            e1.setEid(2);
            e1.setEname("xyz");
            e1.setEsal(50000);

            // Save Employee
            session.persist(e1);

            tx.commit();
            System.out.println("Employee saved: " + e1);
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }
}
