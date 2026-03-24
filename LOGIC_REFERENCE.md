# COMPLETE LOGIC REFERENCE GUIDE
## All 10 Problems - Printable Quick Reference

---

## **PROBLEM 1: Two Sum (No Duplicate Pairs)**

**Goal:** Find two numbers that sum to target. Avoid duplicate pairs.

**Logic:**
```
Input: [1, 5, 7, -1, 5], target = 6

Outer loop i:  Choose first number
Inner loop j:  Start from i+1 (avoid reverse pairs)
  If arr[i] + arr[j] == target → Print pair
  
Example:
i=0 (1):  j=1 (5): 1+5=6 ✓ Print "1 + 5 = 6"
          j=2 (7): 1+7=8 ✗
          j=3 (-1): 1+(-1)=0 ✗
          j=4 (5): 1+5=6 ✓ Print "1 + 5 = 6"
          
i=1 (5):  j=2 (7): 5+7=12 ✗
          j=3 (-1): 5+(-1)=4 ✗
          j=4 (5): 5+5=10 ✗
          
i=2 (7):  j=3 (-1): 7+(-1)=6 ✓ Print "7 + (-1) = 6"
          j=4 (5): 7+5=12 ✗
```

---

## **PROBLEM 2: Count Palindrome Numbers**

**Goal:** Count how many numbers read the same forwards and backwards.

**Logic:**
```
Convert number to string, use TWO-POINTER technique:

Input: [121, 123, 111, 5]

For 121:
  String: "121"
  left=0 ('1'), right=2 ('1'): '1' == '1' ✓ → Move both
  left=1 ('2'), right=1 ('2'): Same position → PALINDROME ✓
  Count = 1

For 123:
  String: "123"
  left=0 ('1'), right=2 ('3'): '1' != '3' ✗ → NOT PALINDROME
  Count = 1

For 111:
  String: "111"
  left=0 ('1'), right=2 ('1'): '1' == '1' ✓ → Move both
  left=1 ('1'), right=1 ('1'): Same position → PALINDROME ✓
  Count = 2

For 5:
  String: "5"
  Single digit → Always PALINDROME ✓
  Count = 3

FINAL: 3
```

---

## **PROBLEM 3: Find Single Element**

**Goal:** Find the element that appears ONCE (all others appear twice).

**Logic:**
```
Input: [4, 4, 2, 2, 5, 5, 7]

Nested loops - count each element:

i=0, check 4:
  j=0: arr[0]=4 == 4? YES, count++
  j=1: arr[1]=4 == 4? YES, count++
  count = 2 (skip, appears twice)

i=1, check 4: Already checked, skip

i=2, check 2:
  j=0: arr[0]=4 == 2? NO
  j=1: arr[1]=4 == 2? NO
  j=2: arr[2]=2 == 2? YES, count++
  j=3: arr[3]=2 == 2? YES, count++
  count = 2 (skip, appears twice)

... continue ...

i=6, check 7:
  j=0 to j=6: Only match at j=6
  count = 1 → THIS IS IT! Print 7
```

---

## **PROBLEM 4: Check Sorted AND Find Max**

**Goal:** Is array sorted ascending? What's the max?

**Logic:**
```
Input: [1, 3, 5, 7, 9]

SINGLE LOOP - check both conditions:

Initialize: max = arr[0] = 1, isSorted = true

i=1: arr[1]=3
  Is 3 < 1? NO → isSorted stays true
  Is 3 > 1? YES → max = 3

i=2: arr[2]=5
  Is 5 < 3? NO → isSorted stays true
  Is 5 > 3? YES → max = 5

i=3: arr[3]=7
  Is 7 < 5? NO → isSorted stays true
  Is 7 > 5? YES → max = 7

i=4: arr[4]=9
  Is 9 < 7? NO → isSorted stays true
  Is 9 > 7? YES → max = 9

RESULT: Array is SORTED, Max = 9
```

---

## **PROBLEM 5: Three Sum (Find Triplets)**

**Goal:** Find 3 numbers that sum to target.

**Logic:**
```
Input: [1, 0, -1, 0, -2, 2], target = 0

TRIPLE NESTED LOOPS:

for i = first number
  for j = second number (j > i)
    for k = third number (k > j)
      if arr[i] + arr[j] + arr[k] == target
        Print the triplet

Example matching:
i=0 (1), j=2 (-1), k=5 (2): 1+(-1)+2 = 2 ✗
i=1 (0), j=3 (0), k=4 (-2): 0+0+(-2) = -2 ✗
i=4 (-2), j=3 (0), k=5 (2): -2+0+2 = 0 ✓ PRINT
```

