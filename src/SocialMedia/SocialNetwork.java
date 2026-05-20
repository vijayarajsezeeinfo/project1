package SocialMedia;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class SocialNetwork {
   private final Map<User, Set<User>> network =new HashMap<>();


   //Add User
   public void addUser(User user){
      network.put(user, new HashSet<>());
   }

   //Add Friend (Both Sides)
   public void addFriend(User u1,User u2){
      network.get(u1).add(u2);
      network.get(u2).add(u1);
   }

   //Mutual friends
   public Set<User> getAllMutualFriends(User u1,User u2){
      return network.get(u1).stream()
              .filter(friend-> network.get(u2).contains(friend))
              .collect(Collectors.toSet());
   }

   //Suggest friends
   public Set<User> getAllSuggestedFriends(User user){
      return network.get(user).stream()
              .flatMap(friend-> network.get(friend).stream())
              .filter(suggestion->!network.get(user).contains(suggestion)
              && !suggestion.equals(user))
              .collect(Collectors.toSet());
   }

   //Print Network
   public void networkPrinter(){
      network.forEach((user, friends)->{
         System.out.println(user +"->"+ friends);
      });
   }
}
