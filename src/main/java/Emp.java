import javax.persistence.*;

@Entity
@Table(name = "emp")
public class Emp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int eid;
    
    private String ename;
    private double sal;
    private String desig;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "deptno")
    private Dept dept;
    
    // Constructors
    public Emp() {
        super();
    }
    
    public Emp(String ename, double sal, String desig, Dept dept) {
        this.ename = ename;
        this.sal = sal;
        this.desig = desig;
        this.dept = dept;
    }
    
    // Getters and Setters
    public int getEid() {
        return eid;
    }
    
    public void setEid(int eid) {
        this.eid = eid;
    }
    
    public String getEname() {
        return ename;
    }
    
    public void setEname(String ename) {
        this.ename = ename;
    }
    
    public double getSal() {
        return sal;
    }
    
    public void setSal(double sal) {
        this.sal = sal;
    }
    
    public String getDesig() {
        return desig;
    }
    
    public void setDesig(String desig) {
        this.desig = desig;
    }
    
    public Dept getDept() {
        return dept;
    }
    
    public void setDept(Dept dept) {
        this.dept = dept;
    }
    
    @Override
    public String toString() {
        return "Emp [eid=" + eid + ", ename=" + ename + ", sal=" + sal + ", desig=" + desig + "]";
    }
}