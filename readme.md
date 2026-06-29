# Java 21 Practice Repository

A comprehensive practice repository for learning and mastering Java 21 features.

## 📚 Contents

This repository includes hands-on examples and exercises for all major Java 21 features:

1. **Virtual Threads** - Lightweight threading with Project Loom
2. **Record Patterns** - Enhanced pattern matching for records
3. **Pattern Matching** - Improved pattern matching capabilities
4. **Sequenced Collections** - New collection types for ordered data
5. **String Templates** (Preview) - Simplified string formatting
6. **Structured Concurrency** (Preview) - Better concurrent programming

## 🚀 Getting Started

### Prerequisites
- Java 21 or later
- Maven 3.9.0 or later (or Gradle 8.0+)
- Git

### Build & Run

```bash
# Clone the repository
git clone https://github.com/ADEMCAKMAK/java-21-practice.git
cd java-21-practice

# Build with Maven
mvn clean compile

# Run tests
mvn test

# Run specific examples
mvn exec:java -Dexec.mainClass="com.java21.examples.VirtualThreadsExample"

mvn exec:java -Dexec.mainClass="com.java21.examples.RecordPatternsExample"

mvn exec:java -Dexec.mainClass="com.java21.examples.PatternMatchingExample"

mvn exec:java -Dexec.mainClass="com.java21.examples.SequencedCollectionsExample"

# compile (if your maven compiler plugin requires extra config to pass --enable-preview, ensure pom.xml contains appropriate config)

mvn exec:java -Dexec.mainClass="com.java21.examples.StringTemplatesExample" -Dexec.vmArgs="--enable-preview"