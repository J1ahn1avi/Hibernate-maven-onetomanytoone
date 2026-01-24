import javax.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "dept")
public class Dept {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int deptno;
    
    private String deptname;
    private String loc;
    
    @OneToMany(
            mappedBy = "dept",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<Emp> empList;
    
    // Constructors
    public Dept() {
        super();
    }
    
    public Dept(String deptname, String loc) {
        this.deptname = deptname;
        this.loc = loc;
    }
    
    // Getters and Setters
    public int getDeptno() {
        return deptno;
    }
    
    public void setDeptno(int deptno) {
        this.deptno = deptno;
    }
    
    public String getDeptname() {
        return deptname;
    }
    
    public void setDeptname(String deptname) {
        this.deptname = deptname;
    }
    
    public String getLoc() {
        return loc;
    }
    
    public void setLoc(String loc) {
        this.loc = loc;
    }
    
    public List<Emp> getEmpList() {
        return empList;
    }
    
    public void setEmpList(List<Emp> empList) {
        this.empList = empList;
    }
    
    // Helper method to add employee
    public void addEmployee(Emp emp) {
        empList.add(emp);
        emp.setDept(this);
    }
    
    @Override
    public String toString() {
        return "Dept [deptno=" + deptno + ", deptname=" + deptname + ", loc=" + loc + "]";
    }

	public void setEmpList(ArrayList<Object> arrayList) {
		// TODO Auto-generated method stub
		
	}


	
}