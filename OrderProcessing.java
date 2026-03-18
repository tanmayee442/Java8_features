import java.util.*;
class Order {
int orderId; String status; double billAmount;
Optional<Double> tip;	// Optional for missing tip
Order(int orderId, String status, double billAmount, Double tip) {
this.orderId = orderId; this.status = status; this.billAmount = billAmount;
this.tip = Optional.ofNullable(tip); // safe handling
}
}
