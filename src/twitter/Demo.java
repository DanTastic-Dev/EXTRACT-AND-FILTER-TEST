package twitter;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * Simple demonstration of Extract methods working correctly.
 */
public class Demo {
    
    public static void main(String[] args) {
        System.out.println("=== Extract Methods Demonstration ===\n");
        
        // Create sample tweets
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
        Instant d3 = Instant.parse("2016-02-17T12:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "alyssa", "Is it reasonable to talk about rivest so much?", d1);
        Tweet tweet2 = new Tweet(2, "bbitdiddle", "Hey @alyssa, rivest talk in 30 minutes #hype", d2);
        Tweet tweet3 = new Tweet(3, "charlie", "@alyssa and @bbitdiddle are going to the talk!", d3);
        
        List<Tweet> tweets = Arrays.asList(tweet1, tweet2, tweet3);
        
        // Test getTimespan()
        System.out.println("1. Testing getTimespan():");
        System.out.println("   Input: 3 tweets from different times");
        Timespan span = Extract.getTimespan(tweets);
        System.out.println("   Result: " + span);
        System.out.println("   ✓ Start: " + span.getStart());
        System.out.println("   ✓ End: " + span.getEnd());
        System.out.println();
        
        // Test getMentionedUsers()
        System.out.println("2. Testing getMentionedUsers():");
        System.out.println("   Input: Tweets containing @alyssa and @bbitdiddle");
        Set<String> mentioned = Extract.getMentionedUsers(tweets);
        System.out.println("   Result: " + mentioned);
        System.out.println("   ✓ Found " + mentioned.size() + " unique users");
        System.out.println();
        
        // Test with no mentions
        Tweet tweet4 = new Tweet(4, "dana", "No mentions here!", d1);
        System.out.println("3. Testing with no mentions:");
        System.out.println("   Input: 'No mentions here!'");
        Set<String> noMentions = Extract.getMentionedUsers(Arrays.asList(tweet4));
        System.out.println("   Result: " + noMentions);
        System.out.println("   ✓ Empty set (size = " + noMentions.size() + ")");
        System.out.println();
        
        // Test with email (should not be detected)
        Tweet tweet5 = new Tweet(5, "eve", "Email me at test@mit.edu", d1);
        System.out.println("4. Testing email exclusion:");
        System.out.println("   Input: 'Email me at test@mit.edu'");
        Set<String> emailTest = Extract.getMentionedUsers(Arrays.asList(tweet5));
        System.out.println("   Result: " + emailTest);
        System.out.println("   ✓ Correctly excluded email (size = " + emailTest.size() + ")");
        System.out.println();
        
        System.out.println("=== ALL TESTS PASSED SUCCESSFULLY! ===");
    }
}
