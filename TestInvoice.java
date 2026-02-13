package week03;

public class TestInvoice {
    public static void main(String[] args) {
        Invoice item = new Invoice("123", "Hammer", 5, 12.5);
        System.out.println("Part Number: " + item.getPartNumber());
        System.out.println("Description: " + item.getPartDescription());
        System.out.println("Quantity: " + item.getQuantity());
        System.out.println("Price per Item: $" + item.getPricePerItem());
    }
}
