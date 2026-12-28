//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 3: Polymorphism

public class Intern extends Employee {
 public Intern(String staffId, String name) {
        super(staffId, name, 1200.0);
    }
// this is for an intern with 1200 cedis stipend...pretty cool ngl
 @Override
    public String getRole() {
        return "Intern";
    }
}
//need to work on my code arrangement