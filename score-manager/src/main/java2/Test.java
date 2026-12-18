interface Payable {
    double getAmount();
}

class Order implements Payable {
    private double unitPrice;
    private int quantity;
    public Order(double unitPrice,int quantity) {
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }
    @Override
    public double getAmount() {
        return unitPrice * quantity;
    }
}

class DiscountOrder extends Order {
    private double discount;
    public DiscountOrder(double unitPrice,int quantity,double discount) {
        super(unitPrice,quantity);
        this.discount = discount;
    }
    @Override
    public double getAmount() {
        return super.getAmount() * discount;
    }
}

public class Test {
    public static void main(String[] args) {
        Payable p1 = new Order(20.0,3);
        double money = p1.getAmount();
        System.out.println(money);
        p1 = new DiscountOrder(20.0,3,0.8);
        money = p1.getAmount();
        System.out.println(money);
    }
}