## Day 3

### Problems solved

- **[LC 242] Valid Anagram** — Rewrote from memory, HashMap version
- **[LC 121] Best Time to Buy and Sell Stock** — First real AC (had struggled with this on Day 1)

### Lessons

**1. Answer only what's asked**

While writing the stock solution, I initially thought about tracking *which day* to buy and *which day* to sell. Halfway through, I realized: the problem only asks for the maximum profit — not the indices. All the day-tracking was unnecessary state.

**Principle:** before adding any variable, ask "does the output actually depend on this?" If not, drop it. This is the same principle behind choosing `HashSet` over `HashMap` in Contains Duplicate — don't store what you don't use.

**2. Greedy vs DP for stock problems**

My first instinct on LC 121 was to think in DP terms: two states per day (holding / not holding), transitions between them. That works, but it's overkill for the "buy once, sell once" version.

**Greedy insight:** if I'm selling on day j, the best buy day is simply the historical minimum before j. So I only need two variables:
- `minPrice`: lowest price seen so far
- `maxProfit`: best profit achievable so far

One pass, O(n) time, O(1) space.

**When to use each:**
- **Greedy**: when a local optimal choice provably leads to the global optimum
- **DP**: when you need to track multiple states across time (e.g., LC 122+ variants with multiple transactions, cooldowns, fees)

**3. Two mutually exclusive conditions → use if-else if**

Initial version used two separate `if` blocks. Cleaner version uses `if-else if` because updating `minPrice` and updating `maxProfit` cannot both happen in the same iteration — if today is a new low, selling today would be a loss, so `maxProfit` won't update anyway.

```java
if (price < minPrice) {
    minPrice = price;
} else if (price - minPrice > maxProfit) {
    maxProfit = price - minPrice;
}
```

Making mutual exclusivity explicit signals that I've reasoned about the state transitions, not just written code that happens to work.

**4. Defensive initialization: `Integer.MAX_VALUE`**

Using `int minPrice = prices[0]` works when `prices` is guaranteed non-empty. But `int minPrice = Integer.MAX_VALUE` is more defensive — it handles the empty array case gracefully (loop doesn't execute, returns 0).

For LeetCode where input constraints are given, `prices[0]` is fine. For interviews or production, prefer the defensive version.

**5. HashMap traversal: pick the view you actually need**

- `map.keySet()` — when you need keys
- `map.values()` — when you only need values (avoids extra `.get()` calls and NPE risk)
- `map.entrySet()` — when you need both

For Valid Anagram's final check, `values()` is the right choice because I only care whether any count is non-zero.

**6. `map.get(key)` can return `null` → autoboxing NPE**

`count.get(c) != 0` looks harmless but is dangerous: `get()` returns `Integer` (boxed), and if the key isn't in the map, `null != 0` triggers autounboxing on `null` → `NullPointerException`.

Safer patterns:
- `count.getOrDefault(c, 0) != 0` — treats missing key as 0
- Iterate `values()` directly instead of `get()`-ing by key

Related interview topic: autoboxing/unboxing, `Integer` cache (-128 to 127), why `Integer a = 200; Integer b = 200; a == b` is `false`.

**7. Repetition works — the "unfamiliar" problem became a first-try AC**

On Day 1, LC 121 felt foreign even though I'd solved it before. Today, after building up pattern recognition through the hashmap and two-pointer problems, it became a clean one-pass solution I derived myself.

The gap wasn't intelligence — it was that pattern recognition needs repeated exposure. Every problem that feels "chaotic" now will feel obvious after 3-5 problems of the same pattern.

---

## Patterns Learned So Far

| Pattern | Example Problems | Data Structure / Technique |
|---------|------------------|----------------------------|
| Complement lookup | Two Sum | HashMap (value → index) |
| Existence check / dedup | Contains Duplicate | HashSet |
| Frequency counting | Valid Anagram | HashMap or int[26] |
| Two pointers converging | Valid Palindrome | Two indices from both ends |
| Single pass + running state | Plus One, **Best Time to Buy and Sell Stock** | Track min/max/current with variables |

---

## Habits Reinforced

- **Question every variable**: "does the answer depend on this?"
- **Prefer defensive initialization** (`MAX_VALUE` over `arr[0]`)
- **Match traversal to intent** (`values()` vs `keySet()`)
- **Make state transitions explicit** (`if-else if` when conditions are exclusive)

---

## Reflection

Started late today — spent time in another conversation reflecting on why I'm pursuing SDE and getting excited about an AI project idea. Not "wasted" time: strategic clarity about *why* I'm grinding LeetCode makes the tactical work more sustainable. The 3-month journey needs both.

Also noticed that recall felt harder today than yesterday. This is expected — desirable difficulty. The moments I struggle to remember are exactly the moments long-term memory is being built. Fluent recall on the first try means it's still in short-term memory.

Measurement: don't compare today vs yesterday. Compare this week vs last week.

---

## Tomorrow's Plan

1. Rewrite from memory: Best Time to Buy and Sell Stock (today's win, lock it in)
2. Optional light review: any problem that felt shaky
3. New problem: **[LC 20] Valid Parentheses** — Stack category, one of the most-asked easy problems in ICC interviews