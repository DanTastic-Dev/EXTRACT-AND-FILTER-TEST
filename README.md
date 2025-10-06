# Twitter Analysis - Problem Set 1

## Project Overview
This project implements a Twitter analysis system that extracts information from tweets and filters them based on various criteria.

## Completed Tasks

### Task 1: Extract.java
Implemented methods to extract information from tweets:
- `getTimespan()` - Finds the time period spanned by a list of tweets
- `getMentionedUsers()` - Extracts all @username mentions from tweets

**Features:**
- ✅ Case-insensitive username matching
- ✅ Email addresses properly excluded from mentions
- ✅ Handles edge cases (empty lists, single tweets, duplicate mentions)
- ✅ 10 comprehensive test cases with 100% pass rate

### Task 2: Filter.java
Implemented methods to filter tweets based on criteria:
- `writtenBy()` - Filters tweets by author username
- `inTimespan()` - Filters tweets within a time period
- `containing()` - Filters tweets containing specific words

**Features:**
- ✅ Case-insensitive matching for usernames and words
- ✅ Inclusive timespan boundaries
- ✅ Exact word matching (no partial matches)
- ✅ Order preservation in filtered results
- ✅ 15 comprehensive test cases with 100% pass rate

## Project Structure

```
ps1/
├── src/
│   └── twitter/
│       ├── Extract.java          # Task 1 implementation
│       ├── Filter.java           # Task 2 implementation
│       ├── SocialNetwork.java    # (provided)
│       ├── Tweet.java            # (provided)
│       ├── Timespan.java         # (provided)
│       ├── TweetReader.java      # (provided)
│       ├── Main.java             # (provided)
│       ├── Demo.java             # Demonstration for Extract
│       ├── FilterDemo.java       # Demonstration for Filter
│       └── TestRunner.java       # Comprehensive test runner
├── test/
│   └── twitter/
│       ├── ExtractTest.java      # Task 1 tests (10 tests)
│       ├── FilterTest.java       # Task 2 tests (15 tests)
│       └── SocialNetworkTest.java # (provided)
├── lib/
│   └── javax.json-1.0.jar        # JSON library
└── bin/                          # Compiled classes (ignored by git)
```

## Building and Running

### Compile All Files
```bash
javac -cp "lib\*" -d bin src\twitter\*.java
```

### Run Demonstrations
```bash
# Extract demo
java -cp "bin;lib\*" twitter.Demo

# Filter demo
java -cp "bin;lib\*" twitter.FilterDemo

# Comprehensive test runner
java -cp "bin;lib\*" twitter.TestRunner
```

### Run Main Program
```bash
java -ea -cp "bin;lib\*" twitter.Main
```

## Test Results

**Total Tests:** 25  
**Passed:** 25 ✅  
**Failed:** 0  
**Success Rate:** 100%

### Task 1 (Extract.java)
- ✅ testGetTimespanTwoTweets
- ✅ testGetTimespanSingleTweet
- ✅ testGetTimespanReverseChronological
- ✅ testGetTimespanMixedOrder
- ✅ testGetTimespanSameTimestamps
- ✅ testGetMentionedUsersNoMention
- ✅ testGetMentionedUsersSingleMention
- ✅ testGetMentionedUsersMultipleMentions
- ✅ testGetMentionedUsersCaseInsensitive
- ✅ testGetMentionedUsersEmailNotMention

### Task 2 (Filter.java)
- ✅ testWrittenByMultipleTweetsSingleResult
- ✅ testWrittenByNoMatches
- ✅ testWrittenByEmptyList
- ✅ testWrittenByCaseInsensitive
- ✅ testWrittenByMultipleMatches
- ✅ testInTimespanMultipleTweetsMultipleResults
- ✅ testInTimespanNoMatches
- ✅ testInTimespanAtBoundaries
- ✅ testInTimespanInstant
- ✅ testContaining
- ✅ testContainingNoMatches
- ✅ testContainingEmptyList
- ✅ testContainingEmptyWords
- ✅ testContainingCaseInsensitive
- ✅ testContainingMultipleWords

## Implementation Highlights

### Extract.java
- **Algorithm Complexity:** O(n) for both methods
- **Regex Pattern:** Used negative lookahead/lookbehind for accurate @mention detection
- **Edge Cases:** Handles empty lists, email addresses, case variations

### Filter.java
- **Algorithm Complexity:** O(n) for writtenBy and inTimespan, O(n*m*w) for containing
- **Word Matching:** Splits by whitespace for exact word boundaries
- **Boundary Handling:** Timespan boundaries are inclusive

## Technologies Used
- **Language:** Java 21
- **Testing:** JUnit 4
- **Build:** Command-line javac
- **Libraries:** javax.json-1.0

## Author
Sohail

## Course Information
MIT 6.005 - Software Construction  
Problem Set 1 - Twitter Analysis

## License
Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.

---

**Status:** ✅ All tasks completed successfully  
**Date:** October 6, 2025