---

## **PROBLEM 6: Count Consonants**

**Goal:** Count letters that are NOT vowels.

**Logic:**
```
Input: "hello world"

Convert to lowercase: "hello world"
Split into chars: ['h','e','l','l','o',' ','w','o','r','l','d']

For each character:
  Is it a LETTER? (not space/punctuation)
    Is it NOT in "aeiou"?
      YES → Add to consonants list, count++
      NO → Skip (it's a vowel)

h: Letter? YES. In vowels? NO → Add, count=1
e: Letter? YES. In vowels? YES → Skip
l: Letter? YES. In vowels? NO → Add, count=2
l: Letter? YES. In vowels? NO → Add, count=3
o: Letter? YES. In vowels? YES → Skip
 : Space? NO → Skip
w: Letter? YES. In vowels? NO → Add, count=4
o: Letter? YES. In vowels? YES → Skip
r: Letter? YES. In vowels? NO → Add, count=5
l: Letter? YES. In vowels? NO → Add, count=6
d: Letter? YES. In vowels? NO → Add, count=7

RESULT: h,l,l,w,r,l,d = 7
```

---

## **PROBLEM 7: Second Largest**

**Goal:** Find the second biggest number.

**Logic:**
```
Input: [1, 9, 3, 9, 5]

FIRST LOOP - Find maximum:
  max = 1
  Check each: 9 > 1? YES, max=9
              3 > 9? NO
              9 > 9? NO (equal, don't update)
              5 > 9? NO
  max = 9

SECOND LOOP - Find second largest (NOT equal to max):
  secondMax = -∞
  Check each: 1 != 9? YES. 1 > -∞? YES → secondMax=1
              9 != 9? NO → Skip
              3 != 9? YES. 3 > 1? YES → secondMax=3
              9 != 9? NO → Skip
              5 != 9? YES. 5 > 3? YES → secondMax=5
  secondMax = 5

RESULT: Second Largest = 5
```

---

## **PROBLEM 8: Balanced Parentheses**

**Goal:** Are all ( matched with )?

**Logic:**
```
Input: "(())"

COUNTER METHOD:
- ( → counter++
- ) → counter--
- At any point, counter must NOT go negative
- Final counter must equal 0

Example "(())":
i=0, '(': counter = 0+1 = 1. Is 1 < 0? NO ✓
i=1, '(': counter = 1+1 = 2. Is 2 < 0? NO ✓
i=2, ')': counter = 2-1 = 1. Is 1 < 0? NO ✓
i=3, ')': counter = 1-1 = 0. Is 0 < 0? NO ✓

After loop: Is counter == 0? YES ✓
RESULT: YES (balanced)

Example "())":
i=0, '(': counter = 0+1 = 1. Is 1 < 0? NO ✓
i=1, ')': counter = 1-1 = 0. Is 0 < 0? NO ✓
i=2, ')': counter = 0-1 = -1. Is -1 < 0? YES ✗
RESULT: NO (closing before opening)
```

---

## **PROBLEM 9: Remove Duplicates**

**Goal:** Keep only first occurrence of each number.

**Logic:**
```
Input: [1, 2, 2, 3, 1, 4]

DOUBLE LOOP - "Have I seen this before?"

result = [], count = 0

i=0, arr[0]=1:
  Inner j loop (0 to 0): Nothing in result yet
  isDuplicate = false → Add 1
  result=[1], count=1

i=1, arr[1]=2:
  Inner j loop:
    j=0: result[0]=1 == 2? NO
  isDuplicate = false → Add 2
  result=[1,2], count=2

i=2, arr[2]=2:
  Inner j loop:
    j=0: result[0]=1 == 2? NO
    j=1: result[1]=2 == 2? YES → isDuplicate=true, BREAK
  isDuplicate = true → SKIP (don't add)
  result=[1,2], count=2

i=3, arr[3]=3:
  Inner j loop:
    j=0: result[0]=1 == 3? NO
    j=1: result[1]=2 == 3? NO
  isDuplicate = false → Add 3
  result=[1,2,3], count=3

i=4, arr[4]=1:
  Inner j loop:
    j=0: result[0]=1 == 1? YES → isDuplicate=true, BREAK
  isDuplicate = true → SKIP
  result=[1,2,3], count=3

i=5, arr[5]=4:
  Inner j loop:
    j=0,1,2: No match
  isDuplicate = false → Add 4
  result=[1,2,3,4], count=4

RESULT: [1, 2, 3, 4]
```

