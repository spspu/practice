package app;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import app.db3.entity.ClothEntity;
import app.db3.repo.ClothRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.db1.entity.UserEntity;
import app.db1.repo.UserRepo;
import app.db2.entity.BookEntity;
import app.db2.repo.BookRepo;

@RestController
@RequestMapping
public class MyController {
    private final UserRepo userRepo;
    private final BookRepo bookRepo;
    private final ClothRepo clothRepo;
    
    public MyController(UserRepo userRepo, BookRepo bookRepo, ClothRepo clothRepo) {
		super();
		this.userRepo = userRepo;
		this.bookRepo = bookRepo;
        this.clothRepo=clothRepo;
	}
    
	@GetMapping("/data")
    public String insertData(){
        userRepo.saveAll(Stream.of(new UserEntity(4,"abc@gmail.com","admin"), new UserEntity(6,"xyz@gmail.com","member"))
        		.collect(Collectors.toList()));
        bookRepo.saveAll(Stream.of(new BookEntity(11, "core java"), new BookEntity(222, "springboot"))
        		.collect(Collectors.toList()));
        clothRepo.saveAll(Stream.of(new ClothEntity(87, "shirt"), new ClothEntity(76, "pant"))
                .collect(Collectors.toList()));
        return "data inserted successfully";
    }
    @GetMapping("/users")
    public List<UserEntity> readData(){
        return userRepo.findAll();
    }
    @GetMapping("/books")
    public List<BookEntity> readData1(){
        return bookRepo.findAll();
    }
    @GetMapping("/cloths")
    public List<ClothEntity> readData2(){
        return clothRepo.findAll();
    }
}
