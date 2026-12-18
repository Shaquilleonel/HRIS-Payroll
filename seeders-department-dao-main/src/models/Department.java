package models;

public class Department {
    
    // values
    private int id;
    private String department_name;
    private String description;


    // constructor
    public Department(String department_name, String description) {
        this.department_name = department_name;
        this.description = description;
    }

    //getters

    public int getId() {
        return id;
    }

    public String getDepartmentName() {
        return department_name;
    }

    public String getDescription() {
        return description;
    }

    // setters
    
    public void setId(int Id) {
        this.id = Id;
    }

    public void setDepartmentName(String departmentName) {
        this.department_name = departmentName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // override info to readable string

    @Override 
    public String toString() {
        return "[" + id + "] " + department_name + " - " + description;
    }

}
