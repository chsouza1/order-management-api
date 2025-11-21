package service;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

import domain.*;

@Stateless
public class OrderServiceBean {

    @PersistenceContext(unitName = "orderPU")
    private EntityManager em;

    public Order createOrder(Order order) {
        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }

        order.recalculateTotal();
        em.persist(order);
        return order;
    }

    public List<Order> listAll() {
        return em.createQuery("SELECT o FROM Order o", Order.class)
                .getResultList();
    }

    public List<Order> findByCustomer(Long customerId) {
        return em.createQuery(
                        "SELECT o FROM Order o WHERE o.customer.id = :customerId",
                        Order.class)
                .setParameter("customerId", customerId)
                .getResultList();
    }

    public Order findById(Long id) {
        return em.find(Order.class, id);
    }

    public Order changeStatus(Long orderId, OrderStatus status) {
        Order order = em.find(Order.class, orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }
        order.setStatus(status);
        return order;
    }
