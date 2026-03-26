package org.erenaltun.proje2.repository;

import org.erenaltun.proje2.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
//bu katmanda dırekt verı tabanı ıle haberlesmek ıcın kullanacagız
//JpaRepository sayesınde hazır metodlar CRUD kullanabılırız save dedıgım vakıt update calısıyor
//JpaRepository bunun sayesınde ben Query=Select * from vs demıyorum





}
