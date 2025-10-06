/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package twitter;

import static org.junit.Assert.*;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

import org.junit.Test;

public class ExtractTest {

    /*
     * Testing strategy for getTimespan():
     * 
     * Partition the inputs as follows:
     * - Number of tweets: 0, 1, 2, many
     * - Time ordering: chronological, reverse chronological, mixed order
     * - Timestamps: all same, all different
     * 
     * Cover each part of partition.
     */
    
    /*
     * Testing strategy for getMentionedUsers():
     * 
     * Partition the inputs as follows:
     * - Number of tweets: 0, 1, many
     * - Mentions per tweet: 0, 1, many
     * - Username case: lowercase, uppercase, mixed case
     * - Duplicate mentions: same case, different case, across tweets
     * - Invalid mentions: email addresses, preceded/followed by valid username characters
     * - Position: beginning, middle, end of tweet text
     * 
     * Cover each part of partition.
     */
    
    private static final Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
    private static final Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
    private static final Instant d3 = Instant.parse("2016-02-17T12:00:00Z");
    private static final Instant d4 = Instant.parse("2016-02-17T09:00:00Z");
    
    private static final Tweet tweet1 = new Tweet(1, "alyssa", "is it reasonable to talk about rivest so much?", d1);
    private static final Tweet tweet2 = new Tweet(2, "bbitdiddle", "rivest talk in 30 minutes #hype", d2);
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    // Tests for getTimespan()
    
    @Test
    public void testGetTimespanTwoTweets() {
        Timespan timespan = Extract.getTimespan(Arrays.asList(tweet1, tweet2));
        
        assertEquals("expected start", d1, timespan.getStart());
        assertEquals("expected end", d2, timespan.getEnd());
    }
    
    @Test
    public void testGetTimespanSingleTweet() {
        Timespan timespan = Extract.getTimespan(Arrays.asList(tweet1));
        
        assertEquals("expected start", d1, timespan.getStart());
        assertEquals("expected end", d1, timespan.getEnd());
    }
    
    @Test
    public void testGetTimespanReverseChronological() {
        Tweet tweet3 = new Tweet(3, "charlie", "hello world", d3);
        Timespan timespan = Extract.getTimespan(Arrays.asList(tweet3, tweet2, tweet1));
        
        assertEquals("expected start", d1, timespan.getStart());
        assertEquals("expected end", d3, timespan.getEnd());
    }
    
    @Test
    public void testGetTimespanMixedOrder() {
        Tweet tweet3 = new Tweet(3, "charlie", "hello world", d3);
        Tweet tweet4 = new Tweet(4, "dana", "good morning", d4);
        Timespan timespan = Extract.getTimespan(Arrays.asList(tweet2, tweet4, tweet3, tweet1));
        
        assertEquals("expected start", d4, timespan.getStart());
        assertEquals("expected end", d3, timespan.getEnd());
    }
    
    @Test
    public void testGetTimespanSameTimestamps() {
        Tweet tweetA = new Tweet(10, "alice", "first tweet", d1);
        Tweet tweetB = new Tweet(11, "bob", "second tweet", d1);
        Timespan timespan = Extract.getTimespan(Arrays.asList(tweetA, tweetB));
        
        assertEquals("expected start", d1, timespan.getStart());
        assertEquals("expected end", d1, timespan.getEnd());
    }
    
    // Tests for getMentionedUsers()
    
    @Test
    public void testGetMentionedUsersNoMention() {
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet1));
        
        assertTrue("expected empty set", mentionedUsers.isEmpty());
    }
    
    @Test
    public void testGetMentionedUsersSingleMention() {
        Tweet tweet = new Tweet(3, "alice", "Hey @bob how are you?", d1);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet));
        
        assertEquals("expected one user", 1, mentionedUsers.size());
        assertTrue("expected set to contain bob", 
                mentionedUsers.contains("bob") || mentionedUsers.contains("BOB"));
    }
    
    @Test
    public void testGetMentionedUsersMultipleMentions() {
        Tweet tweet = new Tweet(4, "alice", "@bob and @charlie are friends with @dana", d1);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet));
        
        assertEquals("expected three users", 3, mentionedUsers.size());
    }
    
    @Test
    public void testGetMentionedUsersCaseInsensitive() {
        Tweet tweet1 = new Tweet(5, "alice", "Hello @Bob", d1);
        Tweet tweet2 = new Tweet(6, "charlie", "Hi @BOB and @bob", d2);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet1, tweet2));
        
        assertEquals("expected one unique user (case-insensitive)", 1, mentionedUsers.size());
    }
    
    @Test
    public void testGetMentionedUsersEmailNotMention() {
        Tweet tweet = new Tweet(7, "alice", "Email me at alice@mit.edu", d1);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet));
        
        assertTrue("expected empty set (email not a mention)", mentionedUsers.isEmpty());
    }
    
    @Test
    public void testGetMentionedUsersValidUsernameCharacters() {
        Tweet tweet = new Tweet(8, "alice", "@user_name and @user-name are valid", d1);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet));
        
        assertEquals("expected two users", 2, mentionedUsers.size());
    }
    
    @Test
    public void testGetMentionedUsersAtBeginning() {
        Tweet tweet = new Tweet(9, "alice", "@bob this is for you", d1);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet));
        
        assertEquals("expected one user", 1, mentionedUsers.size());
    }
    
    @Test
    public void testGetMentionedUsersAtEnd() {
        Tweet tweet = new Tweet(10, "alice", "Thanks @bob", d1);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet));
        
        assertEquals("expected one user", 1, mentionedUsers.size());
    }
    
    @Test
    public void testGetMentionedUsersMultipleTweetsNoDuplicates() {
        Tweet tweet1 = new Tweet(11, "alice", "Hello @bob", d1);
        Tweet tweet2 = new Tweet(12, "charlie", "Hi @bob and @dana", d2);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet1, tweet2));
        
        assertEquals("expected two unique users", 2, mentionedUsers.size());
    }
    
    @Test
    public void testGetMentionedUsersEmptyList() {
        Set<String> mentionedUsers = Extract.getMentionedUsers(Collections.emptyList());
        
        assertTrue("expected empty set for empty tweet list", mentionedUsers.isEmpty());
    }
    
    @Test
    public void testGetMentionedUsersWithPunctuation() {
        Tweet tweet = new Tweet(13, "alice", "Hey @bob! What's up @charlie?", d1);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet));
        
        assertEquals("expected two users", 2, mentionedUsers.size());
    }
    
    @Test
    public void testGetMentionedUsersInvalidPrecedingCharacter() {
        Tweet tweet = new Tweet(14, "alice", "email:test@user does not mention user", d1);
        Set<String> mentionedUsers = Extract.getMentionedUsers(Arrays.asList(tweet));
        
        assertTrue("expected empty set (preceded by valid char)", mentionedUsers.isEmpty());
    }

    /*
     * Warning: all the tests you write here must be runnable against any
     * Extract class that follows the spec. It will be run against several staff
     * implementations of Extract, which will be done by overwriting
     * (temporarily) your version of Extract with the staff's version.
     * DO NOT strengthen the spec of Extract or its methods.
     * 
     * In particular, your test cases must not call helper methods of your own
     * that you have put in Extract, because that means you're testing a
     * stronger spec than Extract says. If you need such helper methods, define
     * them in a different class. If you only need them in this test class, then
     * keep them in this test class.
     */

}
