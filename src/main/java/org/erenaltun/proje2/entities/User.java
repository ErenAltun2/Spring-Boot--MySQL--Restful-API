package org.erenaltun.proje2.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;

@Entity
@Table(name="users")
@Data
//get set ı otomatık yapıyor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //otomatık olarak artan ıd ıcın ekledim
    Long id;

    String userName;
    String password;
}
