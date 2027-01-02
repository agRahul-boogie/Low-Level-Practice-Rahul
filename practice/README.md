# Interview practice

Open [index.html](index.html) in a browser. Choose a drill, start the timer, and write or outline your answer. Reveal a hint if you get stuck, then use the rubric to review your response. The page remembers drafts in the current browser when local storage is available.

The first set covers low-level design, system design, Java coding, and behavioral interviews. For the design drills, spend the first minute clarifying requirements and tracing one request before proposing a fix.

## Resume DSA practice on another machine

Check out the `practice/dsa` branch and open the repository with JDK 21 or later.
The [DSA tracker](dsa-tracker.md) lists completed exercises and the remaining
starters. Run an exercise's `main` method from your IDE, or use `javac` and
`java` directly. For example, from the repository root:

```sh
classes_dir=$(mktemp -d)
javac --release 21 -d "$classes_dir" src/main/java/org/learn/dsa/graphs/NumberOfIslands.java
java -cp "$classes_dir" org.learn.dsa.graphs.NumberOfIslands
```

## Run the Java drill

From this `practice` directory with JDK 21 or later:

```sh
./run-java-drill.sh
```

Fill in `ConfirmationDrill.confirmAll` and rerun the checks. The starter compiles and the checks fail until the method is implemented. The runner compiles into a temporary directory, so it works independently of Maven.

## Existing revision material

- [Design pattern examples](../src/main/java/org/learn/design_patterns)
- [System design revision notes](../hld/system-design-revision.md)
