import java.util.List;

public class Phone {
    private String model;
    private List<String> contacts;

    public Phone(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
