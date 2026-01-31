package bike.example.constructor.injection;

public class Bike {
    Specification specification = new Specification();

    Bike(Specification specification){
        this.specification = specification;
    }

    public void displayInfo(){
        System.out.println("Bike Information: " + specification);
    }
}
