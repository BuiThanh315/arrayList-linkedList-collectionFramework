import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductManager {
    private List<Product> products = new ArrayList<>();

    public void add(Product element){
        products.add(element);
    }

    public void edit(String id, String newName, double newPrice){
        for (Product product : products){
            if (id.equals(product.getId())){
                product.setName(newName);
                product.setPrice(newPrice);
                break;
            }
        }
    }

    public void delete(String id){
        products.removeIf(product -> product.getId().equals(id));
    }

    public void display(){
        for (Product product : products){
            System.out.println(product);
        }
    }

    public void search(String name){
        for (Product product : products){
            if (product.getName().toLowerCase().contains(name.toLowerCase())){
                System.out.println(product.toString());
            }
        }
    }

    public void sortAscendingPrice(){
        products.sort((product1, product2) -> Double.compare(product1.getPrice(), product2.getPrice()));
    }

    public void sortDescendingPrice(){
        products.sort((product1, product2) -> Double.compare(product2.getPrice(), product1.getPrice()));
    }
}
