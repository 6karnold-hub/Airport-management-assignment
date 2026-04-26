import java.util.List;

/**
 * CabinCrew subclass of Staff.
 */
public class CabinCrew extends Staff {

    private List<String> languageSkills;

    public CabinCrew() {
        super();
        this.languageSkills = List.of("English");
    }

    public CabinCrew(String staffId, String name, double salary, List<String> languageSkills) {
        super(staffId, name, "Cabin Crew", salary);
        this.languageSkills = languageSkills;
    }

    public List<String> getLanguageSkills()              { return languageSkills; }
    public void setLanguageSkills(List<String> skills)   { this.languageSkills = skills; }

    @Override
    public String getStaffType() { return "Cabin Crew [Languages: " + languageSkills + "]"; }

    @Override
    public String toString() {
        return "CabinCrew{languageSkills=" + languageSkills + ", " + super.toString() + "}";
    }
}
