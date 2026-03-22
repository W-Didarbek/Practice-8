package adapter.delivery;


import java.util.HashMap;
import java.util.Map;

public class InternalDeliveryService implements IInternalDeliveryService {
    private Map<String, String> orders = new HashMap<>();

    @Override
    public void deliverOrder(String orderId) {
        orders.put(orderId, "Доставляется");
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return orders.getOrDefault(orderId, "Не найден");
    }
}