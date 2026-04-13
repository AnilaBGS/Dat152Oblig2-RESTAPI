/**
 * 
 */
package no.hvl.dat152.rest.ws.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import no.hvl.dat152.rest.ws.exceptions.BookNotFoundException;
import no.hvl.dat152.rest.ws.exceptions.OrderNotFoundException;
import no.hvl.dat152.rest.ws.exceptions.UnauthorizedOrderActionException;
import no.hvl.dat152.rest.ws.exceptions.UserNotFoundException;
import no.hvl.dat152.rest.ws.model.Order;
import no.hvl.dat152.rest.ws.model.User;
import no.hvl.dat152.rest.ws.service.UserService;

/**
 * @author tdoy
 */
@RestController
@RequestMapping("/elibrary/api/v1")
public class UserController {

	// TODO authority annotation
	// From project part 2*
	@Autowired
	private UserService userService;

	@GetMapping("/users")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<Object> getUsers() {

		List<User> users = userService.findAllUsers();

		if (users.isEmpty())

			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		else
			return new ResponseEntity<>(users, HttpStatus.OK);
	}

	@GetMapping(value = "/users/{userid}")
	@PreAuthorize("hasAuthority('USER')")
	public ResponseEntity<Object> getUser(@PathVariable("userid") Long id)
			throws UserNotFoundException, OrderNotFoundException {

		User user = userService.findUser(id);

		return new ResponseEntity<>(user, HttpStatus.OK);

	}

	// TODO - createUser (@Mappings, URI=/users, and method)
	@PostMapping("/users")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<User> createUser(@RequestBody User user) {

		User newUser = userService.saveUser(user);

		return new ResponseEntity<>(newUser, HttpStatus.CREATED);
	}

	// TODO - updateUser (@Mappings, URI, and method)
	@PutMapping("/users/{userid}")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<User> updateUser(@PathVariable("userid") Long userid, @RequestBody User user)
			throws UserNotFoundException, BookNotFoundException { // Dont know why book dec need to be here

		User upUser = userService.updateUser(user, userid);

		return new ResponseEntity<>(upUser, HttpStatus.OK);
	}

	// TODO - deleteUser (@Mappings, URI, and method)
	@DeleteMapping("/users/{userid}")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<Object> deleteUser(@PathVariable("userid") Long userid) throws UserNotFoundException {

		userService.deleteUser(userid);

		return new ResponseEntity<>("User with the userid: " + userid + " was deleted!", HttpStatus.OK);
	}
	// TODO - getUserOrders (@Mappings, URI=/users/{id}/orders, and method)
	@GetMapping("/users/{userid}/orders")
	@PreAuthorize("hasAuthority('USER')")
	public ResponseEntity<Set<Order>> getUserOrders(@PathVariable("userid") Long userid) throws UserNotFoundException {

		Set<Order> orders = userService.getUserOrders(userid);

		return new ResponseEntity<>(orders, HttpStatus.OK);
	}

	// TODO - getUserOrder (@Mappings, URI=/users/{uid}/orders/{oid}, and method)
	@GetMapping("/users/{userid}/orders/{oid}")
	@PreAuthorize("hasAuthority('USER')")
	public ResponseEntity<Order> getUserOrder(@PathVariable("userid") Long userid, @PathVariable("oid") Long oid)
			throws UserNotFoundException {

		Order userOrder = userService.getUserOrder(userid, oid);

		return new ResponseEntity<>(userOrder, HttpStatus.OK);
	}

	// TODO - deleteUserOrder (@Mappings, URI, and method)
	@DeleteMapping("/users/{userid}/orders/{oid}")
	@PreAuthorize("hasAuthority('USER')")
	public ResponseEntity<Object> deleteUserOrder(@PathVariable("userid") Long userid, @PathVariable("oid") Long oid)
			throws UserNotFoundException {

		userService.deleteOrderForUser(userid, oid);

		return new ResponseEntity<>("Order for user with the oid " + oid + " was deleted!", HttpStatus.OK);
	}

	// /users/uid/orders/oid
	// TODO - createUserOrder (@Mappings, URI, and method) + HATEOAS links
	@PostMapping("/users/{userid}/orders")
	@PreAuthorize("hasAuthority('USER')")
	public ResponseEntity<Object> createUserOrder(@PathVariable("userid") Long userid, @RequestBody Order order) throws UserNotFoundException, OrderNotFoundException {
		
		if(order == null) {
			throw new OrderNotFoundException("Order was not found");
		}
		
		User user = userService.createOrdersForUsers(userid, order);
		
		addHateoasLinks(user.getOrders());
		System.out.println(user.getOrders());

		return new ResponseEntity<>(user.getOrders(), HttpStatus.CREATED);

	}

	public void addHateoasLinks(Set<Order> orders) throws OrderNotFoundException {
		for (Order order : orders) {
			Link rordersLink = linkTo(methodOn(OrderController.class).deleteBookOrder(order.getId()))
					.withRel("Update_Return_or_Cancel");
			order.add(rordersLink);
		}
	}
}