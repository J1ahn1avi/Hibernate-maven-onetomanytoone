import org.hibernate.*;
import java.util.*;

public class DeptEmpCRUDClient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SessionFactory sf = HibernateUtil.getSessionFactory();

        while (true) {
            System.out.println("\n--- Dept-Employee CRUD Menu ---");
            System.out.println("1. Create Department");
            System.out.println("2. Add Employee to Department");
            System.out.println("3. List Departments");
            System.out.println("4. List Employees by Department");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            Session session = sf.openSession();
            Transaction tx = session.beginTransaction();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter dept name: ");
                        String dname = sc.next();
                        System.out.print("Enter location: ");
                        String loc = sc.next();
                        Dept dept = new Dept();
                        dept.setDeptname(dname);
                        dept.setLoc(loc);
                        session.save(dept);
                        break;

                    case 2:
                        System.out.print("Enter dept id: ");
                        int did = sc.nextInt();
                        Dept d = session.get(Dept.class, did);
                        if (d != null) {
                            System.out.print("Enter emp name: ");
                            String ename = sc.next();
                            System.out.print("Enter salary: ");
                            double sal = sc.nextDouble();
                            System.out.print("Enter designation: ");
                            String desig = sc.next();
                            Emp e = new Emp();
                            e.setEname(ename);
                            e.setSal(sal);
                            e.setDesig(desig);
                            e.setDept(d);
                            session.save(e);
                        } else {
                            System.out.println("Department not found!");
                        }
                        break;

                    case 3:
                        List<Dept> depts = session.createQuery("from Dept", Dept.class).list();
                        for (Dept dep : depts) {
                            System.out.println(dep.getDeptno() + " - " + dep.getDeptname() + " (" + dep.getLoc() + ")");
                        }
                        break;

                    case 4:
                        System.out.print("Enter dept id: ");
                        int deptId = sc.nextInt();
                        Dept deptObj = session.get(Dept.class, deptId);
                        if (deptObj != null) {
                            for (Emp emp : deptObj.getEmpList()) {
                                System.out.println(emp.getEid() + " - " + emp.getEname() + " - " + emp.getDesig());
                            }
                        }
                        break;

                    case 5:
                        System.out.print("Enter emp id: ");
                        int eid = sc.nextInt();
                        Emp emp = session.get(Emp.class, eid);
                        if (emp != null) {
                            System.out.print("Enter new salary: ");
                            double newSal = sc.nextDouble();
                            emp.setSal(newSal);
                            session.update(emp);
                        }
                        break;

                    case 6:
                        System.out.print("Enter emp id: ");
                        int empId = sc.nextInt();
                        Emp empDel = session.get(Emp.class, empId);
                        if (empDel != null) {
                            session.delete(empDel);
                        }
                        break;

                    case 7:
                        session.close();
                        sf.close();
                        System.exit(0);
                }
                tx.commit();
            } catch (Exception e) {
                tx.rollback();
                e.printStackTrace();
            } finally {
                session.close();
            }
        }
    }
}
