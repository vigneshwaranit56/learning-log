# DSA (Java 21 · Gradle · Spring Boot)

One package per pattern, one class per problem, one test per class.

```
src/main/java/com/vigneshwaran/dsa/
├── DsaApplication.java
└── slidingwindow/LongestSubstringWithoutRepeating.java
src/test/java/com/vigneshwaran/dsa/
└── slidingwindow/LongestSubstringWithoutRepeatingTest.java
```

## Run
```bash
cd dsa
./gradlew test          # run all tests
./gradlew test --tests '*slidingwindow*'   # one pattern
```
Needs JDK 21 installed. The wrapper downloads Gradle on first run.

## Adding a problem
1. Create `src/main/java/com/vigneshwaran/dsa/<pattern>/<ProblemName>.java`
2. Create the matching test in `src/test/java/...`
3. `./gradlew test`, then log it as ✅ or 🔁 in `logs/`
