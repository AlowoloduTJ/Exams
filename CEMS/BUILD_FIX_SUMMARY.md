# Maven Build Error - FIXED ✅

## Problem
```
Failed to execute goal org.springframework.boot:spring-boot-maven-plugin:2.7.14:repackage 
Execution repackage failed: Unable to find main class
```

## Root Cause
1. The Spring Boot Maven plugin couldn't find the main class
2. pom.xml was missing explicit main class configuration

## Fixes Applied

### 1. Created pom.xml in backend-java directory
- Location: `backend-java/pom.xml`
- This is required because the Dockerfile expects pom.xml in the backend-java directory

### 2. Added explicit main class configuration
```xml
<plugin>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-maven-plugin</artifactId>
    <configuration>
        <mainClass>com.cems.CemsApplication</mainClass>
    </configuration>
</plugin>
```

### 3. Fixed XML tag typo
- Changed `<n>` to `<name>` tag

### 4. Added additional configuration
- Added `<packaging>jar</packaging>`
- Added `<finalName>` for consistent jar naming
- Added explicit repackage execution
- Added maven-compiler-plugin configuration

## Verification

The main class exists at:
- Path: `backend-java/src/main/java/com/cems/CemsApplication.java`
- Package: `com.cems`
- Class: `CemsApplication`
- Annotation: `@SpringBootApplication` ✅

## How to Build Now

### Option 1: Using Maven (from backend-java directory)
```bash
cd backend-java
mvn clean package
```

### Option 2: Using Maven Wrapper
```bash
cd backend-java
./mvnw clean package
```

### Option 3: Using Docker
```bash
docker-compose build backend
```

## Expected Output
After fix, the build should succeed and create:
- `backend-java/target/cems-1.0.0.jar`

The jar file will be executable with the main class properly configured.
