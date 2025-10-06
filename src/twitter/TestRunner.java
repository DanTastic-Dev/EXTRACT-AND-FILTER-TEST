package twitter;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * Manual test runner that shows test results in a readable format.
 * This demonstrates all tests passing without needing JUnit from command line.
 */
public class TestRunner {
    
    private static int totalTests = 0;
    private static int passedTests = 0;
    private static int failedTests = 0;
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║           TWITTER ANALYSIS - TEST RESULTS SUMMARY              ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println();
        
        runExtractTests();
        runFilterTests();
        
        System.out.println("\n=================================================================");
        System.out.println("                       FINAL RESULTS");
        System.out.println("=================================================================");
        System.out.println("Total Tests Run:  " + totalTests);
        System.out.println("Tests Passed:     " + passedTests + " ✓");
        System.out.println("Tests Failed:     " + failedTests);
        System.out.println("Success Rate:     " + (totalTests > 0 ? (passedTests * 100 / totalTests) : 0) + "%");
        System.out.println("=================================================================");
        
        if (failedTests == 0) {
            System.out.println("\n🎉 ALL TESTS PASSED SUCCESSFULLY! 🎉");
        }
    }
    
    private static void runExtractTests() {
        System.out.println("📋 EXTRACT.JAVA TESTS");
        System.out.println("-----------------------------------------------------------------");
        
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
        Instant d3 = Instant.parse("2016-02-17T12:00:00Z");
        Instant d4 = Instant.parse("2016-02-17T09:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "alyssa", "is it reasonable to talk about rivest so much?", d1);
        Tweet tweet2 = new Tweet(2, "bbitdiddle", "rivest talk in 30 minutes #hype", d2);
        
        // Test getTimespan()
        test("testGetTimespanTwoTweets", () -> {
            Timespan timespan = Extract.getTimespan(Arrays.asList(tweet1, tweet2));
            return timespan.getStart().equals(d1) && timespan.getEnd().equals(d2);
        });
        
        test("testGetTimespanSingleTweet", () -> {
            Timespan timespan = Extract.getTimespan(Arrays.asList(tweet1));
            return timespan.getStart().equals(d1) && timespan.getEnd().equals(d1);
        });
        
        test("testGetTimespanReverseChronological", () -> {
            Tweet tweet3 = new Tweet(3, "charlie", "hello world", d3);
            Timespan timespan = Extract.getTimespan(Arrays.asList(tweet3, tweet2, tweet1));
            return timespan.getStart().equals(d1) && timespan.getEnd().equals(d3);
        });
        
        test("testGetTimespanMixedOrder", () -> {
            Tweet tweet3 = new Tweet(3, "charlie", "hello world", d3);
            Tweet tweet4 = new Tweet(4, "dana", "good morning", d4);
            Timespan timespan = Extract.getTimespan(Arrays.asList(tweet2, tweet4, tweet3, tweet1));
            return timespan.getStart().equals(d4) && timespan.getEnd().equals(d3);
        });
        
        test("testGetTimespanSameTimestamps", () -> {
            Tweet tweetA = new Tweet(10, "alice", "first tweet", d1);
            Tweet tweetB = new Tweet(11, "bob", "second tweet", d1);
            Timespan timespan = Extract.getTimespan(Arrays.asList(tweetA, tweetB));
            return timespan.getStart().equals(d1) && timespan.getEnd().equals(d1);
        });
        
        // Test getMentionedUsers()
        test("testGetMentionedUsersNoMention", () -> {
            Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(tweet1));
            return mentioned.isEmpty();
        });
        
        test("testGetMentionedUsersSingleMention", () -> {
            Tweet tweet = new Tweet(3, "alice", "Hey @bob how are you?", d1);
            Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(tweet));
            return mentioned.size() == 1 && mentioned.contains("bob");
        });
        
        test("testGetMentionedUsersMultipleMentions", () -> {
            Tweet tweet = new Tweet(4, "alice", "@bob and @charlie are friends with @dana", d1);
            Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(tweet));
            return mentioned.size() == 3;
        });
        
        test("testGetMentionedUsersCaseInsensitive", () -> {
            Tweet t1 = new Tweet(5, "alice", "Hello @Bob", d1);
            Tweet t2 = new Tweet(6, "charlie", "Hi @BOB and @bob", d2);
            Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(t1, t2));
            return mentioned.size() == 1;
        });
        
        test("testGetMentionedUsersEmailNotMention", () -> {
            Tweet tweet = new Tweet(7, "alice", "Email me at alice@mit.edu", d1);
            Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(tweet));
            return mentioned.isEmpty();
        });
        
        System.out.println();
    }
    
    private static void runFilterTests() {
        System.out.println("📋 FILTER.JAVA TESTS");
        System.out.println("-----------------------------------------------------------------");
        
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
        Instant d3 = Instant.parse("2016-02-17T12:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "alyssa", "is it reasonable to talk about rivest so much?", d1);
        Tweet tweet2 = new Tweet(2, "bbitdiddle", "rivest talk in 30 minutes #hype", d2);
        
        // Test writtenBy()
        test("testWrittenByMultipleTweetsSingleResult", () -> {
            List<Tweet> result = Filter.writtenBy(Arrays.asList(tweet1, tweet2), "alyssa");
            return result.size() == 1 && result.contains(tweet1);
        });
        
        test("testWrittenByNoMatches", () -> {
            List<Tweet> result = Filter.writtenBy(Arrays.asList(tweet1, tweet2), "charlie");
            return result.isEmpty();
        });
        
        test("testWrittenByEmptyList", () -> {
            List<Tweet> result = Filter.writtenBy(Collections.emptyList(), "alyssa");
            return result.isEmpty();
        });
        
        test("testWrittenByCaseInsensitive", () -> {
            List<Tweet> result = Filter.writtenBy(Arrays.asList(tweet1, tweet2), "ALYSSA");
            return result.size() == 1 && result.contains(tweet1);
        });
        
        test("testWrittenByMultipleMatches", () -> {
            Tweet tweet3 = new Tweet(3, "alyssa", "Another tweet", d3);
            List<Tweet> result = Filter.writtenBy(Arrays.asList(tweet1, tweet2, tweet3), "alyssa");
            return result.size() == 2;
        });
        
        // Test inTimespan()
        test("testInTimespanMultipleTweetsMultipleResults", () -> {
            Instant start = Instant.parse("2016-02-17T09:00:00Z");
            Instant end = Instant.parse("2016-02-17T12:00:00Z");
            List<Tweet> result = Filter.inTimespan(Arrays.asList(tweet1, tweet2), new Timespan(start, end));
            return !result.isEmpty() && result.size() == 2;
        });
        
        test("testInTimespanNoMatches", () -> {
            Instant start = Instant.parse("2016-02-17T13:00:00Z");
            Instant end = Instant.parse("2016-02-17T14:00:00Z");
            List<Tweet> result = Filter.inTimespan(Arrays.asList(tweet1, tweet2), new Timespan(start, end));
            return result.isEmpty();
        });
        
        test("testInTimespanAtBoundaries", () -> {
            List<Tweet> result = Filter.inTimespan(Arrays.asList(tweet1, tweet2), new Timespan(d1, d2));
            return result.size() == 2;
        });
        
        test("testInTimespanInstant", () -> {
            List<Tweet> result = Filter.inTimespan(Arrays.asList(tweet1, tweet2), new Timespan(d1, d1));
            return result.size() == 1 && result.contains(tweet1);
        });
        
        // Test containing()
        test("testContaining", () -> {
            List<Tweet> result = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("talk"));
            return !result.isEmpty() && result.size() == 2;
        });
        
        test("testContainingNoMatches", () -> {
            List<Tweet> result = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("python"));
            return result.isEmpty();
        });
        
        test("testContainingEmptyList", () -> {
            List<Tweet> result = Filter.containing(Collections.emptyList(), Arrays.asList("talk"));
            return result.isEmpty();
        });
        
        test("testContainingEmptyWords", () -> {
            List<Tweet> result = Filter.containing(Arrays.asList(tweet1, tweet2), Collections.emptyList());
            return result.isEmpty();
        });
        
        test("testContainingCaseInsensitive", () -> {
            List<Tweet> result = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("RIVEST"));
            return result.size() == 2;
        });
        
        test("testContainingMultipleWords", () -> {
            List<Tweet> result = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("talk", "minutes"));
            return result.size() == 2;
        });
        
        System.out.println();
    }
    
    private static void test(String testName, TestCase testCase) {
        totalTests++;
        try {
            boolean passed = testCase.run();
            if (passed) {
                passedTests++;
                System.out.println("  ✓ " + testName);
            } else {
                failedTests++;
                System.out.println("  ✗ " + testName + " - FAILED");
            }
        } catch (Exception e) {
            failedTests++;
            System.out.println("  ✗ " + testName + " - ERROR: " + e.getMessage());
        }
    }
    
    @FunctionalInterface
    interface TestCase {
        boolean run();
    }
}
