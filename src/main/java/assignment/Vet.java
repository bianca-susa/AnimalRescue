package assignment;

public class Vet {
    private String name;
    private String specialization;

    public Vet()
    {

    }
    public Vet(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    public void consultAnimal()
    {
        System.out.println("Vet consults animal.");
    }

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
