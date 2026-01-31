package bike.example.constructor.injection;

public class Specification {
    public String make;
    public String model;

    public void setMake(String make){
        this.make = make;
    }

    public String getMake(){
        return make;
    }

    public void setModel(String model){
        this.model = model;
    }

    public String getModel(){
        return model;
    }

    @Override
    public String toString() {
        return "Specification{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
