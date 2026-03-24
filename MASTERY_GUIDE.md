# Java Interview Practice Guide - Mastery Approach

## Your Program Suite (10 Programs)

✓ Complete programs are now in your `/src/main/java/com/example/` directory:
1. **Reverse.java** - Basic string reversal
2. **ReverseSentence.java** - Reverse with spaces  
3. **MaxNumder.java** - Find maximum (FIXED)
4. **FizzBuzz.java** - Classic interview problem
5. **Palindrome.java** - Two-pointer technique
6. **CountVowels.java** - String iteration
7. **FindDuplicates.java** - HashMap counting
8. **StringFrequency.java** - HashMap with Strings
9. **TwoSum.java** - HashMap lookup (MOST IMPORTANT)
10. **BubbleSort.java** - Sorting algorithm

---

## MASTERY PATH: 3-Step Learning Model

### STEP 1: UNDERSTAND (Read the code + comments)
- Open each file in VS Code
- Read the detailed comments explaining:
  - WHAT the program does
  - WHY it's important
  - HOW it works
  - CONCEPTS it teaches

### STEP 2: RUN & EXPERIMENT (Execute + modify)
- Run each program (see "How to Run" section below)
- Modify test cases to see how output changes
- Try edge cases: empty strings, single elements, duplicates
- Example: Change array in MaxNumder, rerun instantly

### STEP 3: WRITE FROM MEMORY (Close file + code)
- Close the file
- Open a new temp file
- Write the program again WITHOUT looking
- Run to verify correctness
- Repeat until perfect

---

## How to Run Programs

### Option 1: Using Maven (Recommended)
```bash
cd /Users/toufeeq/demo

# Compile all programs
mvn compile

# Run a specific program
mvn exec:java -Dexec.mainClass="com.example.Reverse"
mvn exec:java -Dexec.mainClass="com.example.FizzBuzz"
mvn exec:java -Dexec.mainClass="com.example.TwoSum"
```

### Option 2: Using VS Code Terminal
```bash
cd /Users/toufeeq/demo/src/main/java/com/example

# Compile specific file
javac Reverse.java
java com.example.Reverse

# Or compile all
javac *.java
java com.example.FizzBuzz
```

---

## CONCEPT DEEP DIVES

### CONCEPT 1: Two-Pointer Technique (Used in: Reverse, Palindrome)

**What it is:**
- Start pointers at opposite ends
- Move towards center, checking conditions
- When they meet -> processing complete

**Why it matters:**
- Efficient way to process sequences bidirectionally
- Used in palindrome checking, array reversal, two sum variants

**Code Pattern:**
```java
int left = 0;
int right = arr.length - 1;
while (left < right) {
    if (condition) return false;
    left++;
    right--;
}
return true;
```

**Practice Program:** Palindrome.java

---

### CONCEPT 2: HashMap (Used in: FindDuplicates, StringFrequency, TwoSum)

**What it is:**
- Key-Value pairs (like a dictionary)
- Lookup is O(1) - instant, regardless of size
- Perfect for counting and finding patterns

**Key Methods:**
```java
map.put(key, value)              // Store
map.get(key)                     // Retrieve (returns null if not exists)
map.getOrDefault(key, default)   // Get value or default
map.containsKey(key)             // Check if exists
map.keySet()                     // Get all keys
```

**Pattern 1: Counting Occurrences**
```java
for (int num : arr) {
    map.put(num, map.getOrDefault(num, 0) + 1);
}
```

**Pattern 2: Fast Lookup**
```java
for (int num : arr) {
    int complement = target - num;
    if (map.containsKey(complement)) return true;
    map.put(num, index);
}
```

**Practice Programs:** FindDuplicates.java, StringFrequency.java, TwoSum.java

**Interview Quote:**
> "HashMap is my go-to for interviews. O(1) lookup beats everything. When you need to find patterns or count things, think HashMap first."

---

### CONCEPT 3: String Iteration (Used in: Reverse, CountVowels, Palindrome)

**Key Methods:**
```java
str.length()              // Length of string
str.charAt(i)             // Character at index i
str.substring(start)      // Substring from start
str.split(" ")            // Split by delimiter
str.toLowerCase()         // Convert to lowercase
```

**Common Patterns:**
```java
// Loop through each character
for (int i = 0; i < str.length(); i++) {
    char c = str.charAt(i);
    if (condition) count++;
}

// Reverse by starting from end
for (int i = str.length() - 1; i >= 0; i--) {
    result += str.charAt(i);
}
```

---

