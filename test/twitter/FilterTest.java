/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package twitter;

import static org.junit.Assert.*;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Test;

public class FilterTest {

    /*
     * Testing strategy for writtenBy():
     * 
     * Partition the inputs as follows:
     * - Number of tweets: 0, 1, many
     * - Matching tweets: none, one, multiple, all
     * - Username case: lowercase, uppercase, mixed case
     * 
     * Cover each part of partition.
     */
    
    /*
     * Testing strategy for inTimespan():
     * 
     * Partition the inputs as follows:
     * - Number of tweets: 0, 1, many
     * - Matching tweets: none, one, multiple, all
     * - Tweet timing: before, during, after, at boundaries
     * - Timespan: instant (start = end), extended period
     * 
     * Cover each part of partition.
     */
    
    /*
     * Testing strategy for containing():
     * 
     * Partition the inputs as follows:
     * - Number of tweets: 0, 1, many
     * - Number of search words: 0, 1, multiple
     * - Matching tweets: none, one, multiple, all
     * - Word case: lowercase, uppercase, mixed case
     * - Word position: beginning, middle, end
     * - Partial matches: substring vs. complete word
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
    
    // Tests for writtenBy()
    
    @Test
    public void testWrittenByMultipleTweetsSingleResult() {
        List<Tweet> writtenBy = Filter.writtenBy(Arrays.asList(tweet1, tweet2), "alyssa");
        
        assertEquals("expected singleton list", 1, writtenBy.size());
        assertTrue("expected list to contain tweet", writtenBy.contains(tweet1));
    }
    
    @Test
    public void testWrittenByNoMatches() {
        List<Tweet> writtenBy = Filter.writtenBy(Arrays.asList(tweet1, tweet2), "charlie");
        
        assertTrue("expected empty list", writtenBy.isEmpty());
    }
    
    @Test
    public void testWrittenByEmptyList() {
        List<Tweet> writtenBy = Filter.writtenBy(Collections.emptyList(), "alyssa");
        
        assertTrue("expected empty list", writtenBy.isEmpty());
    }
    
    @Test
    public void testWrittenByCaseInsensitive() {
        List<Tweet> writtenBy = Filter.writtenBy(Arrays.asList(tweet1, tweet2), "ALYSSA");
        
        assertEquals("expected singleton list", 1, writtenBy.size());
        assertTrue("expected list to contain tweet", writtenBy.contains(tweet1));
    }
    
    @Test
    public void testWrittenByMultipleMatches() {
        Tweet tweet3 = new Tweet(3, "alyssa", "Another tweet by alyssa", d3);
        List<Tweet> writtenBy = Filter.writtenBy(Arrays.asList(tweet1, tweet2, tweet3), "alyssa");
        
        assertEquals("expected two tweets", 2, writtenBy.size());
        assertTrue("expected list to contain both tweets", writtenBy.containsAll(Arrays.asList(tweet1, tweet3)));
        assertEquals("expected original order", 0, writtenBy.indexOf(tweet1));
    }
    
    @Test
    public void testWrittenByAllMatch() {
        Tweet tweet3 = new Tweet(3, "alyssa", "Yet another tweet", d3);
        List<Tweet> writtenBy = Filter.writtenBy(Arrays.asList(tweet1, tweet3), "alyssa");
        
        assertEquals("expected two tweets", 2, writtenBy.size());
    }
    
    // Tests for inTimespan()
    
    @Test
    public void testInTimespanMultipleTweetsMultipleResults() {
        Instant testStart = Instant.parse("2016-02-17T09:00:00Z");
        Instant testEnd = Instant.parse("2016-02-17T12:00:00Z");
        
        List<Tweet> inTimespan = Filter.inTimespan(Arrays.asList(tweet1, tweet2), new Timespan(testStart, testEnd));
        
        assertFalse("expected non-empty list", inTimespan.isEmpty());
        assertTrue("expected list to contain tweets", inTimespan.containsAll(Arrays.asList(tweet1, tweet2)));
        assertEquals("expected same order", 0, inTimespan.indexOf(tweet1));
    }
    
    @Test
    public void testInTimespanNoMatches() {
        Instant testStart = Instant.parse("2016-02-17T13:00:00Z");
        Instant testEnd = Instant.parse("2016-02-17T14:00:00Z");
        
        List<Tweet> inTimespan = Filter.inTimespan(Arrays.asList(tweet1, tweet2), new Timespan(testStart, testEnd));
        
        assertTrue("expected empty list", inTimespan.isEmpty());
    }
    
    @Test
    public void testInTimespanEmptyList() {
        Instant testStart = Instant.parse("2016-02-17T09:00:00Z");
        Instant testEnd = Instant.parse("2016-02-17T12:00:00Z");
        
        List<Tweet> inTimespan = Filter.inTimespan(Collections.emptyList(), new Timespan(testStart, testEnd));
        
        assertTrue("expected empty list", inTimespan.isEmpty());
    }
    
    @Test
    public void testInTimespanAtBoundaries() {
        List<Tweet> inTimespan = Filter.inTimespan(Arrays.asList(tweet1, tweet2), new Timespan(d1, d2));
        
        assertEquals("expected both tweets at boundaries", 2, inTimespan.size());
    }
    
    @Test
    public void testInTimespanInstant() {
        List<Tweet> inTimespan = Filter.inTimespan(Arrays.asList(tweet1, tweet2), new Timespan(d1, d1));
        
        assertEquals("expected one tweet", 1, inTimespan.size());
        assertTrue("expected list to contain tweet1", inTimespan.contains(tweet1));
    }
    
    @Test
    public void testInTimespanPartialOverlap() {
        Instant testStart = Instant.parse("2016-02-17T10:30:00Z");
        Instant testEnd = Instant.parse("2016-02-17T12:00:00Z");
        
        List<Tweet> inTimespan = Filter.inTimespan(Arrays.asList(tweet1, tweet2), new Timespan(testStart, testEnd));
        
        assertEquals("expected one tweet", 1, inTimespan.size());
        assertTrue("expected list to contain tweet2", inTimespan.contains(tweet2));
    }
    
    @Test
    public void testInTimespanBeforeAndAfter() {
        Tweet tweet3 = new Tweet(3, "charlie", "Before timespan", d4);
        Tweet tweet4 = new Tweet(4, "dana", "After timespan", d3);
        Instant testStart = Instant.parse("2016-02-17T10:00:00Z");
        Instant testEnd = Instant.parse("2016-02-17T11:00:00Z");
        
        List<Tweet> inTimespan = Filter.inTimespan(Arrays.asList(tweet3, tweet1, tweet2, tweet4), 
                                                    new Timespan(testStart, testEnd));
        
        assertEquals("expected two tweets", 2, inTimespan.size());
        assertTrue("expected original order preserved", inTimespan.indexOf(tweet1) < inTimespan.indexOf(tweet2));
    }
    
    // Tests for containing()
    
    @Test
    public void testContaining() {
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("talk"));
        
        assertFalse("expected non-empty list", containing.isEmpty());
        assertTrue("expected list to contain tweets", containing.containsAll(Arrays.asList(tweet1, tweet2)));
        assertEquals("expected same order", 0, containing.indexOf(tweet1));
    }
    
    @Test
    public void testContainingNoMatches() {
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("python"));
        
        assertTrue("expected empty list", containing.isEmpty());
    }
    
    @Test
    public void testContainingEmptyList() {
        List<Tweet> containing = Filter.containing(Collections.emptyList(), Arrays.asList("talk"));
        
        assertTrue("expected empty list", containing.isEmpty());
    }
    
    @Test
    public void testContainingEmptyWords() {
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet1, tweet2), Collections.emptyList());
        
        assertTrue("expected empty list", containing.isEmpty());
    }
    
    @Test
    public void testContainingCaseInsensitive() {
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("RIVEST"));
        
        assertEquals("expected two tweets", 2, containing.size());
    }
    
    @Test
    public void testContainingMultipleWords() {
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("talk", "minutes"));
        
        assertEquals("expected two tweets", 2, containing.size());
    }
    
    @Test
    public void testContainingSingleMatch() {
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("reasonable"));
        
        assertEquals("expected one tweet", 1, containing.size());
        assertTrue("expected tweet1", containing.contains(tweet1));
    }
    
    @Test
    public void testContainingWordAtBeginning() {
        Tweet tweet3 = new Tweet(3, "charlie", "hello world", d1);
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet3), Arrays.asList("hello"));
        
        assertEquals("expected one tweet", 1, containing.size());
    }
    
    @Test
    public void testContainingWordAtEnd() {
        Tweet tweet3 = new Tweet(3, "charlie", "hello world", d1);
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet3), Arrays.asList("world"));
        
        assertEquals("expected one tweet", 1, containing.size());
    }
    
    @Test
    public void testContainingPartialWordNoMatch() {
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet1), Arrays.asList("rive"));
        
        assertTrue("expected empty list (partial word should not match)", containing.isEmpty());
    }
    
    @Test
    public void testContainingPreservesOrder() {
        Tweet tweet3 = new Tweet(3, "charlie", "hello world", d3);
        List<Tweet> containing = Filter.containing(Arrays.asList(tweet1, tweet2, tweet3), Arrays.asList("talk", "world"));
        
        assertEquals("expected three tweets", 3, containing.size());
        assertEquals("expected tweet1 first", tweet1, containing.get(0));
        assertEquals("expected tweet2 second", tweet2, containing.get(1));
        assertEquals("expected tweet3 third", tweet3, containing.get(2));
    }

    /*
     * Warning: all the tests you write here must be runnable against any Filter
     * class that follows the spec. It will be run against several staff
     * implementations of Filter, which will be done by overwriting
     * (temporarily) your version of Filter with the staff's version.
     * DO NOT strengthen the spec of Filter or its methods.
     * 
     * In particular, your test cases must not call helper methods of your own
     * that you have put in Filter, because that means you're testing a stronger
     * spec than Filter says. If you need such helper methods, define them in a
     * different class. If you only need them in this test class, then keep them
     * in this test class.
     */

}
