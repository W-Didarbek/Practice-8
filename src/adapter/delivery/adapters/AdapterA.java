package adapter.delivery.adapters;

import adapter.delivery.IInternalDeliveryService;
import adapter.delivery.external.ExternalServiceA;

public class AdapterA implements IInternalDeliveryService {
    private ExternalServiceA service = new ExternalServiceA();

    @Override
    public void deliverOrder(String orderId) {
        service.shipItem(Integer.parseInt(orderId));
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return service.trackShipment(Integer.parseInt(orderId));
    }
}