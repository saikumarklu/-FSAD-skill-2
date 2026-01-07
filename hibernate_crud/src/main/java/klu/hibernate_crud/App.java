package klu.hibernate_crud;

import org.hibernate.cfg.Configuration;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import org.hibernate.Transaction;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Configuration config = new Configuration();
        config.configure("hiberante.cfg.xml");
        
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        
        //code
       
        Employee e = new Employee();
       // e.setId(3);
        e.setFn("Rushi");
        e.setLn("sai");
        e.setSal(1000);
        session.save(e);
        tx.commit();
        System.out.println("Record inserted successfully! ");
        
        
        Employee e1 = session.find(Employee.class, 1);
        System.out.println("Record retrived successfully!"+" "+e1.sal);
        
        		
         //update 
        
        Employee e2 = session.find(Employee.class,1);
        e2.setSal(2000);
        session.update(e2);
        Transaction tnx = session.beginTransaction();
        tnx.commit();
        System.out.println("Record updated successfully! ");
        
        // delete 
        Employee e3 = session.find(Employee.class, 3);
        session.delete(e3);
        Transaction trnx = session.beginTransaction();
        trnx.commit();
        System.out.println("Record deleted successfully! ");
        
        
         session.close();
        
        
    }
}
