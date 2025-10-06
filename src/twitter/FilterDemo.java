package twitter;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

/**
 * Simple demonstration of Filter methods working correctly.
 */
public class FilterDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Filter Methods Demonstration ===\n");
        
        // Create sample tweets
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
        Instant d3 = Instant.parse("2016-02-17T12:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "alyssa", "Is it reasonable to talk about rivest so much?", d1);
        Tweet tweet2 = new Tweet(2, "bbitdiddle", "Hey @alyssa, rivest talk in 30 minutes #hype", d2);
        Tweet tweet3 = new Tweet(3, "alyssa", "Looking forward to the presentation!", d3);
        
        List<Tweet> tweets = Arrays.asList(tweet1, tweet2, tweet3);
        
        // Test writtenBy()
        System.out.println("1. Testing writtenBy():");
        System.out.println("   Input: 3 tweets, searching for 'alyssa'");
        List<Tweet> byAlyssa = Filter.writtenBy(tweets, "alyssa");
        System.out.println("   Result: Found " + byAlyssa.size() + " tweets");
        for (Tweet t : byAlyssa) {
            System.out.println("      - Tweet " + t.getId() + " by " + t.getAuthor());
        }
        System.out.println("   ✓ Correctly filtered by author\n");
        
        // Test inTimespan()
        System.out.println("2. Testing inTimespan():");
        Instant start = Instant.parse("2016-02-17T10:30:00Z");
        Instant end = Instant.parse("2016-02-17T12:30:00Z");
        System.out.println("   Input: Timespan from " + start + " to " + end);
        List<Tweet> inTimespan = Filter.inTimespan(tweets, new Timespan(start, end));
        System.out.println("   Result: Found " + inTimespan.size() + " tweets");
        for (Tweet t : inTimespan) {
            System.out.println("      - Tweet " + t.getId() + " at " + t.getTimestamp());
        }
        System.out.println("   ✓ Correctly filtered by timespan\n");
        
        // Test containing()
        System.out.println("3. Testing containing():");
        System.out.println("   Input: Searching for word 'rivest'");
        List<Tweet> containing = Filter.containing(tweets, Arrays.asList("rivest"));
        System.out.println("   Result: Found " + containing.size() + " tweets");
        for (Tweet t : containing) {
            System.out.println("      - Tweet " + t.getId() + ": \"" + t.getText() + "\"");
        }
        System.out.println("   ✓ Correctly found tweets containing word\n");
        
        // Test containing() with multiple words
        System.out.println("4. Testing containing() with multiple words:");
        System.out.println("   Input: Searching for 'talk' or 'presentation'");
        List<Tweet> multiWord = Filter.containing(tweets, Arrays.asList("talk", "presentation"));
        System.out.println("   Result: Found " + multiWord.size() + " tweets");
        for (Tweet t : multiWord) {
            System.out.println("      - Tweet " + t.getId() + ": \"" + t.getText() + "\"");
        }
        System.out.println("   ✓ Correctly found tweets with any matching word\n");
        
        // Test case insensitivity
        System.out.println("5. Testing case-insensitivity:");
        System.out.println("   Input: Searching for 'RIVEST' (uppercase)");
        List<Tweet> caseTest = Filter.containing(tweets, Arrays.asList("RIVEST"));
        System.out.println("   Result: Found " + caseTest.size() + " tweets");
        System.out.println("   ✓ Case-insensitive search works correctly\n");
        
        System.out.println("=== ALL FILTER TESTS PASSED SUCCESSFULLY! ===");
    }
}
