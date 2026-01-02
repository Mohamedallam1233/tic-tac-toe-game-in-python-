# T24 Java Extensibility for InfoBasic Routine Calls (Release R21)

This project provides a Java extensibility framework to call InfoBasic routines from T24 Release R21 and receive their output.

## Overview

The solution consists of:

1. **InfoBasicService**: The main extensibility service that implements T24's ExtensibleService interface
2. **InfoBasicCaller**: A utility class to call InfoBasic routines
3. **T24InfoBasicAPI**: An API wrapper for interfacing with T24's internal systems

## Components

### InfoBasicService
- Implements `ExtensibleService` interface
- Provides methods to call InfoBasic routines with different parameter types
- Handles service initialization and request processing

### InfoBasicCaller
- Provides methods for different types of InfoBasic routine calls:
  - `callInfoBasicRoutine()`: Call with Map parameters
  - `callInfoBasicRoutineWithString()`: Call with string input
  - `callInfoBasicRoutineForRecord()`: Call for record processing

### T24InfoBasicAPI
- Core API layer for communicating with T24 system
- Handles the actual execution of InfoBasic routines

## Configuration

The service is configured via `config/t24-extensibility-config.xml`:

```xml
<service>
    <name>InfoBasicService</name>
    <class>com.t24.extensibility.InfoBasicService</class>
</service>
```

## Usage Examples

### Calling from a Transaction
To call an InfoBasic routine from a T24 transaction, configure the extension in the configuration file:

```xml
<transaction-extension>
    <transaction-id>YOUR.TRANSACTION.ID</transaction-id>
    <service-ref>InfoBasicService</service-ref>
    <method>execute</method>
</transaction-extension>
```

Then pass parameters in the request:
- `ROUTINE_NAME`: Name of the InfoBasic routine to call
- Additional parameters as needed by the routine

### Processing Records
To call an InfoBasic routine during record processing:

```xml
<record-extension>
    <record-type>CUSTOMER</record-type>
    <service-ref>InfoBasicService</service-ref>
    <method>callForRecord</method>
</record-extension>
```

## Building the Project

This is a Maven project. To build:

```bash
mvn clean package
```

The resulting JAR file can be deployed to your T24 R21 environment.

## Important Notes for T24 R21

- The actual T24 API classes (like `T24Context`, `T24Connection`, etc.) are conceptual
- In a real implementation, you would use the actual T24 Java API classes provided with your T24 installation
- The JAR file needs to be placed in T24's classpath
- Make sure all dependencies are available in the T24 runtime environment

## Deployment

1. Build the project: `mvn clean package`
2. Copy the JAR file to T24's lib directory
3. Configure the service in your T24 system using the configuration file
4. Restart T24 to load the new extensibility service