---

## **PROBLEM 10: Longest Substring (No Repeats)**

**Goal:** Find longest substring where no character appears twice.

**Logic:**
```
Input: "abcabcbb"

DOUBLE LOOP - Try all starting points:

i=0, start='a':
  current = ""
  j=0, c='a':
    Is 'a' in ""? NO → Add 'a'
    current = "a"
    Is 1 > 0? YES → maxLength=1, longest="a"
  
  j=1, c='b':
    Is 'b' in "a"? NO → Add 'b'
    current = "ab"
    Is 2 > 1? YES → maxLength=2, longest="ab"
  
  j=2, c='c':
    Is 'c' in "ab"? NO → Add 'c'
    current = "abc"
    Is 3 > 2? YES → maxLength=3, longest="abc"
  
  j=3, c='a':
    Is 'a' in "abc"? YES (at position 0) → BREAK

i=1, start='b':
  current = ""
  j=1, c='b':
    Is 'b' in ""? NO → Add 'b'
    current = "b"
    Is 1 > 3? NO → Don't update
  
  j=2, c='c':
    Is 'c' in "b"? NO → Add 'c'
    current = "bc"
    Is 2 > 3? NO → Don't update
  
  j=3, c='a':
    Is 'a' in "bc"? NO → Add 'a'
    current = "bca"
    Is 3 > 3? NO → Don't update (equal)
  
  j=4, c='b':
    Is 'b' in "bca"? YES (at position 0) → BREAK

... Continue with i=2,3,4,5,6 ...
All produce substrings ≤ 3 in length

RESULT: longest = "abc", maxLength = 3
```

---

## **HASH MAPS - WHAT ARE THEY?**

**Definition:** A Hash Map stores **key-value pairs**. Think of it like a dictionary where you look up a word to get its definition.

```
HashMap<String, Integer> map = new HashMap<>();

map.put("apple", 5);    // key="apple", value=5
map.put("banana", 3);   // key="banana", value=3

map.get("apple");       // Returns: 5
map.get("banana");      // Returns: 3
map.containsKey("apple"); // Returns: true
```

**Real Example - Count Frequency:**

```
Input: "hello"

HashMap<Character, Integer> frequency = new HashMap<>();

Loop through each character:
h: frequency.put('h', 1);     → Map: {h:1}
e: frequency.put('e', 1);     → Map: {h:1, e:1}
l: frequency.get('l')=null → frequency.put('l', 1);     → Map: {h:1, e:1, l:1}
l: frequency.get('l')=1 → frequency.put('l', 1+1=2);   → Map: {h:1, e:1, l:2}
o: frequency.put('o', 1);     → Map: {h:1, e:1, l:2, o:1}

RESULT: h appears 1 time, e appears 1 time, l appears 2 times, o appears 1 time
```

**Why Use Hash Maps?**
- **Fast lookup:** Find a value by key in O(1) time
- **Count frequencies:** Store how many times each element appears
- **Check duplicates:** See if you've seen something before

**vs. Arrays/Nested Loops:**
- Array: You need nested loops to check if duplicate (slow O(n²))
- HashMap: Just check `map.containsKey(element)` (fast O(1))

---

## **STRINGS - WHAT ARE THEY & METHODS**

**Definition:** A String is a sequence of characters. Like a line of text.

```
String str = "hello";
Characters: h, e, l, l, o
Index:      0, 1, 2, 3, 4
```

### **String Methods Used in Problems**

| Method | What It Does | Example | Returns |
|--------|-------------|---------|---------|
| `length()` | How many characters? | `"hello".length()` | `5` |
| `charAt(i)` | Get character at position i | `"hello".charAt(0)` | `'h'` |
| `indexOf(c)` | Find position of character | `"hello".indexOf('l')` | `2` (first l) |
| `substring(i)` | Get text from position i to end | `"hello".substring(1)` | `"ello"` |
| `substring(i, j)` | Get text from i to j | `"hello".substring(1, 3)` | `"el"` |
| `toLowerCase()` | Convert to lowercase | `"HeLLo".toLowerCase()` | `"hello"` |
| `toUpperCase()` | Convert to uppercase | `"hello".toUpperCase()` | `"HELLO"` |
| `split("")` | Break into array of chars | `"hi".split("")` | `["", "h", "i", ""]` |
| `contains(str)` | Does it contain this text? | `"hello".contains("ell")` | `true` |

