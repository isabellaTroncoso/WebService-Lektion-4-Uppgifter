package com.isabella.WebService_Uppgifter_Lektion_4;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
public class Controller {

    List<CustomUser> userList = new ArrayList<>(
            List.of(
                    new CustomUser(0,"Benny","123",true),
                    new CustomUser(1,"Jonna","456",true),
                    new CustomUser(2,"Lucas","789",true),
                    new CustomUser(3,"Hanna","321",true)

            )
    );

    @GetMapping("/users")
    public List<CustomUser> test() {

        return userList;
    }

    @GetMapping("/user/byName/{username}")
    public CustomUser getUser(@PathVariable("username")String username) {
        return new CustomUser(0,username,"123",true);
    }

    @GetMapping("/user/byId/{id}")
    public CustomUser getUserById(@PathVariable("id") long id) {
        for (CustomUser user : userList) {
            if (user.id() == id) {
                return user;
            }
        }
     return null;
    }

    @DeleteMapping("/user/{username}")
    public CustomUser deleteUser(@PathVariable("username") String username) {

        for (int i = 0; i < userList.size(); i++) {
            if(userList.get(i).username().equals(username)) {
                return userList.remove(i);
            }
            }
        return null;
    }

}


