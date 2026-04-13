/**
 * 
 */
package no.hvl.dat152.rest.ws.service;

import javax.management.relation.RoleNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import no.hvl.dat152.rest.ws.exceptions.UserNotFoundException;
import no.hvl.dat152.rest.ws.model.Role;
import no.hvl.dat152.rest.ws.model.User;
import no.hvl.dat152.rest.ws.repository.RoleRepository;
import no.hvl.dat152.rest.ws.repository.UserRepository;

/**
 * @author tdoy
 */
@Service
public class AdminUserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RoleRepository roleRepository;

	public User saveUser(User user) {

		user = userRepository.save(user);

		return user;
	}

	// TODO public User deleteUserRole(Long id, String role)
	public User deleteUserRole(Long userid, String role) throws UserNotFoundException, RoleNotFoundException {
		
		role = role.toUpperCase();
		User user = userRepository.findById(userid).orElseThrow(() -> new UserNotFoundException("User was not found"));
		Role roleRemove = roleRepository.findByName(role);

		if (roleRemove == null)
			throw new RoleNotFoundException("Role not found");

		if (!user.getRoles().contains(roleRemove)) {
			throw new RoleNotFoundException("Role was not found");
		}

		user.getRoles().remove(roleRemove);
		userRepository.save(user);
		return user;
	}

	// TODO public User updateUserRole(Long id, String role)
	public User updateUserRole(Long userid, String role) throws UserNotFoundException, RoleNotFoundException {

		role = role.toUpperCase();
		User user = userRepository.findById(userid).orElseThrow(() -> new UserNotFoundException("User not found"));
		Role uRole = roleRepository.findByName(role);

		if (uRole == null)
			throw new RoleNotFoundException("Role not found");

		user.getRoles().add(uRole);
		userRepository.save(user);

		return user;
	}

	public User findUser(Long userid) throws UserNotFoundException {

		User user = userRepository.findById(userid)
				.orElseThrow(() -> new UserNotFoundException("User with id: " + userid + " not found"));

		return user;
	}
}