### **indexOf() Detail Explanation**

```
"abcabc".indexOf('a');      // Returns 0 (first 'a' at position 0)
"abcabc".indexOf('b');      // Returns 1
"abcabc".indexOf('c');      // Returns 2
"abcabc".indexOf('d');      // Returns -1 (NOT FOUND)

KEY: If NOT found → returns -1
     If found → returns the position (0, 1, 2, ...)

Usage in code:
int pos = current.indexOf(c);
if (pos != -1) {  // FOUND
    // do something
} else {          // NOT FOUND
    // do something else
}
```

### **charAt() Explanation**

```
String str = "hello";
Index:       01234

str.charAt(0);  // 'h'
str.charAt(1);  // 'e'
str.charAt(2);  // 'l'
str.charAt(3);  // 'l'
str.charAt(4);  // 'o'

WARNING: If index is too big, ERROR!
str.charAt(10); // ERROR (only 0-4 exist)
```

---

## **ARRAYS - WHAT ARE THEY & METHODS**

**Definition:** An Array is a list of items in order. All items are the same type.

```
int[] arr = {1, 5, 7, -1, 5};
Values:     1, 5, 7, -1, 5
Index:      0, 1, 2, 3,  4
Length:     5
```

### **Array Methods/Properties**

| Method | What It Does | Example | Returns |
|--------|-------------|---------|---------|
| `.length` | How many elements? | `arr.length` | `5` |
| `arr[i]` | Get element at position i | `arr[0]` | `1` |
| `arr[i] = value` | Change element | `arr[1] = 99` | — |
| `Arrays.toString(arr)` | Convert to text | `Arrays.toString(arr)` | `"[1, 5, 7, -1, 5]"` |
| `Arrays.copyOf(arr, n)` | Copy first n elements | `Arrays.copyOf(arr, 3)` | `[1, 5, 7]` |

### **Array Accessing**

```
int[] nums = {10, 20, 30, 40, 50};

nums[0];      // 10
nums[1];      // 20
nums[4];      // 50

nums[0] = 99;  // Change first element to 99
               // nums is now {99, 20, 30, 40, 50}

nums.length;   // 5 (NO () because it's a property)
```

### **Looping Through Arrays**

```
int[] arr = {1, 2, 3};

// Method 1: Traditional for loop (access by index)
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);  // 1, 2, 3
}

// Method 2: For-each loop (just get values)
for (int num : arr) {
    System.out.println(num);  // 1, 2, 3
}

// Method 3: While loop
int i = 0;
while (i < arr.length) {
    System.out.println(arr[i]);
    i++;
}
```

---

## **COMMON METHODS USED IN PROBLEMS**

### **String Methods**

```java
// Problem 2, 6, 8, 10
String.valueOf(int)           // Convert number to string
str.toLowerCase()             // Convert to lowercase
str.charAt(index)             // Get character at index
str.indexOf(character)        // Find position of character (-1 if not found)
str.length()                  // Get length of string
str.substring(start, end)     // Get part of string

// Problem 6
str.split("")                 // Split into character array
Character.isLetter(char)      // Is it a letter?
vowels.indexOf(char)          // Find in vowels string
```

### **Array Methods**

```java
// Problem 1, 3, 4, 5, 7, 9
java.util.Arrays.toString(arr)   // Convert array to string for printing
arr.length                         // Get array size

// Creating arrays
int[] result = new int[10];        // Create array of size 10
int[] finalResult = new int[count];// Create array of specific size

// Copying arrays
for (int i = 0; i < count; i++) {
    finalResult[i] = result[i];    // Copy element by element
}
```

### **Integer Methods**

```java
Integer.MIN_VALUE                  // Smallest integer (used for finding max)
Integer.MAX_VALUE                  // Largest integer (used for finding min)

// Example:
int secondMax = Integer.MIN_VALUE;
if (arr[i] > secondMax) {
    secondMax = arr[i];            // Update if bigger
}
```

---

## **HASH MAP vs ARRAY vs NESTED LOOPS**

### **Scenario: Check if Duplicate**

**Method 1: Nested Loops (SLOW - O(n²))**
```java
boolean isDuplicate = false;
for (int j = 0; j < count; j++) {
    if (arr[i] == result[j]) {     // Check each element one by one
        isDuplicate = true;
        break;
    }
}
```

