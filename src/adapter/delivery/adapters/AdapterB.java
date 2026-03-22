package adapter.delivery.adapters;

import adapter.delivery.IInternalDeliveryService;
import adapter.delivery.external.ExternalServiceB;

public class AdapterB implements IInternalDeliveryService {
    private ExternalServiceB service = new ExternalServiceB();

    @Override
    public void deliverOrder(String orderId) {
        service.sendPackage("Order_" + orderId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return service.checkPackageStatus("Order_" + orderId);
    }
}