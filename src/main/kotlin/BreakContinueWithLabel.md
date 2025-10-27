**Question:**
Explain `break` with label in Kotlin.

**Answer:**
In Kotlin, you can use **labels** with `break` to exit **outer loops** from within nested loops. Normally, `break` only exits the **nearest loop**, but with a label, you can tell it **exactly which loop to break out of**.

---

### 1. **Syntax of a Label**

A label is just a name followed by `@` placed **before a loop**:

```kotlin
outer@ for (i in 1..3) {  // label named 'outer'
    for (j in 1..3) {
        if (j == 2) break@outer  // breaks the outer loop
        println("i=$i, j=$j")
    }
}
```

### Output:

```
i=1, j=1
```

* When `j == 2`, `break@outer` **immediately exits the outer loop** (`i` loop).
* Without the label, `break` would only exit the **inner `j` loop**.

---

### 2. **Key Points**

* Label syntax: `labelName@ loop { ... }`
* Use `break@labelName` to exit that labeled loop.
* Can also use `continue@labelName` to **skip to the next iteration of the labeled loop**.

---

### 3. **Example with `continue` and label**

```kotlin
outer@ for (i in 1..3) {
    for (j in 1..3) {
        if (j == 2) continue@outer  // skip to next i
        println("i=$i, j=$j")
    }
}
```

**Output:**

```
i=1, j=1
i=2, j=1
i=3, j=1
```

* Here, `continue@outer` skips the rest of the inner loop and moves to the **next iteration of the outer loop**.

---

✅ **Summary:**

* Normal `break` → exits nearest loop.
* `break@label` → exits the loop you labeled, even if it’s outer.
* Very useful in **nested loops**, making the code cleaner than using flags.

---

If you want, I can make a **small diagram showing normal `break` vs `break with label`** in nested loops — it’s very easy to remember visually. Do you want me to do that?
