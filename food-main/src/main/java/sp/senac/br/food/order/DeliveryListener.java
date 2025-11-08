package sp.senac.br.food.order;

import sp.senac.br.food.observer.OrderStatusObserver;
import sp.senac.br.food.views.HomeView;

public class DeliveryListener implements OrderStatusObserver {

    private final HomeView homeView;

    public DeliveryListener(HomeView homeView) {
        this.homeView = homeView;
    }

    @Override
    public void update(Order order) {
        if (order.getStatus() == OrderStatus.IN_TRANSIT) {
            homeView.addToDeliveryPane(order);
            homeView.showNotification("Pedido " + order.getId() + " saiu para entrega!");
        }
    }
}
