# LeetCode Journal

Preparing for Java Full Stack interview. Tracking problems solved, mistakes made, and lessons learned.

**Goal:** NeetCode 150 problems with easy problems first then medium then hard.

---

## Progress

- [x] Arrays & Hashing (3/3 easy)
- [x] Two Pointers (1/1 easy)
- [ ] Sliding Window (0/1 easy)
- [ ] Stack (0/1 easy)
- [ ] Binary Search (0/1 easy)
- [ ] Linked List (0/3 easy)
- [ ] Trees (0/8 easy)
- [ ] 1-D DP (0/2 easy)
- [ ] Bit Manipulation (0/5 easy)

**Total: 4/28**

---

## Day 1

### Problems solved

- **[LC 1] Two Sum** — HashMap approach
- **[LC 217] Contains Duplicate** — First attempted with HashMap
- **[LC 66] Plus One** — Array traversal from the end

### Lessons

**1. Two Sum: HashMap stores value → index, not index → value**

The key insight is the "complement" idea: for each number, check if `target - current` has been seen before. Mental model: walking through a grocery store aisle, checking a notebook for the paired price.

**Critical detail:** Check for complement BEFORE putting current number in map. Otherwise, edge cases like `[3, 3], target = 6` would match a number with itself.

**2. Java array iteration idioms**

- Use `for (int i = 0; i < arr.length; i++)` when index is needed.
- Use `for (int x : arr)` when only value is needed.
- `i < arr.length` is preferred over `i <= arr.length - 1`.

**3. Plus One: "Only carry when current digit is 9"**

Instead of maintaining a `carry` variable, the cleaner approach: iterate from the end, if digit < 9, increment and return; otherwise, set to 0 and continue. If loop completes, all digits were 9 → create a new array of length + 1 with leading 1.

Leverages Java's default zero initialization for `new int[n]`.

---

## Day 2

### Problems revised

- **[LC 1] Two Sum** — Rewrote from scratch, AC on first
- **[LC 217] Contains Duplicate** — Rewrote using HashSet
- **[LC 66] Plus One** — Rewrote from scratch, AC on first

### Problems solved

- **[LC 242] Valid Anagram** — Both HashMap and int[26] versions
- **[LC 125] Valid Palindrome** — Two pointers with non-alphanumeric skipping

### Lessons

**1. HashMap vs HashSet: match the tool to the need**

- `HashMap<K, V>`: use when you need to retrieve a value for a key (e.g., Two Sum needs the index).
- `HashSet<E>`: use when you only care about existence (e.g., Contains Duplicate).

Initially wrote Contains Duplicate with HashMap out of habit. Halfway through, questioned "do I actually use the value?" — answer was no. 

**2. Character frequency counting pattern**

Two implementations for Valid Anagram:

**int[26] version** (optimized, when input is guaranteed lowercase letters):
```java
int[] count = new int[26];
count[c - 'a']++;
```

Key technique: `c - 'a'` converts a character to a 0-25 index. Faster than HashMap because it avoids hashing and object overhead.

**Interview strategy:** Write HashMap first to show general understanding, then mention "if input is guaranteed to be lowercase letters, we can optimize to `int[26]`."

**3. Java array comparison: `==` doesn't work**

`new int[26] == new int[26]` compares references, not contents. Always returns false for distinct arrays.

Use `Arrays.equals(a, b)` to compare contents.

Trade-off: `Arrays.equals` doesn't short-circuit on the first non-zero element, so an explicit loop can return earlier for the "not anagram" case. For a 26-element array, the performance difference is negligible.

**4. `getOrDefault()` is the standard way to count with HashMap**

Instead of `if (map.containsKey(k)) map.put(k, map.get(k) + 1) else map.put(k, 1)`:
```java
map.put(k, map.getOrDefault(k, 0) + 1);
```

Cleaner, and less error-prone. Remember this for all frequency-counting problems.

**5. Two pointers: use `left` / `right`, not `i` / `j`**

**Bug I made:** in Valid Palindrome, wrote `s.charAt(i) != s.charAt(i)` — comparing a character with itself. The condition is always false, so the function silently returns true for all inputs. LeetCode judges happened to pass on cases where the answer really was true, masking the bug.

**Lesson:** When using two pointers, variable names `i` and `j` are too visually similar and prone to typos. Use `left` / `right` or `slow` / `fast` for readability and error prevention.

**6. Defensive testing before submitting**

New habit: after writing the code, manually trace through one input that should fail (e.g., "race a car" for Valid Palindrome, expecting false). This catches bugs that LeetCode's default test cases might miss.

**7. `String` is immutable in Java**

`s.toLowerCase()` returns a new string; the original is unchanged. Must reassign:
```java
s = s.toLowerCase();  // correct
s.toLowerCase();      // has no effect
```

Related interview topic: "Why is String immutable in Java?" — security, thread safety, hashcode caching, string pool optimization.

**8. Character utility methods**

- `Character.isLetterOrDigit(c)` — alphanumeric check
- `Character.toLowerCase(c)` — single character to lowercase
- `Character.isDigit(c)`, `Character.isLetter(c)`, `Character.isWhitespace(c)`

Pattern: `Character.isXxx()` for checks, `Character.toXxx()` for conversions.

