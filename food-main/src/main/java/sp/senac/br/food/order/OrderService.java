package sp.senac.br.food.order;

import org.springframework.stereotype.Service;

import sp.senac.br.food.observer.OrderStatusObserver;
import sp.senac.br.food.views.HomeView;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final List<OrderStatusObserver> listeners = new ArrayList<>();

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(String product) {
        var order = Order.builder()
                .id(null)
                .product(product)
                .status(OrderStatus.PENDING)
                .build();
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public void advanceOrderStatus(Order order) {
        var status = switch (order.getStatus()) {
            case PENDING -> OrderStatus.PREPARING;
            case PREPARING -> OrderStatus.IN_TRANSIT;
            case IN_TRANSIT, DELIVERED -> OrderStatus.DELIVERED;
        };
        order.setStatus(status);
        orderRepository.save(order);
        notifyListeners(order);
    }

    public void setView(HomeView view) {
        listeners.add(new KitchenListener(view));
        listeners.add(new DeliveryListener(view));
    }

    private void notifyListeners(Order order) {
        for (OrderStatusObserver listener : listeners) {
            listener.update(order);
        }
    }
}