**Method 2: HashMap (FAST - O(1))**
```java
HashMap<Integer, Boolean> seen = new HashMap<>();

if (seen.containsKey(arr[i])) {     // Check instantly
    // It's a duplicate
} else {
    seen.put(arr[i], true);         // Remember it
}
```

**Speed Comparison:**
- Array with 100 elements: Check ~100 times = slow ❌
- HashMap with 100 elements: Check instantly = fast ✅

---

## **LOOPS - WHAT ARE THEY?**

**Definition:** A loop repeats code multiple times. Instead of writing the same code over and over, you write it once and let the loop run it.

### **Why Use Loops?**

```
WITHOUT LOOP (repetitive):
System.out.println(arr[0]);
System.out.println(arr[1]);
System.out.println(arr[2]);
System.out.println(arr[3]);
System.out.println(arr[4]);

WITH LOOP (clean):
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}
```

---

## **TYPE 1: FOR LOOP (Most Common)**

**Syntax:**
```java
for (int i = 0; i < 5; i++) {
    System.out.println(i);
}
```

**Parts:**
- `int i = 0` → **Start:** i begins at 0
- `i < 5` → **Condition:** Keep looping while i is less than 5
- `i++` → **Update:** After each loop, increase i by 1

**Output:**
```
0
1
2
3
4
```

**Real Example - Loop Through Array:**

```
int[] arr = {10, 20, 30};

for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}

Execution:
i=0: arr[0]=10 → Print "10"
i=1: arr[1]=20 → Print "20"
i=2: arr[2]=30 → Print "30"
i=3: 3 < 3? NO → Stop
```

**Common Patterns:**

```
// Count up: 0, 1, 2, 3, 4, 5
for (int i = 0; i <= 5; i++) {
    System.out.println(i);
}

// Count down: 5, 4, 3, 2, 1, 0
for (int i = 5; i >= 0; i--) {
    System.out.println(i);
}

// Start from 1: 1, 2, 3, 4, 5
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}

// Skip by 2: 0, 2, 4, 6, 8
for (int i = 0; i <= 10; i += 2) {
    System.out.println(i);
}
```

---

## **TYPE 2: WHILE LOOP (Until Condition False)**

**Syntax:**
```java
int i = 0;
while (i < 5) {
    System.out.println(i);
    i++;
}
```

**How It Works:**
- Check condition: Is `i < 5`?
- If YES: Run code block, then update i
- If NO: Exit loop

**Output:**
```
0
1
2
3
4
```

**When to Use:**
- You don't know how many times to loop
- You loop until a condition becomes false
- You need flexible loop control

**Real Example - Find Number:**

```
int[] arr = {3, 7, 5, 2, 9};
int target = 5;
int i = 0;

while (i < arr.length && arr[i] != target) {
    i++;
}

if (i < arr.length) {
    System.out.println("Found " + target + " at position " + i);
} else {
    System.out.println("Not found");
}

Execution:
i=0: arr[0]=3, 3!=5? YES → i=1
i=1: arr[1]=7, 7!=5? YES → i=2
i=2: arr[2]=5, 5!=5? NO → Exit loop

i=2, which is < 5 → Print "Found 5 at position 2"
```

---

## **TYPE 3: DO-WHILE LOOP (Run First, Check Later)**

**Syntax:**
```java
int i = 0;
do {
    System.out.println(i);
    i++;
} while (i < 5);
```

**How It Works:**
- Run code block **first**
- Then check condition
- If condition is true, repeat

**Key Difference:** Runs at least **once**, even if condition is false

**Example:**

```
int i = 5;

// Regular while: Won't run (5 < 5 is false)
while (i < 5) {
    System.out.println(i);
}

// Do-while: Runs once (even though 5 < 5 is false)
do {
    System.out.println(i);
    i++;
} while (i < 5);

Output: 5 (prints once even though condition is false)
```

**When to Use:**
- You need to run code at least once
- Menus/games (show menu, then ask if continue)

---

## **TYPE 4: FOR-EACH LOOP (Simplified)**

**Syntax:**
```java
int[] arr = {10, 20, 30};

for (int num : arr) {
    System.out.println(num);
}
```

**How It Works:**
- Takes each element from `arr`
- Assigns it to `num`
- Runs code block for each element

**Output:**
```
10
20
30
```

**vs. Regular For Loop:**

```
// Regular for loop (need index)
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}

// For-each loop (just need values)
for (int num : arr) {
    System.out.println(num);
}

// Both print same thing, but for-each is cleaner
```

