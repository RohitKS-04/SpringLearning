package bike.example.setter.injection;

public class Bike {
    Specification specification = new Specification();

    public void setSpecification(Specification specification){
        this.specification = specification;
    }

    public void displayInfo(){
        System.out.println("Bike Info: " + specification);
    }
}

