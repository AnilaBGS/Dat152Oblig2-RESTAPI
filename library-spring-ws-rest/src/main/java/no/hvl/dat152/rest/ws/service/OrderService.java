/**
 * 
 */
package no.hvl.dat152.rest.ws.service;

import java.util.List;

import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import no.hvl.dat152.rest.ws.exceptions.BookNotFoundException;
import no.hvl.dat152.rest.ws.exceptions.OrderNotFoundException;
import no.hvl.dat152.rest.ws.model.Order;
import no.hvl.dat152.rest.ws.repository.OrderRepository;

/**
 * @author tdoy
 */
@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;

	public Order saveOrder(Order order) {

		return orderRepository.save(order);
		
	}

	public Order findOrder(Long id) throws OrderNotFoundException {

		Order order = orderRepository.findById(id).orElseThrow(
				() -> new OrderNotFoundException("Order with id: " + id + " not found in the order list!"));

		return order;
	}

	// TODO public void deleteOrder(Long id)
	public void deleteOrder(Long id) throws OrderNotFoundException {

		Order order = findOrder(id);
		orderRepository.delete(order);

	}

	// TODO public List<Order> findAllOrders()
	public List<Order> findAllOrders() {

		return orderRepository.findAll();
	}

	// TODO public List<Order> findByExpiryDate(LocalDate expiry, Pageable page)
	/*public List<Order> findByExpiryDate(LocalDate expiry, Pageable page) {

		return (List<Order>) orderRepository.findByExpiryBefore(expiry, page); 
	} */
	// Can I change from List<Order> to Page<Order>?????? 
	public Page<Order> findByExpiryDate(LocalDate expiry, Pageable page){
		
		return orderRepository.findByExpiryBefore(expiry, page);
	}

	// TODO public Order updateOrder(Order order, Long id)
	public Order updateOrder(Order order, long id) throws OrderNotFoundException {

		Order uOrder = orderRepository.findById(id)
				.orElseThrow(() -> new OrderNotFoundException("Order with the id: " + id + " not found!"));

		if (uOrder == null)
			return null;

		if (order == uOrder)
			return null; // If the order is the same, no changes were made

		uOrder.setExpiry(order.getExpiry());
		uOrder.setIsbn(order.getIsbn());
		
		saveOrder(uOrder);

		return uOrder;
	}
}