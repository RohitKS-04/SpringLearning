package bike.example.setter.injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args){
        ApplicationContext context = new ClassPathXmlApplicationContext("ExampleSetterInjection.xml");
        Bike bike = (Bike) context.getBean("myBike");
        bike.displayInfo();
    }
}
