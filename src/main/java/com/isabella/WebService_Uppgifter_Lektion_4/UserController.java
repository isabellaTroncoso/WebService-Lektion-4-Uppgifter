package com.isabella.WebService_Uppgifter_Lektion_4;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/*@RestController
@RequestMapping("/users")
public class UserController {

    private List<CustomUser> userList;

   /* List<CustomUser> userList = new ArrayList<>(
            List.of(
                    new CustomUser(0,"Benny","123",true),
                    new CustomUser(1,"Jonna","456",true),
                    new CustomUser(2,"Lucas","789",true),
                    new CustomUser(3,"Hanna","321",true)

            )
    );*/

   /* @GetMapping()
    public List<CustomUser> getAllUsers() {

        return userList;
    }

    // Will this run: Why / Why not?
    // Answer: It will run, but with no users or endpoint. We have to create users first
// with arraylist or list.

    */

    /*@GetMapping()
    public List<User> getAllUsers() {
        return userList;
    }

    @PostMapping("/{username}")
    public boolean postUser(@PathVariable
                            String username) {
        return userList.add(
                new User(userList.size(),
                        username)
        );
    } // Why / Why not?
    /* Det blev rött på min return, det är fel syntax för min customUser,
    * men det verkar som att det är nåt som inte initieras*/

  /*  @PostMapping("/add")
    public void addUser(@RequestParam String
                                username) {
        User user = new User(userList.size(),
                username);
        userList.add(user);
        return user;
    }

}*/

