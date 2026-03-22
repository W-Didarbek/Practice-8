package adapter.delivery.factory;

import adapter.delivery.IInternalDeliveryService;
import adapter.delivery.InternalDeliveryService;
import adapter.delivery.adapters.AdapterA;
import adapter.delivery.adapters.AdapterB;
import adapter.delivery.adapters.AdapterC;

public class DeliveryFactory {
    public static IInternalDeliveryService getService(String type) {
        switch (type) {
            case "internal": return new InternalDeliveryService();
            case "externalA": return new AdapterA();
            case "externalB": return new AdapterB();
            case "externalC": return new AdapterC();
            default: return new InternalDeliveryService();
        }
    }
}