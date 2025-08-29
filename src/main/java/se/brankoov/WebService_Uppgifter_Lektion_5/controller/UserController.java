package se.brankoov.WebService_Uppgifter_Lektion_5.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.brankoov.WebService_Uppgifter_Lektion_5.model.CustomUser;


import java.util.*;


@RestController
@RequestMapping("/v2/user")
public class UserController {

    private final List<CustomUser> userList = new ArrayList<>(

            List.of(
                    new CustomUser("1","BrankShitnado","123", true),
                    new CustomUser("2","Aardvark","456", true),
                    new CustomUser("3","Brankster","678", true),
                    new CustomUser("4","BrankFaceNado","899", true)
            )
    );
    @GetMapping("/list")
    public List<CustomUser> getUserList() {
        return userList;
    }

    // DELETE via ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable String id) {
        // hitta första matchen
        Optional<CustomUser> match = userList.stream()
                .filter(u -> Objects.equals(u.id(), id))
                .findFirst();

        if (match.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("message", "user not found"));
        }

        userList.remove(match.get());
        return ResponseEntity.ok(Map.of("message", "deleted", "id", id));
    }

    //DELETE via username.. Jag ville hellre ha denna.
    @DeleteMapping("/deleteby-username/{username}")
    public ResponseEntity<?> deleteByUsername(@PathVariable String username) {
        Optional<CustomUser> match = userList.stream()
                .filter(u -> Objects.equals(u.username(), username))
                .findFirst();

        if (match.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("message", "user not found"));
        }

        userList.remove(match.get());
        return ResponseEntity.ok(match.get()); // eller samma Map som ovan
    }
}

