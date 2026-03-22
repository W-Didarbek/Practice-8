package adapter.delivery.adapters;

import adapter.delivery.IInternalDeliveryService;
import adapter.delivery.external.ExternalServiceC;

public class AdapterC implements IInternalDeliveryService {
    private ExternalServiceC service = new ExternalServiceC();

    @Override
    public void deliverOrder(String orderId) {
        service.processDelivery(orderId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return service.getDeliveryInfo(orderId);
    }
}