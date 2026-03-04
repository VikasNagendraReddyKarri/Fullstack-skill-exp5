# Spring Dependency Injection Example - Student and Certification

This project demonstrates Spring Framework's **Dependency Injection (DI)** using `@Component` and `@Autowired` annotations.

## Project Overview

This application manages **Student** and **Certification** objects and demonstrates three different types of dependency injection:

1. **Field Injection** - Inject via field
2. **Constructor Injection** - Inject via constructor (RECOMMENDED)
3. **Setter Injection** - Inject via setter method

## Project Structure

```
SpringStudentCertification/
├── pom.xml
├── src/main/java/com/college
│   ├── Certification.java                  # @Component bean
│   ├── StudentFieldInjection.java         # Field injection example
│   ├── StudentConstructorInjection.java   # Constructor injection example
│   ├── StudentSetterInjection.java        # Setter injection example
│   ├── AppConfig.java                     # Java-based configuration
│   ├── MainAppXMLConfig.java             # Main class using XML config
│   └── MainAppJavaConfig.java            # Main class using Java config
├── src/main/resources
│   └── applicationContext.xml             # Spring XML configuration
└── README.md
```

## Key Concepts

### @Component
- Marks a class as a Spring-managed bean
- Spring automatically detects and registers it in the IoC container
- Used on both `Certification` and `Student*` classes

### @Autowired
- Tells Spring to automatically inject dependencies
- Works with `@Component` classes
- Can be applied to:
  - **Fields** (Field Injection)
  - **Constructors** (Constructor Injection)
  - **Setter Methods** (Setter Injection)

### Spring IoC Container
- Manages beans and their dependencies
- Automatically creates and injects objects
- Eliminates manual object creation

## Configuration Methods

### 1. XML Configuration (applicationContext.xml)
```xml
<context:component-scan base-package="com.college"/>
```
- Spring scans the package and auto-detects `@Component` classes
- More explicit but verbose

### 2. Java Configuration (AppConfig.java)
```java
@Configuration
@ComponentScan(basePackages = "com.college")
public class AppConfig { }
```
- Modern approach
- Type-safe and more flexible
- Preferred in modern Spring applications

## Dependency Injection Methods

### Method 1: Field Injection
```java
@Component
public class StudentFieldInjection {
    @Autowired
    private Certification certification;
}
```
**Pros:** Simple and concise  
**Cons:** Hard to test, less flexible

---

### Method 2: Constructor Injection (RECOMMENDED ⭐)
```java
@Component
public class StudentConstructorInjection {
    private Certification certification;
    
    @Autowired
    public StudentConstructorInjection(Certification certification) {
        this.certification = certification;
    }
}
```
**Pros:** 
- Explicit and clear dependencies
- Immutable dependencies
- Easy to test
- Better for required dependencies

**Cons:** More verbose

---

### Method 3: Setter Injection
```java
@Component
public class StudentSetterInjection {
    private Certification certification;
    
    @Autowired
    public void setCertification(Certification certification) {
        this.certification = certification;
    }
}
```
**Pros:** Flexible, optional dependencies  
**Cons:** Mutable dependencies, harder to test

## Maven Dependencies

The `pom.xml` includes:
- `spring-context` - Spring Context and DI
- `spring-core` - Core Spring utilities
- `spring-beans` - Bean management

## How to Run

### Prerequisites
- Java 11 or higher
- Maven 3.6+
- Spring 5.3.30

### Step 1: Build the Project
```bash
mvn clean compile
```

### Step 2: Run with XML Configuration
```bash
mvn exec:java -Dexec.mainClass="com.college.MainAppXMLConfig"
```

### Step 3: Run with Java Configuration
```bash
mvn exec:java -Dexec.mainClass="com.college.MainAppJavaConfig"
```

## Expected Output

Both main classes will produce the same output:

```
=====================================
Spring IoC Container - [Configuration Type]
=====================================

Spring Container loaded successfully!

===== FIELD INJECTION =====
Student ID: 101
Name: Rahul
Gender: Male

Certification Details:
Certification ID: 501
Certification Name: Java Programming
Completion Date: 2025-03-10

===== CONSTRUCTOR INJECTION =====
Student ID: 102
Name: Priya
Gender: Female

Certification Details:
Certification ID: 501
Certification Name: Java Programming
Completion Date: 2025-03-10

===== SETTER INJECTION =====
Student ID: 103
Name: Arjun
Gender: Male

Certification Details:
Certification ID: 501
Certification Name: Java Programming
Completion Date: 2025-03-10

=====================================
```

## Key Learnings

✅ **@Component** - Spring's auto-detection  
✅ **@Autowired** - Automatic dependency injection  
✅ **Dependency Injection** - Loose coupling, easy testing  
✅ **Spring IoC Container** - Manages object lifecycle  
✅ **Component Scanning** - Auto-detects beans  
✅ **Annotation-based Configuration** - Modern Spring approach  
✅ **Three Injection Methods** - Field, Constructor, Setter  
✅ **XML vs Java Configuration** - Both approaches demonstrated  

## Best Practices

1. **Prefer Constructor Injection** - Makes dependencies explicit and improves testability
2. **Use @Component for Simple Beans** - Good for straightforward dependencies
3. **Leverage Component Scanning** - Reduces boilerplate configuration
4. **Use Java Configuration** - More modern and type-safe than XML
5. **Keep Beans Immutable** - Use constructor injection for required dependencies

---

**Author**: Spring IoC Container Example  
**Version**: 1.0  
**Framework**: Spring Framework 5.3.30
