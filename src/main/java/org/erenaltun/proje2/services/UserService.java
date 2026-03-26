package org.erenaltun.proje2.services;


import org.erenaltun.proje2.entities.User;
import org.erenaltun.proje2.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    //değiştirilmemesi için final olarak tanımlıyoruz

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //constructor injectıon ile user reposıtory yı servıce e eklıyoruz


    //bana butun kullanıcıları donecek
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User saveUser(User newUser){
        //baska bır yontem
        //ıd otomatık atandıgı ıcın kısıden name ve password degerlerını alıp nesneye atacagım onu kaydedecedım
//        User user = new User();
//        user.setUserName(userName);
//        user.setUserName(password);
//        return userRepository.save(user);
        //entıty frame workden farkı burada context.SaveChanges() dememıze gerek yok save dedıgımız anda dırekt verı tabanına kaydolur.

        return userRepository.save(newUser);

    }

    public void deleteUser(Long Userid){
        userRepository.deleteById(Userid);
        //deletebyıd gerı bırsey dondurmez o yuzden method voıd olmalıdır.
    }

    public User updateUser(String newName,Long Userid){
        User user= userRepository.findById(Userid).get();
        user.setUserName(newName);
        return userRepository.save(user);
    }

    /*Setter (set...): Bir kutunun içine bir eşya koymak gibidir. Dışarıdan bir veri alırsın ve sınıfa (nesneye) ait olan o özel alana (field) yerleştirirsin.
      Getter (get...): Kutunun içindeki eşyayı çıkartıp bakmak gibidir. Mevcut değeri dışarıya fırlatır. */

}
