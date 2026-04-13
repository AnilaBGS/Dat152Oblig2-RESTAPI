/**
 * 
 */
package no.hvl.dat152.rest.ws.service;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.Link;
import org.springframework.stereotype.Service;

import no.hvl.dat152.rest.ws.controller.OrderController;
import no.hvl.dat152.rest.ws.exceptions.BookNotFoundException;
import no.hvl.dat152.rest.ws.exceptions.OrderNotFoundException;
import no.hvl.dat152.rest.ws.exceptions.UserNotFoundException;
import no.hvl.dat152.rest.ws.model.Book;
import no.hvl.dat152.rest.ws.model.Order;
import no.hvl.dat152.rest.ws.model.User;
import no.hvl.dat152.rest.ws.repository.OrderRepository;
import no.hvl.dat152.rest.ws.repository.UserRepository;

/**
 * @author tdoy
 */
@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	private OrderRepository orderRepository;

	
	public List<User> findAllUsers(){
		
		List<User> allUsers = (List<User>) userRepository.findAll();
		
		return allUsers;
	}
	
	public User findUser(Long userid) throws UserNotFoundException {
		
		User user = userRepository.findById(userid)
				.orElseThrow(()-> new UserNotFoundException("User with id: " + userid + " not found"));
		
		return user;
	}
	
	// TODO public User saveUser(User user)
	public User saveUser(User user) {
		
		return userRepository.save(user);
	}
	
	// TODO public void deleteUser(Long id) throws UserNotFoundException 
	public void deleteUser(Long id) throws UserNotFoundException{
		
		userRepository.deleteById(id);
		
	}
	
	// TODO public User updateUser(User user, Long id)
	public User updateUser(User user, Long id) throws BookNotFoundException {
		
		 User nUser = userRepository.findById(id)
				.orElseThrow(() -> new BookNotFoundException("Book with id: " + id + " not found!"));

		if (nUser == null)
			return null;

		if (user == nUser) {
			return null; // If the user are already the same, no changes
		}
		
		nUser.setFirstname(user.getFirstname());
		nUser.setLastname(user.getLastname());
		nUser.setOrders(user.getOrders());

		saveUser(nUser);
		
		return nUser;
		
	}
	
	// TODO public Set<Order> getUserOrders(Long userid) 
	public Set<Order> getUserOrders(Long userid) throws UserNotFoundException{
		
		User oUser = findUser(userid);
		
		return oUser.getOrders();
		
	}
	
	// TODO public Order getUserOrder(Long userid, Long oid)
	public Order getUserOrder(Long userid, Long oid) throws UserNotFoundException {
		
		//List<Order> orders = orderRepository.findByUserId(userid);
		Set<Order> orders = getUserOrders(userid);
		 for (Order o : orders) {
		        if (o.getId() == oid) {
		            return o;
		        }
		    }
		
		return null;
	}
	
	// TODO public void deleteOrderForUser(Long userid, Long oid)
	public void deleteOrderForUser(Long userid, Long oid) throws UserNotFoundException {
		
		Order order = getUserOrder(userid, oid);
		
		if (order != null) {
			userRepository.deleteById(order.getId());
		}
	}
	
	// TODO public User createOrdersForUser(Long userid, Order order)
	public User createOrdersForUsers(Long userid, Order order) throws UserNotFoundException {
		
		User user = findUser(userid);
		
		if(user == null)
			throw new UserNotFoundException("User with the id: " + userid + " not found!");
		
		
		Set<Order> orders = user.getOrders();
		if(orders == null) {
			orders = new HashSet<>();
			user.setOrders(orders);
		}
		
		
		user.addOrder(order);
		
		user = saveUser(user);
		
		return user;
		
	}
}