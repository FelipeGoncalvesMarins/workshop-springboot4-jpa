package App;

import java.time.LocalDateTime;

import entities.Comment;
import entities.Post;

public class Program {

	public static void main(String[] args) {

		LocalDateTime d01 = LocalDateTime.parse("2018-06-21T13:05:44");
		LocalDateTime d02 = LocalDateTime.parse("2018-07-28T23:14:19");

		Post post1 = new Post(d01, "Traveling to New Zealand", "I'm going to visit this wonderful country!", 12);
		Post post2 = new Post(d02, "Good night guys", "See you tomorrow", 5);
		
		post1.addComment(new Comment("Have a nice trip"));
		post1.addComment(new Comment("Wow that's awesome!"));
		
		post2.addComment(new Comment("Good night"));
		post2.addComment(new Comment("May the Force be with you"));
		
		System.out.println(post1);
		System.out.println(post2);
		

	}

}
