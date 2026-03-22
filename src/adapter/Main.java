package adapter;

import adapter.delivery.IInternalDeliveryService;
import adapter.delivery.factory.DeliveryFactory;

public class Main {
    public static void main(String[] args) {
        IInternalDeliveryService service1 = DeliveryFactory.getService("internal");
        service1.deliverOrder("ORD-1");
        System.out.println(service1.getDeliveryStatus("ORD-1"));

        IInternalDeliveryService service2 = DeliveryFactory.getService("externalA");
        service2.deliverOrder("123");
        System.out.println(service2.getDeliveryStatus("123"));

        IInternalDeliveryService service3 = DeliveryFactory.getService("externalB");
        service3.deliverOrder("ORD-2");
        System.out.println(service3.getDeliveryStatus("ORD-2"));

        IInternalDeliveryService service4 = DeliveryFactory.getService("externalC");
        service4.deliverOrder("ORD-3");
        System.out.println(service4.getDeliveryStatus("ORD-3"));
    }
}
