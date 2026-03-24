# QUICK REFERENCE CARD - Interview Day

## 10 PROGRAMS AT A GLANCE

| Program | Key Concept | Time | Space | Pattern |
|---------|-------------|------|-------|---------|
| Reverse | String iteration backwards | O(n) | O(n) | For loop: i-- |
| ReverseSentence | Array + string manipulation | O(n) | O(n) | split(), reverse iteration |
| MaxNumder | Linear scan | O(n) | O(1) | Compare & update |
| FizzBuzz | Conditional logic, modulo | O(n) | O(1) | Check general before specific |
| Palindrome | Two-pointer technique | O(n/2) | O(1) | left++, right-- |
| CountVowels | String iteration + counting | O(n) | O(1) | charAt() + comparison |
| FindDuplicates | HashMap counting | O(n) | O(n) | getOrDefault() |
| StringFrequency | HashMap with Strings | O(n) | O(n) | Same as FindDuplicates |
| TwoSum | HashMap lookup | O(n) | O(n) | containsKey() before put() |
| BubbleSort | Nested loops, swapping | O(n²) | O(1) | Compare neighbors, swap |

---

## CRITICAL CODE SNIPPETS

### String Reversal
```java
String result = "";
for (int i = str.length() - 1; i >= 0; i--) {
    result += str.charAt(i);
}
```

### HashMap Count & Check
```java
HashMap<Integer, Integer> map = new HashMap<>();
for (int num : arr) {
    map.put(num, map.getOrDefault(num, 0) + 1);
}
for (int key : map.keySet()) {
    if (map.get(key) > 1) {
        System.out.println(key + " appears " + map.get(key) + " times");
    }
}
```

### Two-Pointer (Palindrome)
```java
int left = 0, right = str.length() - 1;
while (left < right) {
    if (str.charAt(left) != str.charAt(right)) return false;
    left++;
    right--;
}
return true;
```

### HashMap Lookup (TwoSum)
```java
HashMap<Integer, Integer> map = new HashMap<>();
for (int num : arr) {
    int complement = target - num;
    if (map.containsKey(complement)) {
        System.out.println("Found: " + complement + " + " + num);
        return;
    }
    map.put(num, index);
}
```

### Nested Loop (BubbleSort)
```java
for (int i = 0; i < n - 1; i++) {
    for (int j = 0; j < n - i - 1; j++) {
        if (arr[j] > arr[j + 1]) {
            int temp = arr[j];
            arr[j] = arr[j + 1];
            arr[j + 1] = temp;
        }
    }
}
```

---

## EDGE CASES TO TEST

```java
// Empty or null
findMax(null)           // Handle gracefully
reverseString("")       // Return ""
isPalindrome("")        // Return true

// Single element
isPalindrome("a")       // Return true
findMax(new int[]{5})   // Return 5
twoSum([1], 5)          // No pair

// All same
findDuplicates([5,5,5]) // Print 5 appears 3 times
isPalindrome("aaaa")    // Return true

// Large numbers
findMax([Integer.MAX_VALUE, 1, 2])  // Return Integer.MAX_VALUE
twoSum([Integer.MAX_VALUE, 1], 0)   // May overflow!
```

---

## WHAT TO SAY IN INTERVIEW

### When Starting
> "Let me start by understanding the requirements... So I need to [repeat problem]. I'll use [approach] which gives me O(?) time and O(?) space."

### When Stuck
> "I know the approach — I would use [data structure/technique]. Let me trace through the logic first before coding."

### When Explaining HashMap
> "HashMap is perfect because I need to check if a value exists. The O(1) lookup is better than searching an array which would be O(n)."

### When Explaining Palindrome
> "I use the two-pointer technique — starting from opposite ends and moving towards center. If any pair doesn't match, it's not a palindrome."

### After Writing
> "Let me trace through with an example: [give input]. Now running the code... [trace through logic]. The output would be [result]."

---

## COMPILE & RUN (One-Liners)

```bash
# Compile and run Reverse
cd ~/demo && mvn clean compile && mvn exec:java -Dexec.mainClass="com.example.Reverse"

# Compile and run FizzBuzz
cd ~/demo && mvn exec:java -Dexec.mainClass="com.example.FizzBuzz" | head -20

# Compile and run TwoSum
cd ~/demo && mvn exec:java -Dexec.mainClass="com.example.TwoSum"

# Run all tests quickly
cd ~/demo && mvn clean compile && for class in Reverse ReverseSentence MaxNumder FizzBuzz Palindrome CountVowels FindDuplicates StringFrequency TwoSum BubbleSort; do echo "=== $class ===" && mvn exec:java -Dexec.mainClass="com.example.$class" -q; done
```

---

## TIME MANAGEMENT IN INTERVIEW (90 minutes)

```
0:00 - 0:05 → Clarify problem, state approach
0:05 - 0:15 → Code solution
0:15 - 0:25 → Test with examples
0:25 - 0:30 → Optimize or handle edge cases
0:30 - 0:40 → Q&A / Buffer time

Then either:
- Move to next problem, OR
- Deep dive into follow-ups (error handling, scalability)
```

---

## CONFIDENCE BOOSTERS

✓ **You know these concepts cold**
✓ **You've written these from memory multiple times**
✓ **You can explain WHY each approach matters**
✓ **You understand trade-offs (HashMap space vs speed)**
✓ **You can handle edge cases**

**You are ready.** 💪

---

## Last Minute Checklist (Day Before Interview)

- [ ] Read HashMap concepts section of MASTERY_GUIDE.md
- [ ] Write TwoSum.java from memory (most important)
- [ ] Write Palindrome.java from memory (two-pointer is critical)
- [ ] Trace through FizzBuzz logic for 1-30
- [ ] Verify all 10 programs compile and run
- [ ] Sleep well 😴

---

**Interview Day Quote:**
> "I don't need to be perfect. I need to show I can think, code cleanly, and handle problems systematically. The interviewer wants to see my process."

Good luck! 🚀
