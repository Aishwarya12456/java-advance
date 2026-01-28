
import java.util.*;
public class shoppingcart {
    public static void main(String[] args){
        ArrayList<String>cart=new ArrayList<>();
        cart.add("pen");
        cart.add("milk");
        cart.add("bread");
        cart.add("apple");
        cart.add("mango");
        cart.add("Bargon");
        cart.add("Pepsi");
        System.out.println("Cart Items: " + cart);
        System.out.println("Cart Size: " + cart.size());
        cart.remove("apple");
        System.out.println("\nAfter removing Headphones:");
        System.out.println("Cart Items: " + cart);
        System.out.println("Cart Size: " + cart.size());
        int index = cart.indexOf("Tea powder");
        if (index != -1) {
            cart.set(index, "Tea powder (Qty: 2)");
        } else {
            cart.add("Tea powder (Qty: 1)");
        }
        System.out.println("\nAfter updating product quantity:");
        for (String product : cart) {
            System.out.println(product);
        }
        System.out.println("Final Cart Size: " + cart.size());


    }
}