**Limitation:** You can't modify index with for-each

```
// For-each: Can't change i
for (int num : arr) {
    // Can't access index position
}

// Regular for: Can access index
for (int i = 0; i < arr.length; i++) {
    System.out.println("Position " + i + ": " + arr[i]);
}
```

---

## **NESTED LOOPS (Loop Inside Loop)**

**Definition:** A loop inside another loop.

### **Example 1: Simple Nested Loop**

```
for (int i = 1; i <= 3; i++) {
    for (int j = 1; j <= 2; j++) {
        System.out.println("i=" + i + ", j=" + j);
    }
}

Execution:
i=1: 
  j=1: Print "i=1, j=1"
  j=2: Print "i=1, j=2"
i=2:
  j=1: Print "i=2, j=1"
  j=2: Print "i=2, j=2"
i=3:
  j=1: Print "i=3, j=1"
  j=2: Print "i=3, j=2"

Output:
i=1, j=1
i=1, j=2
i=2, j=1
i=2, j=2
i=3, j=1
i=3, j=2
```

### **Example 2: Nested Loop for Array Pairs**

```
int[] arr = {1, 2, 3};

for (int i = 0; i < arr.length; i++) {
    for (int j = i + 1; j < arr.length; j++) {
        System.out.println(arr[i] + " + " + arr[j]);
    }
}

Execution:
i=0 (arr[0]=1):
  j=1 (arr[1]=2): Print "1 + 2"
  j=2 (arr[2]=3): Print "1 + 3"
i=1 (arr[1]=2):
  j=2 (arr[2]=3): Print "2 + 3"
i=2 (arr[2]=3):
  j=? (j starts at 3, which is NOT < 3) → Skip

Output:
1 + 2
1 + 3
2 + 3
```

### **Example 3: Triple Nested Loop (Three Sum Problem)**

```
int[] arr = {1, 2, 3, 4};

for (int i = 0; i < arr.length; i++) {
    for (int j = i + 1; j < arr.length; j++) {
        for (int k = j + 1; k < arr.length; k++) {
            System.out.println(arr[i] + ", " + arr[j] + ", " + arr[k]);
        }
    }
}

Output (all combinations of 3 numbers):
1, 2, 3
1, 2, 4
1, 3, 4
2, 3, 4
```

**Performance Note:**
- Single loop: O(n)
- Double loop: O(n²) - slower
- Triple loop: O(n³) - much slower

---

## **LOOP CONTROL STATEMENTS**

### **break - Exit Loop**

```
for (int i = 0; i < 10; i++) {
    if (i == 5) {
        break;  // Exit loop immediately
    }
    System.out.println(i);
}

Output: 0, 1, 2, 3, 4 (stops before 5)
```

**Use Case:**
```
// Find a number in array
int[] arr = {3, 7, 5, 2, 9};
for (int i = 0; i < arr.length; i++) {
    if (arr[i] == 5) {
        System.out.println("Found 5 at position " + i);
        break;  // Stop searching
    }
}
```

### **continue - Skip This Round**

```
for (int i = 0; i < 10; i++) {
    if (i == 5) {
        continue;  // Skip to next round
    }
    System.out.println(i);
}

Output: 0, 1, 2, 3, 4, 6, 7, 8, 9 (5 is skipped)
```

**Use Case:**
```
// Skip even numbers
for (int i = 1; i <= 10; i++) {
    if (i % 2 == 0) {
        continue;  // Skip even numbers
    }
    System.out.println(i);  // Print only odd
}

Output: 1, 3, 5, 7, 9
```

### **break vs continue Table**

| Statement | Effect | Common Use |
|-----------|--------|-----------|
| `break` | Exit loop completely | Found target, stop searching |
| `continue` | Skip current round, continue loop | Skip certain values |
| `return` | Exit entire method | Error found, exit function |

---

## **LOOP PATTERNS IN OUR PROBLEMS**

### **Pattern 1: Check Every Element (Single Loop)**

**Used in:** Problem 4, 6, 7

```
for (int i = 0; i < arr.length; i++) {
    if (arr[i] > max) {
        max = arr[i];
    }
}
```

### **Pattern 2: Compare Pairs (Double Loop, j = i+1)**

**Used in:** Problem 1, 9, 10

```
for (int i = 0; i < arr.length; i++) {
    for (int j = i + 1; j < arr.length; j++) {
        if (arr[i] + arr[j] == target) {
            print pair;
        }
    }
}
```

