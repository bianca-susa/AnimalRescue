package assignment;

public abstract class Vet {
    private String name;
    private String specialization;

    public Vet()
    {

    }
    public Vet(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    public abstract void consultAnimal();

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String newSpecialization) {
        this.specialization = newSpecialization;
    }
}
