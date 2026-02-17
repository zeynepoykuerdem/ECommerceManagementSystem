package src;

import java.util.ArrayList;

public class Application {
    private ArrayList<Product> products;
    private String name;

    public ArrayList<Product> getProducts() {
        return products;
    }

    public String getName() {
        return name;
    }


    public Application(String name) {
        products= new ArrayList<>();
        this.name = name;
    }


}
