package com.MyFirstProjectDB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.MyFirstProjectDB.dao.UserRepository;

@SpringBootApplication
public class MyFirstProjectDbApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(MyFirstProjectDbApplication.class, args);
		
		UserRepository userRepository = context.getBean(UserRepository.class);

// create a user for demo
		
//		User user = new User();
//		user.setName("Ramesh");
//		user.setCity("Delhi");
//		user.setStatus("Java programmer");
//		
//		User user1 = userRepository.save(user);
//		
//		System.out.println(user1);
		
// create a user for demo end here
		
		
		
//CRUD operation
		
//		NOW for insert we need to create a object of User
		
//		User user1 = new User();
//		user1.setName("Ramesh");
//		user1.setCity("Delhi");
//		user1.setStatus("Java programmer");
//		
//		
//		User user2 = new User();
//		user2.setName("Deepak");
//		user2.setCity("Kolkata");
//		user2.setStatus("Team Lead");
		
		
//		saving single user
//		User Resultuser = userRepository.save(user1);
//		System.out.println(Resultuser); saved in DB mysql
		
		// saving multiple user(objects) we need to make a list(collection Java) 
		
//		List<User> users = List.of(user1,user2);
//		Iterable<User> result = userRepository.saveAll(users); // return the collection list. saveAll user for save multiple objects
//		
//		result.forEach(user->{  	// to check the output in cmd	
//			System.out.println(user);
//		});
				
		
		// UPDATE THE USER:
		
		
	//Optional<User> optional =	userRepository.findById(303);  // find the ID which we need to update  . Optional is a method
	
	//User user = optional.get();
		
		//System.out.println(user); // O/P =  User [id=303, name=Deepak, city=Kolkata, status=Team Lead]
		
//		NOW CHNAGE/Update the data
	
	//user.setName("DMARC");
	//User result_updated =userRepository.save(user);
	//System.out.println(result_updated); // get result the new updated data from db User [id=303, name=DMARC, city=Kolkata, status=Team Lead]
		
	
//  How to get data[findById() from user repo line no 69]
		
		
//		Iterable <User> allUsers = userRepository.findAll();
//		Iterator <User> iterator = allUsers.iterator();
//		allUsers.forEach(user->System.out.println(user));
//		
//		while(iterator.hasNext()) {
//			User user = iterator.next();	
//			System.out.println(user);
//		}
		
		
//		DELETING USER ELEMENT FROM DB
		
		userRepository.deleteById(153);
		System.out.println("deleted");
	}

}
