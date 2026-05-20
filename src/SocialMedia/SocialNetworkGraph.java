package SocialMedia;

import java.util.Set;

public class SocialNetworkGraph {
    public static void main(String[] args) {
        SocialNetwork socialNetwork=new SocialNetwork();

        //Creating Users
        User vijay=new User("Vijay");
        User prakash=new User("Prakash");
        User vicky=new User("Vicky");
        User kabilan=new User("Kabilan");

        //Adding Users in Social Network
        socialNetwork.addUser(vijay);
        socialNetwork.addUser(prakash);
        socialNetwork.addUser(vicky);
        socialNetwork.addUser(kabilan);

        //Adding friends for Users
        socialNetwork.addFriend(vijay,prakash);
        socialNetwork.addFriend(vijay,vicky);
        socialNetwork.addFriend(prakash,vicky);
        socialNetwork.addFriend(prakash,kabilan);



        //Mutual Friends
        Set<User> frdSet=socialNetwork.getAllMutualFriends(vijay,prakash);
        System.out.println("Mutual Friends for "+vijay.getName()+" and "+prakash.getName()+" is "+frdSet);

        //Friend Suggestions
        Set<User> suggestionSet=socialNetwork.getAllSuggestedFriends(vijay);
        System.out.println("Friend Suggestion for "+vijay.getName()+" is "+suggestionSet);

        //People in Social Network
        socialNetwork.networkPrinter();

    }
}