### CONCEPT 4: Loops & Nested Loops (Used in: FizzBuzz, BubbleSort)

**Simple Loop (checking condition):**
```java
for (int i = 1; i <= 100; i++) {
    if (i % 15 == 0) System.out.println("FizzBuzz");
    else if (i % 3 == 0) System.out.println("Fizz");
    // ... etc
}
```

**Nested Loop (comparisons):**
```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n - i - 1; j++) {
        if (arr[j] > arr[j + 1]) {
            // Swap
        }
    }
}
```

**Critical Points:**
- Check MOST SPECIFIC condition first (FizzBuzz: check 15 before 3)
- Optimize inner loop bounds (BubbleSort: n-i-1 to avoid already-sorted elements)
- Off-by-one errors are common - trace through manually

---

## PRACTICE SCHEDULE

### Day 1: FOUNDATION GROUP
- Read all comments in: Reverse, ReverseSentence, MaxNumder
- Run each program 3 times with different inputs
- Write ReverseSentence.java from memory

### Day 2: SOLVE & ANALYZE
- Read FizzBuzz and Palindrome carefully
- Trace through FizzBuzz logic for numbers 1-20
- Trace through Palindrome for "racecar" step-by-step
- Write both from memory

### Day 3: DATA STRUCTURES GROUP
- Deep dive into HashMap explanation above
- Read and run: FindDuplicates, StringFrequency, TwoSum
- Run TwoSum with 5 different test cases
- Write all 3 from memory

### Day 4: ALGORITHMS
- Read BubbleSort explanation
- Trace through bubble sort for [5, 2, 8, 1]
- Understand why inner loop uses (n - i - 1)
- Write from memory twice

### Day 5: INTEGRATION
- Write ALL 10 programs from memory (cold start)
- No looking at any files
- Run each one to verify correctness

---

## COMMON MISTAKES TO AVOID

❌ **FizzBuzz:** Checking i % 3 before i % 15
- Fixes: Check most specific condition first

❌ **Palindrome:** Off-by-one in pointer logic
- Fix: Use `while (left < right)` not `<=`

❌ **HashMap:** Using `map.get(key)` without checking if exists
- Fix: Use `map.containsKey(key)` first OR `getOrDefault()`

❌ **BubbleSort:** Inner loop incorrectly bounded
- Fix: Inner loop should be `j < n - i - 1`

❌ **String Operations:** Forgetting to handle case
- Fix: Call `.toLowerCase()` before checking characters

---

## INTERVIEW STRATEGY

### Before You Write Code (30 seconds)
1. **Repeat the problem** in your own words
2. **State your approach:** "I'll use a HashMap to count frequencies..."
3. **Give time complexity:** "This is O(n) time, O(n) space"

### While Writing Code (2-3 minutes)
1. **Write variable names clearly:** `complement`, `count`, not `x`, `y`
2. **Add 1-2 comment lines** explaining logic
3. **Test mentally** for edge cases: empty, single element, duplicates

### After You Write Code (1 minute)
1. **Trace through an example:** "For input [1, 2, 3, 2], we'd..."
2. **State the output:** "We'd print 2 appears 2 times"
3. **Ask if they want optimizations:** "Should I handle negative numbers or zeros?"

---

## TALKING POINTS FOR INTERVIEW

### HashMap
> "HashMap gives me O(1) lookup time. When I need to count occurrences or check if something exists, HashMap is my first choice because searching an array would be O(n)."

### Two-Pointer Technique
> "I use two-pointer technique for palindromes and reversal. Start from opposite ends, move towards center. Very efficient because I don't need extra space."

### Sorting
> "BubbleSort isn't practical, but it shows I understand fundamental concepts. In real projects, I'd use Java's built-in Arrays.sort() which is O(n log n)."

### Trade-offs
> "I optimize for readability first, then check if there are performance concerns. For example, I could use StringBuilder instead of String concatenation for better performance."

---

## SUCCESS METRICS

✓ **You've mastered this when:**
1. Can write any program in 5 minutes without looking
2. Can explain the WHY behind each concept
3. Can handle edge cases (empty input, single element, massive arrays)
4. Can discuss time/space complexity confidently
5. Can modify programs slightly (e.g., "Find all duplicates, not just count")

---

## NEXT STEPS

1. **NOW:** Pick one program, read carefully, run it
2. **Today:** Run all 10 programs, see outputs
3. **Tomorrow:** Write 3 from memory
4. **This week:** Write all 10 from memory multiple times
5. **Before interview:** Review HashMap concepts (80% of questions)

You've got this! 💪

Good luck with GE HealthCare! 🚀
