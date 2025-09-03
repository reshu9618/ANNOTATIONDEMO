package reshma.AnnotationDemo;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Column;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    private int eid;

    @Column(name = "ename", nullable = false, length = 100)
    private String ename;

    @Column(name = "esal", nullable = false)
    private int esal;

    // Getters & Setters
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

    public int getEsal() {
        return esal;
    }
    public void setEsal(int esal) {
        this.esal = esal;
    }

    @Override
    public String toString() {
        return "Employee [eid=" + eid + ", ename=" + ename + ", esal=" + esal + "]";
    }
}
