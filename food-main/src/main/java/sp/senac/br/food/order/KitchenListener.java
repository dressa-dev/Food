package sp.senac.br.food.order;

import sp.senac.br.food.observer.OrderStatusObserver;
import sp.senac.br.food.views.HomeView;

public class KitchenListener implements OrderStatusObserver {

    private final HomeView homeView;

    public KitchenListener(HomeView homeView) {
        this.homeView = homeView;
    }

    @Override
    public void update(Order order) {
        if (order.getStatus() == OrderStatus.PREPARING) {
            homeView.addToKitchen(order);
            homeView.addLog("Pedido " + order.getId() + " foi enviado para a cozinha.");
        }
    }
}
