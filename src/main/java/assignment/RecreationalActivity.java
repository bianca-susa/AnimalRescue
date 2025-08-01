package assignment;

public class RecreationalActivity {
    private String name;

    public RecreationalActivity()
    {

    }
    public RecreationalActivity(String name) {
        this.name = name;
    }

    public void startActivity()
    {
        System.out.println("Start recreational activity.");
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }
}
