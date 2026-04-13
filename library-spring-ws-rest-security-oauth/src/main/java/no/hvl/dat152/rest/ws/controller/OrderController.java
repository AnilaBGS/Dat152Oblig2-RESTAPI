/**
 * 
 */
package no.hvl.dat152.rest.ws.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import no.hvl.dat152.rest.ws.exceptions.OrderNotFoundException;
import no.hvl.dat152.rest.ws.exceptions.UnauthorizedOrderActionException;
import no.hvl.dat152.rest.ws.exceptions.UserNotFoundException;
import no.hvl.dat152.rest.ws.model.Order;
import no.hvl.dat152.rest.ws.service.OrderService;

/**
 * @author tdoy
 */
@RestController
@RequestMapping("/elibrary/api/v1")
public class OrderController {

	// TODO authority annotation

	@Autowired
	private OrderService orderService;

	// From project part 2*
	// TODO authority annotation

	// TODO - getAllBorrowOrders (@Mappings, URI=/orders, and method) + filter by
	// expiry and paginate
	@GetMapping("/orders")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<Object> getAllBorrowOrders() {

		List<Order> orders = orderService.findAllOrders();

		if (orders.isEmpty())
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);

		return new ResponseEntity<>(orders, HttpStatus.OK);
	}

	// TODO - getBorrowOrder (@Mappings, URI=/orders/{id}, and method)
	@GetMapping("/orders/{id}")
	@PreAuthorize("hasAuthority('USER')")
	public ResponseEntity<Order> getBorrowOrder(@PathVariable("id") Long id) throws OrderNotFoundException {

		Order order = orderService.findOrder(id);

		if (order != null)
			return new ResponseEntity<>(order, HttpStatus.OK);

		return new ResponseEntity<>(order, HttpStatus.NOT_FOUND);
	}

	// TODO - updateOrder (@Mappings, URI=/orders/{id}, and method)
	@PutMapping("/orders/{id}")
	@PreAuthorize("hasAuthority('USER')")
	public ResponseEntity<Order> updateOrder(@PathVariable("id") Long id, @RequestBody Order order)
			throws OrderNotFoundException {

		Order uOrder = orderService.updateOrder(order, id);

		return new ResponseEntity<>(uOrder, HttpStatus.OK);
	}

	// TODO - deleteBookOrder (@Mappings, URI=/orders/{id}, and method)
	@DeleteMapping("/orders/{id}")
	@PreAuthorize("hasAuthority('USER')") // Not sure about this one, mabye just admin can delete an order?
	public ResponseEntity<Object> deleteBookOrder(@PathVariable("id") Long id) throws OrderNotFoundException {

		orderService.deleteOrder(id);

		return new ResponseEntity<>("Order with id " + id + " was deleted!", HttpStatus.OK);
	}
}
