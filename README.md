# ☕ JAVA CORE

> **JAVA DEV JOURNEY STARTED ON 11DEC 2026**
>
> This repository is dedicated strictly to **Core Java** fundamentals, notes, and hands-on practice programs (Spring Boot / full-stack development will be built in separate repositories later).

---

## Day 1 Notes — How Java & IntelliJ IDEA Work (11 Dec 2026)

### 1. How a Java Program Runs (Under the Hood)

```text
src/HelloWorld.java  ──(1. javac Compiler)──▶  out/.../HelloWorld.class  ──(2. JVM)──▶  Console Output
  (Human-readable)                               (Bytecode for JVM)                       (Result)
```

1. **Compile (`javac`):** Converts your `.java` source code into `.class` **bytecode**.
2. **Execute (`java` / JVM):** The Java Virtual Machine reads the `.class` bytecode and runs your program.

---

### 2. IntelliJ IDEA Sidebar — What Every File & Folder Means

| Item in Sidebar | Purpose | Should you edit it? |
|---|---|---|
| **`src/`** *(blue folder)* | **Source Root.** All your `.java` files and packages live here. Always create new classes inside `src/`. | ✅ Yes — write all code here |
| **`out/`** *(brown/orange folder)* | **Compiled Output.** Stores auto-generated `.class` bytecode files created when you run code. Clicking a `.class` file only shows a *decompiled preview* (`Decompiled .class file`). | ❌ Never edit or push to GitHub |
| **`.idea/`** | IntelliJ's internal project configuration (SDK version, run configs, editor state). | ❌ Do not touch |
| **`<project>.iml`** | IntelliJ Module file describing module paths and dependencies. | ❌ Do not touch |
| **`.gitignore`** | Tells Git to ignore auto-generated files (`out/`, `.idea/`, `*.iml`, `*.class`) so only clean source code is pushed to GitHub. | ⚙️ Rarely (keep clean) |
| **`External Libraries`** | Your installed **JDK** (e.g., Java 25) containing built-in classes like `String`, `System`, `Scanner`, `ArrayList`, etc. | 👀 Read-only reference |
| **`Scratches and Consoles`** | Temporary scratchpad files for quick experiments without adding them to your project. | 🧪 Optional |

---

### 3. Key IntelliJ & Java Rules to Remember

1. **Why did `helloworld` appear without `.java` while `Main.java` appeared with `.java`?**
   - Both are `.java` files on disk.
   - When a file contains a single standard `public class ClassName { ... }`, IntelliJ hides `.java` in the sidebar and shows the **Class (`C`)** icon.
   - In **Java 25**, a *compact source file* (just `void main() { ... }` without `class Main { ... }`) has no explicit class declaration, so IntelliJ displays the full filename `Main.java`.
2. **Why does the green ▶ Run button appear on some files and not others?**
   - Java starts execution at the **`main` method** (the entry point).
   - A file without `main` cannot be run directly, and if no other class calls it, IntelliJ labels it `no usages`.
3. **Standard `main` signature rule:**
   - Even though Java 25 allows `void main()`, always write **`public static void main(String[] args)`** so your code works everywhere (Java 17, Java 21, Spring Boot, and coding platforms).
4. **Naming conventions:**
   - **Class names** use `PascalCase` (e.g., `HelloWorld`, not `helloworld`) and **must match the filename** (`HelloWorld.java`).

---

## Java Comments (11 Dec 2026)

Comments are notes we write inside the code for ourselves or other developers. The Java compiler ignores them completely, so they do not affect how the program runs or its speed.

### Types of Comments in Java

1. **Single-line comment (`//`)**
   Used for short notes on one line, or to quickly disable a line of code while testing.
   ```java
   // This line is ignored by Java
   int age = 22; // inline comment after code
   ```
   - IntelliJ shortcut: `Ctrl + /`

2. **Multi-line comment (`/* ... */`)**
   Used when a note takes multiple lines or when commenting out a block of code.
   ```java
   /*
     This whole block
     will be ignored by the compiler.
   */
   ```
   - IntelliJ shortcut: `Ctrl + Shift + /`

3. **Documentation / Javadoc comment (`/** ... */`)**
   Placed right above a class or method to describe what it does. Tools like `javadoc` can turn these into HTML documentation, and IntelliJ shows them when you hover over a method.
   ```java
   /**
    * Adds two numbers and returns the sum.
    */
   ```

### Things to Keep in Mind
- Comments are for explaining **why** something is done, not **what** obvious code does (for example, avoid writing `// increment i` above `i++`).
- You cannot nest `/* ... */` inside another `/* ... */` — it will cause a compile error.

---

## Variables & Primitive Data Types (12 Dec 2026)

Java is a **statically typed** language, which means every variable must have a declared type before you use it.

### The 8 Primitive Data Types
- **Whole numbers:** `byte` (1 byte), `short` (2 bytes), `int` (4 bytes — most common), `long` (8 bytes — add `L` at the end, e.g. `10000000000L`).
- **Decimals:** `float` (4 bytes — add `f`, e.g. `9.5f`), `double` (8 bytes — default for decimals).
- **Character:** `char` (2 bytes, single quotes like `'A'`).
- **Boolean:** `boolean` (`true` or `false`).

`String` is **not** a primitive type — it is a class (reference type) and uses double quotes (`"Surya"`).

---

## Programs in This Repo
- [HelloWorld.java](src/basics/HelloWorld.java) — Basic starter program (entry point, printing, variables, loop, helper method).
- [CommentsDemo.java](src/basics/CommentsDemo.java) — Examples of single-line, multi-line, and Javadoc comments.
- [VariablesAndTypesDemo.java](src/basics/VariablesAndTypesDemo.java) — Examples of variables and all 8 primitive data types.
