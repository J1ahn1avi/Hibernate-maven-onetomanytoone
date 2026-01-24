import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeptEmpSaveClient {
    public static void main(String args[]) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        
        // Create a new department
        Dept dept = new Dept();
        dept.setDeptname("batch1");
        dept.setLoc("ban1");
        
        // Create employees
        Emp e1 = new Emp();
        e1.setEname("cdc");
        e1.setSal(30000.00);
        e1.setDesig("e");
        e1.setDept(dept);
        
        Emp e2 = new Emp();
        e2.setEname("sdc");
        e2.setSal(70000.00);
        e2.setDesig("t");
        e2.setDept(dept);
        
        Emp e3 = new Emp();
        e3.setEname("ddc");
        e3.setSal(90000.00);
        e3.setDesig("e");
        e3.setDept(dept);
        
        Emp e4 = new Emp();
        e4.setEname("fdc");
        e4.setSal(40000.00);
        e4.setDesig("d");
        e4.setDept(dept);
        
        // Create employee list and set it to department
        List<Emp> empList = new ArrayList<>();
        empList.add(e1);
        empList.add(e2);
        empList.add(e3);
        empList.add(e4);
        dept.setEmpList(empList);
        
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        
        try {
            // Save the department (employees will be saved automatically due to cascade)
            session.save(dept);
            tx.commit();
            System.out.println("Transaction Successful!!");
            System.out.println("Saved Department ID: " + dept.getDeptno());
        } catch(Exception e) {
            if(tx != null) tx.rollback();
            System.out.println("Transaction Failed ");
            e.printStackTrace();
        } finally {
            session.close();
            sf.close();
        }
    }
}