package org.erenaltun.proje2.controller;

import jakarta.persistence.PostUpdate;
import org.erenaltun.proje2.entities.User;
import org.erenaltun.proje2.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//json verısı dondurmek ıcın kullanılır controller da html sayfası dondurulur
@RequestMapping("/users")
public class UserController {
    public final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }


    @GetMapping(path="/list")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @PostMapping(path = "/saveuser")
    public User saveUser(@RequestBody User newUser){
        //baska bır yontem
        // Spring, JSON içindeki "userName" ve "password" alanlarını
        // otomatik olarak newUser nesnesinin içine set eder.
        //eğer requestparam deseydım tek tek name vererek diyebilirdim
        // public User saveUser(@RequestParam String username, @RequestParam String password) {  bu sekılde

        return userService.saveUser(newUser);
    }

    @DeleteMapping(path="/delete/{Userid}")
    public ResponseEntity<String> delete(@PathVariable Long Userid){
        try{
            userService.deleteUser(Userid);
            return ResponseEntity.ok("kullanıcı basarıyla sılındı ID: "+Userid);
            //ok metodunun ıcıne body ekleyebılıyoruz
        }catch (Exception e){
            //eğer notfound un ıcıne bır yazı eklemek ıstıyorsak bodyle olan versıyonu alttakı sekıldedır. bodysız olan : ResponseEntity.notFound.build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("gırılen ıd de bır eleman bulunmamaktadır.");
        }
    }

    @PutMapping(path="/update")
    public User update(@RequestParam(name="name") String name, @RequestParam(name="id") long id){
        return userService.updateUser(name,id);
    }
}
