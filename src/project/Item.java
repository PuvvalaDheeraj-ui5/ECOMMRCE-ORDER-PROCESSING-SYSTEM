package project;

public class Item {
    public String id, name;
    public double price;
    public int stock;

    public Item(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void buy(int qty) throws OutOfStockException {
        if (qty > stock) {
            throw new OutOfStockException(
                "Only " + stock + " items available for " + name
            );
        }
        stock -= qty;
    }
}
