class OutOfStockException extends Exception {
    public OutOfStockException(String message) {

        super(message);
    }
}
public class OnlineShoppingSystem {


    public static void buyProduct(int quantity) throws OutOfStockException {
        int availableStock =100;
        if (quantity > availableStock) {
            throw new OutOfStockException("Order Failed " + availableStock );
        } else {
            availableStock -= quantity;
            System.out.println("Order successful " + quantity);
            System.out.println("Remaining stock: " + availableStock);
        }
    }
    public static void main(String[] args) {
        try {
            buyProduct(8);
            buyProduct(125);
        } catch (OutOfStockException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}