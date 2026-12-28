package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember{
    private int age;
    private int yearsInService;
    private String name;

    public myAbstractCrewMember(int age, int yearsInService, String name) {
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }
    @Override
    public String getName() {
		return name;
	}

	@Override
	public int getAge() {
		return age;
	}

	@Override
	public int getYearsInService() {
		return yearsInService;
	}

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {return true;}
        if (!(obj instanceof myAbstractCrewMember)) {return false;}
        myAbstractCrewMember other = (myAbstractCrewMember) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }


}
