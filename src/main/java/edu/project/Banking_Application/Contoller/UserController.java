package edu.project.Banking_Application.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import edu.project.Banking_Application.Entity.User;
import edu.project.Banking_Application.Service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;


@RestController
@AllArgsConstructor
@RequestMapping("users")
public class UserController {
	
	@Autowired
	private UserService userserv;
	
	@PostMapping
	public User createUser( @Valid @RequestBody User user) {
		return userserv.createUser(user);
	}
	
	//http://localhost:8080/users/1
	@GetMapping("/{id}")
	@Operation(summary = "Fetch user by ID", description = "Used to fetch user details based on id")
	public User fetchUserById(@PathVariable long id) {
		return userserv.fetchUserById(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteUserById(@PathVariable long id) {
		return userserv.deleteUserById(id);
	}
	
	
	@GetMapping("/search")
	public List<User>  searchByUserName(@RequestParam String name){
		return userserv.searchByUserName(name);
	}
	
	
	
	
	
	
	
	
	
	
	
}
