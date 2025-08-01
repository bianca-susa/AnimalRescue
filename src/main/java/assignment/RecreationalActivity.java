package assignment;

public abstract class RecreationalActivity {
    private String name;

    public RecreationalActivity()
    {

    }
    public RecreationalActivity(String name) {
        this.name = name;
    }

    public abstract void startActivity();

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }
}