### **Pattern 3: Check Already Seen (Double Loop, j = 0 to count)**

**Used in:** Problem 9

```
for (int i = 0; i < arr.length; i++) {
    boolean isDuplicate = false;
    for (int j = 0; j < count; j++) {
        if (arr[i] == result[j]) {
            isDuplicate = true;
            break;
        }
    }
    if (!isDuplicate) {
        result[count] = arr[i];
        count++;
    }
}
```

### **Pattern 4: Expand Until Condition (Double Loop with break)**

**Used in:** Problem 10

```
for (int i = 0; i < str.length; i++) {
    String current = "";
    for (int j = i; j < str.length; j++) {
        char c = str.charAt(j);
        if (current.indexOf(c) != -1) {
            break;  // Stop expanding
        }
        current = current + c;
    }
}
```

### **Pattern 5: Try All Triplets (Triple Loop)**

**Used in:** Problem 5

```
for (int i = 0; i < arr.length; i++) {
    for (int j = i + 1; j < arr.length; j++) {
        for (int k = j + 1; k < arr.length; k++) {
            if (arr[i] + arr[j] + arr[k] == target) {
                print triplet;
            }
        }
    }
}
```

---

## **QUICK LOOP REFERENCE**

| Loop Type | Syntax | When Use? | Speed |
|-----------|--------|-----------|-------|
| **for** | `for(int i=0;i<5;i++)` | Know iteration count | Fast |
| **while** | `while(condition)` | Until condition false | Fast |
| **do-while** | `do {...} while(cond)` | Run at least once | Fast |
| **for-each** | `for(int x : arr)` | Loop through values | Fast |
| **Nested** | Loop inside loop | Compare pairs/triplets | Slow (O(n²) or O(n³)) |

---

## **KEY IF STATEMENTS CHEAT SHEET**

| IF Statement | Meaning | Example |
|--------------|---------|---------|
| `if (a == b)` | Are they equal? | `5 == 5` → YES |
| `if (a != b)` | Are they different? | `5 != 3` → YES |
| `if (a > b)` | Is a bigger? | `7 > 3` → YES |
| `if (a < b)` | Is a smaller? | `2 < 5` → YES |
| `indexOf(x) != -1` | Is x found? | `"abc".indexOf('a') = 0` → Found |
| `indexOf(x) == -1` | Is x NOT found? | `"abc".indexOf('d') = -1` → Not found |
| `counter < 0` | Is counter negative? | `-1 < 0` → YES |
| `counter == 0` | Is counter zero? | `0 == 0` → YES |

---

## **LOOP PATTERNS**

### **Single Loop**
```java
for (int i = 0; i < arr.length; i++) {
    // Check one element at a time
}
```
**Use for:** Max, Min, Count, Sum

---

### **Double Loop (Nested)**
```java
for (int i = 0; i < arr.length; i++) {
    for (int j = i+1; j < arr.length; j++) {
        // Compare pairs
    }
}
```
**Use for:** Two Sum, Remove Duplicates, Check pairs

---

### **Triple Loop**
```java
for (int i = 0; i < arr.length; i++) {
    for (int j = i+1; j < arr.length; j++) {
        for (int k = j+1; k < arr.length; k++) {
            // Compare triplets
        }
    }
}
```
**Use for:** Three Sum

---

## **VARIABLE TRACKING TIPS**

**For Arrays:**
```
max = arr[0]              // Start with first
If arr[i] > max → max = arr[i]  // Update if bigger
```

**For Strings:**
```
indexOf(char)             // Returns position or -1
If indexOf(char) != -1    // Found!
If indexOf(char) == -1    // Not found
```

**For Counters:**
```
counter++                 // Increase by 1
counter--                 // Decrease by 1
If counter < 0 → ERROR    // Went negative
If counter == 0 → BALANCED // Perfect
```

**For Booleans:**
```
boolean found = false
If condition → found = true
If (!found) → Not found condition
```

---

## **IMPORTANT CONCEPTS EXPLAINED**

### **What is indexOf()?**

indexOf searches for something in a string and returns:
- **Position (0, 1, 2, ...)** if found
- **-1** if NOT found

```
String current = "abc";

current.indexOf('a');  // 'a' is at position 0 → Returns 0
current.indexOf('b');  // 'b' is at position 1 → Returns 1
current.indexOf('d');  // 'd' not in "abc" → Returns -1

IN CODE:
if (current.indexOf('d') != -1) {
    System.out.println("Found!");
} else {
    System.out.println("Not found!");
}

Since indexOf('d') returns -1:
Is -1 != -1? NO → Prints "Not found!"
```

