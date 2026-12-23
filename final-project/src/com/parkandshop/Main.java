package src.com.parkandshop;

import javafx.application.Application;
import src.com.parkandshop.view.owner.OwnerDashboard;

public class Main {

public static void main(String[] args) {  
    System.out.println("Hello world!");  

    Application.launch(OwnerDashboard.class, args);  
}

}