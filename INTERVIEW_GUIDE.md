# TECHNICAL INTERVIEW MASTERCLASS
## 8 Core Concepts Combined

---

## ✅ CONCEPT 1: NESTED LOOPS (Finding Duplicates)

**Time Complexity:** O(n²)  
**When to use:** Finding pairs, duplicates, all combinations

```java
for (int i = 0; i < arr.length; i++) {
    int count = 1;  // ⭐ RESET for each iteration
    
    for (int j = i + 1; j < arr.length; j++) {  // ⭐ Start at i+1
        if (arr[i] == arr[j]) {
            count++;
        }
    }
}
```

**Key Points:**
- `j = i + 1` → Don't check element with itself
- `count = 1` → Element counts as 1 initially
- Reset count INSIDE outer loop (for each element)
- Print condition: `count > 1 && (i==0 || arr[i] != arr[i-1])`

---

## ✅ CONCEPT 2: TWO-POINTER TECHNIQUE (Palindrome, Reverse)

**Time Complexity:** O(n)  
**When to use:** Palindromes, reversal, comparing ends

```java
int left = 0;
int right = arr.length - 1;

while (left < right) {
    if (arr[left] != arr[right]) {
        return false;  // Mismatch found
    }
    left++;
    right--;
}
return true;  // All matched
```

**Key Points:**
- Start from both ends
- Move towards center
- Stop when `left >= right`
- Much faster than nested loops!

---

## ✅ CONCEPT 3: MODULO OPERATOR (%) - FizzBuzz Pattern

**What is it?** `a % b` = remainder when a is divided by b

**Examples:**
```
5 % 3 = 2   (5 ÷ 3 = 1 remainder 2)
10 % 5 = 0  (10 ÷ 5 = 2 remainder 0)
7 % 2 = 1   (7 ÷ 2 = 3 remainder 1)
```

**FizzBuzz Pattern:**
```java
for (int i = 1; i <= 100; i++) {
    // ⭐ CHECK MOST SPECIFIC FIRST!
    if (i % 15 == 0) {      // Both 3 and 5
        System.out.println("FizzBuzz");
    } else if (i % 3 == 0) {  // Only 3
        System.out.println("Fizz");
    } else if (i % 5 == 0) {  // Only 5
        System.out.println("Buzz");
    } else {
        System.out.println(i);
    }
}
```

**Key Points:**
- `a % b == 0` means "divisible by b"
- Order matters! Check specific conditions first
- If you check `i % 3` before `i % 15`, you'll get wrong answer for 15!

---

## ✅ CONCEPT 4: STRING MANIPULATION (Vowels, Frequency)

**Common operations:**

```java
String str = "hello";

// 1. Iterate through characters
for (int i = 0; i < str.length(); i++) {
    char c = str.charAt(i);  // Get character at position i
}

// 2. Check if character is vowel
if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
    count++;
}

// 3. Convert to lowercase
str = str.toLowerCase();

// 4. Compare characters
if (str.charAt(0) == str.charAt(1)) {
    // Same character
}
```

**Key Points:**
- Use `str.charAt(i)` to get character
- Use `str.length()` for string length
- Always convert to lowercase first (for consistency)
- Can use nested loops to count individual characters

---

## ✅ CONCEPT 5: CONDITIONALS (if/else, &&, ||)

**AND (&&): Both must be TRUE**
```
TRUE && TRUE = TRUE ✅
TRUE && FALSE = FALSE ❌
FALSE && FALSE = FALSE ❌
```

**OR (||): At least one must be TRUE**
```
TRUE || FALSE = TRUE ✅   (Short-circuits, doesn't check right)
FALSE || FALSE = FALSE ❌
FALSE || TRUE = TRUE ✅
```

**Short-Circuit Evaluation:**
```java
// LEFT is TRUE → Doesn't check RIGHT
if (true || arr[i] != arr[i-1]) {
    // RIGHT side NEVER executes
    // Prevents arr[-1] error!
}

// LEFT is FALSE → Must check RIGHT
if (false || arr[i] != arr[i-1]) {
    // RIGHT side MUST be checked
}
```

**Key Points:**
- `&&` stops at first FALSE
- `||` stops at first TRUE
- This prevents index out of bounds errors
- Saves computation time

---

## ✅ CONCEPT 6: ARRAY REVERSAL (Two-Pointer)

**Method 1: Using temp variable**
```java
int left = 0, right = arr.length - 1;

while (left < right) {
    int temp = arr[left];
    arr[left] = arr[right];
    arr[right] = temp;
    left++;
    right--;
}
```

**Key Points:**
- Use temporary variable to hold value
- Move both pointers towards center
- Stop when they cross: `left < right`

---