---

### **What is charAt()?**

charAt gets the character at a specific position.

```
String str = "hello";
Position:     01234

str.charAt(0);  // Gets character at position 0 → 'h'
str.charAt(1);  // Gets character at position 1 → 'e'
str.charAt(2);  // Gets character at position 2 → 'l'

WARNING: Position must be within 0 to length-1
str.charAt(5);  // ERROR! "hello" only has positions 0-4
```

---

### **What is length?**

`length` tells you how many items are in something.

```
String str = "hello";
str.length();      // 5 (h, e, l, l, o)

int[] arr = {1, 2, 3};
arr.length;        // 3 (three numbers)
```

**Note:** Strings use `.length()` (with parentheses)
Arrays use `.length` (no parentheses)

---

### **What is indexOf() for Arrays?**

Arrays don't have indexOf(), but strings do:

```
String s = "hello";
s.indexOf('l');    // Works! Returns 2

int[] arr = {1, 2, 3};
arr.indexOf(2);    // ERROR! Arrays don't have indexOf

// To check if array has a value, use loop:
for (int i = 0; i < arr.length; i++) {
    if (arr[i] == 2) {
        System.out.println("Found at position " + i);
    }
}
```

---

### **What is a Boolean?**

A boolean is **true** or **false**.

```
boolean found = false;            // Not found yet
if (arr[i] == target) {
    found = true;                 // Found it!
}

if (found) {
    System.out.println("Got it!");
} else {
    System.out.println("Nope");
}
```

---

### **What is !=?**

`!=` means **NOT EQUAL** (opposite of ==)

```
5 == 5;   // true (they ARE equal)
5 != 5;   // false (they are NOT different)

5 == 3;   // false (they are NOT equal)
5 != 3;   // true (they ARE different)

indexOf('a') == -1;   // true if NOT found
indexOf('a') != -1;   // true if FOUND
```

---

### **What is Integer.MIN_VALUE?**

`Integer.MIN_VALUE` is the **smallest possible integer** in Java.

It's used when finding the **second largest** number:

```
int secondMax = Integer.MIN_VALUE;  // Start with smallest

// Later...
if (arr[i] > secondMax) {
    secondMax = arr[i];             // Update to bigger value
}

// At end, check if we found anything:
if (secondMax == Integer.MIN_VALUE) {
    System.out.println("No second largest found");
} else {
    System.out.println("Second largest: " + secondMax);
}
```

---

### **What is break?**

`break` stops the loop immediately.

```
for (int i = 0; i < 5; i++) {
    if (i == 3) {
        break;                     // Stop loop here
    }
    System.out.println(i);
}

// Prints: 0, 1, 2 (stops before 3 and 4)
```

**vs. continue:**
```
for (int i = 0; i < 5; i++) {
    if (i == 3) {
        continue;                  // Skip this round, continue loop
    }
    System.out.println(i);
}

// Prints: 0, 1, 2, 4 (skips 3, but continues after)
```

---

### **What is return?**

`return` exits the entire method immediately.

```
public static void problem8(String str) {
    if (str.length() == 0) {
        System.out.println("Empty string!");
        return;                    // Exit method here
    }
    
    // This code only runs if string is NOT empty
    System.out.println("String: " + str);
}
```

---

## **QUICK SUMMARY TABLE**

| Concept | Example | Meaning |
|---------|---------|---------|
| **indexOf()** | `"abc".indexOf('b')` | Find position (returns 1 or -1) |
| **charAt()** | `"abc".charAt(0)` | Get character at position |
| **length** | `arr.length` or `str.length()` | How many items/characters? |
| **==** | `5 == 5` | Are they equal? |
| **!=** | `5 != 3` | Are they different? |
| **>** | `7 > 3` | Is first bigger? |
| **<** | `2 < 5` | Is first smaller? |
| **!==-1** | `indexOf() != -1` | Was it found? |
| **===-1** | `indexOf() == -1` | Was it NOT found? |
| **break** | In loop | Stop loop |
| **return** | In method | Exit method |
| **true/false** | boolean value | Yes/No condition |

---

## **PRINT YOUR LOGIC**

Use **Cmd+P (Mac)** or **Ctrl+P (Windows)** to print this file. All logic is here!

Save this for interview prep reference. 📝

**Everything is explained from scratch - share with anyone learning Java!** ✅