## ✅ CONCEPT 7: FINDING MAX/MIN (Conditionals)

**Find Maximum:**
```java
int max = arr[0];  // Start with first element

for (int i = 1; i < arr.length; i++) {
    if (arr[i] > max) {
        max = arr[i];
    }
}
```

**Find Minimum:**
```java
int min = arr[0];

for (int i = 1; i < arr.length; i++) {
    if (arr[i] < min) {
        min = arr[i];
    }
}
```

**Key Points:**
- Start with first element (avoid out of bounds)
- Loop from index 1 (not 0)
- Use `<` for min, `>` for max
- Time Complexity: O(n)

---

## ✅ CONCEPT 8: TWO SUM (Finding Pairs)

**Problem:** Find two numbers that add up to target

```java
for (int i = 0; i < arr.length; i++) {
    for (int j = i + 1; j < arr.length; j++) {
        if (arr[i] + arr[j] == target) {
            System.out.println(arr[i] + " + " + arr[j] + " = " + target);
        }
    }
}
```

**Key Points:**
- Use nested loops (O(n²))
- `j = i + 1` to avoid checking same pair twice
- Check all combinations

**Better approach (with sorting):**
```java
// Sort first (O(n log n))
Arrays.sort(arr);

int left = 0, right = arr.length - 1;

while (left < right) {
    int sum = arr[left] + arr[right];
    
    if (sum == target) {
        System.out.println(arr[left] + " + " + arr[right] + " = " + target);
        left++;
        right--;
    } else if (sum < target) {
        left++;
    } else {
        right--;
    }
}
```

---

## 🎯 INTERVIEW TIPS & TRICKS

### 1. **VARIABLE SCOPE**
```java
for (int i = 0; i < 5; i++) {
    // i exists here
}
// ❌ i DOES NOT exist here! (Out of scope)
```

### 2. **ALWAYS RESET COUNTERS**
```java
// ❌ WRONG (count never resets)
int count = 0;
for (int i = 0; i < arr.length; i++) {
    if (...) count++;
}

// ✅ CORRECT (count resets each iteration)
for (int i = 0; i < arr.length; i++) {
    int count = 1;  // Reset here
    if (...) count++;
}
```

### 3. **ORDER MATTERS IN IF CONDITIONS**
```java
// ❌ WRONG ORDER
if (i % 3 == 0) { }      // Check specific
else if (i % 15 == 0) { }  // Check general (never reached!)

// ✅ CORRECT ORDER
if (i % 15 == 0) { }     // Check general first
else if (i % 3 == 0) { }  // Then specific
```

### 4. **LOOP BOUNDARY: WHY `i < length` NOT `i <= length`?**
```
Array indices: 0, 1, 2, 3
Length: 4

i < 4 → i goes 0,1,2,3 ✅
i <= 4 → i goes 0,1,2,3,4 → Crash! ❌ (index 4 doesn't exist)
```

### 5. **WHY `j = i + 1` IN NESTED LOOPS?**
```
Avoid comparing element with itself
Avoid checking same pair twice
More efficient

[2, 3, 2]
i=0: j checks positions 1,2 (not 0) ✅
i=1: j checks position 2 (not 0,1) ✅
i=2: j checks nothing (not 0,1,2) ✅
```

### 6. **TIME COMPLEXITY CHEAT SHEET**
```
O(1)     - Instant (direct access)
O(log n) - Binary search
O(n)     - Single loop
O(n²)    - Nested loops (find pairs)
O(n³)    - Triple nested loops
O(n log n) - Sorting (merge sort, quick sort)
O(2^n)   - Exponential (avoid if possible)
```

---

## 📝 INTERVIEW QUESTION PATTERN

**Most interviews ask variations of:**

1. **"Find something in array"** → Use nested loops + conditionals
2. **"Check if palindrome"** → Use two-pointer technique
3. **"Count occurrences"** → Use nested loops + reset counter
4. **"Pattern problems"** → Use modulo operator
5. **"Reverse/rearrange"** → Use two-pointer technique
6. **"String problems"** → Use charAt() + loops

---

## 🔥 FINAL CHECKLIST BEFORE INTERVIEW

- [ ] Understand nested loops (find pairs, duplicates)
- [ ] Master two-pointer technique (palindrome, reverse)
- [ ] Know modulo operator for patterns
- [ ] Remember to reset counters inside loops
- [ ] Check conditions in RIGHT order
- [ ] Avoid off-by-one errors (use `<` not `<=`)
- [ ] Handle string operations (charAt, length)
- [ ] Know time complexity of your solution
- [ ] Test with edge cases (empty, single element, duplicates)
- [ ] Write clean, readable code with comments

---

**Good luck with your interview! 🚀**
