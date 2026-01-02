# T24 Java Extensibility Implementation Guide: Calling InfoBasic Routines in Release R21

## Overview

This document provides a comprehensive guide on implementing Java extensibility in T24 Release R21 to call InfoBasic routines and receive their output. This approach allows you to leverage existing InfoBasic business logic from Java-based extensions.

## Architecture

The solution follows a layered architecture:

1. **InfoBasicService**: Implements T24's `ExtensibleService` interface
2. **InfoBasicCaller**: Business logic layer that handles the calling of InfoBasic routines
3. **T24InfoBasicAPI**: Low-level API wrapper for T24 system interactions
4. **Configuration Layer**: XML configuration for registering services

## Implementation Steps

### Step 1: Create the API Layer

The `T24InfoBasicAPI` class provides the interface to communicate with the T24 system for calling InfoBasic routines:

```java
public class T24InfoBasicAPI {
    // Handles the actual communication with T24 system
    // Executes InfoBasic routines and returns results
}
```

### Step 2: Create the Business Logic Layer

The `InfoBasicCaller` class provides methods for different types of InfoBasic calls:

```java
public class InfoBasicCaller {
    // Provides methods to call InfoBasic routines with different parameter types
    public Map<String, Object> callInfoBasicRoutine(String routineName, Map<String, Object> parameters)
    public String callInfoBasicRoutineWithString(String routineName, String inputString)
    public Map<String, Object> callInfoBasicRoutineForRecord(String routineName, String recordId, Map<String, Object> recordData)
}
```

### Step 3: Implement the Service Interface

The `InfoBasicService` implements T24's `ExtensibleService`:

```java
public class InfoBasicService implements ExtensibleService {
    @Override
    public void initialize(T24Context context) { ... }
    
    @Override
    public ServiceResponse execute(ServiceRequest request) { ... }
}
```

### Step 4: Configure the Service

Register the service in the configuration file:

```xml
<service>
    <name>InfoBasicService</name>
    <class>com.t24.extensibility.InfoBasicService</class>
</service>
```

## How to Call InfoBasic Routines

### Method 1: Using Service Request

```java
// From a transaction or service
ServiceRequest request = new ServiceRequest();
request.setParameter("ROUTINE_NAME", "YOUR.INFOBASIC.ROUTINE");
request.setParameter("PARAM1", "value1");
request.setParameter("PARAM2", "value2");

ServiceResponse response = infoBasicService.execute(request);
Map<String, Object> result = (Map<String, Object>) response.getData();
```

### Method 2: Direct Call from Java Code

```java
// Direct call from Java code
InfoBasicCaller caller = new InfoBasicCaller(context);

Map<String, Object> params = new HashMap<>();
params.put("CUSTOMER_ID", "CUST001");
params.put("AMOUNT", "1000.00");

Map<String, Object> result = caller.callInfoBasicRoutine("CUSTOM.VALIDATION", params);
```

## Handling Different Types of InfoBasic Routines

### 1. Parameter-Based Routines

For InfoBasic routines that accept multiple parameters:

```java
Map<String, Object> parameters = new HashMap<>();
parameters.put("ACCOUNT_NUMBER", accountNumber);
parameters.put("AMOUNT", amount);
parameters.put("CURRENCY", currency);

Map<String, Object> result = caller.callInfoBasicRoutine("ACCOUNT.VALIDATION", parameters);
```

### 2. String-Based Routines

For InfoBasic routines that accept a single string input:

```java
String input = "ACCOUNT=" + accountNumber + "^AMOUNT=" + amount + "^CURRENCY=" + currency;
String result = caller.callInfoBasicRoutineWithString("SINGLE.LINE.VALIDATION", input);
```

### 3. Record-Based Routines

For InfoBasic routines that operate on record data:

```java
Map<String, Object> recordData = new HashMap<>();
recordData.put("ACCOUNT_NUMBER", accountNumber);
recordData.put("BALANCE", balance);
recordData.put("STATUS", status);

Map<String, Object> result = caller.callInfoBasicRoutineForRecord(
    "ACCOUNT.PROCESSING", accountId, recordData);
```

## Configuration Options

### Service Properties

The service can be configured with various properties:

```xml
<properties>
    <property>
        <name>maxExecutionTime</name>
        <value>30000</value> <!-- 30 seconds -->
    </property>
    <property>
        <name>connectionTimeout</name>
        <value>10000</value> <!-- 10 seconds -->
    </property>
</properties>
```

### Transaction Extensions

To call InfoBasic routines from specific transactions:

```xml
<transaction-extension>
    <transaction-id>CUSTOMER.CREATE</transaction-id>
    <service-ref>InfoBasicService</service-ref>
    <method>execute</method>
</transaction-extension>
```

### Record Extensions

To call InfoBasic routines during record processing:

```xml
<record-extension>
    <record-type>CUSTOMER</record-type>
    <service-ref>InfoBasicService</service-ref>
    <method>callForRecord</method>
    <events>
        <event>CREATE</event>
        <event>UPDATE</event>
    </events>
</record-extension>
```

## Best Practices

1. **Error Handling**: Always wrap InfoBasic calls in try-catch blocks to handle potential T24 exceptions.

2. **Performance**: Cache InfoBasic routine results when appropriate to avoid repeated calls.

3. **Security**: Validate all input parameters before passing them to InfoBasic routines.

4. **Logging**: Implement proper logging to track InfoBasic routine calls and their results.

5. **Testing**: Thoroughly test InfoBasic routines called from Java to ensure they behave as expected.

## Deployment Considerations

1. **Classpath**: Ensure the JAR file is in T24's classpath.

2. **Dependencies**: Include all required dependencies in the deployment package.

3. **Permissions**: Ensure the Java code has necessary permissions to execute InfoBasic routines.

4. **Version Compatibility**: Verify compatibility with your specific T24 Release R21 version.

## Troubleshooting

### Common Issues

1. **ClassNotFoundException**: Make sure all T24 API classes are available in the classpath.

2. **Permission Issues**: Verify that the service has permissions to execute the InfoBasic routines.

3. **Timeout Issues**: Increase timeout values if InfoBasic routines take longer to execute.

4. **Parameter Format**: Ensure parameters are formatted correctly for the target InfoBasic routine.

### Debugging Tips

1. Enable detailed logging to track the flow of execution.

2. Test InfoBasic routines independently before calling them from Java.

3. Use T24's debugging tools to trace the execution of InfoBasic routines.

## Conclusion

This Java extensibility solution provides a robust framework for calling InfoBasic routines from T24 Release R21. By following this guide, you can seamlessly integrate existing InfoBasic business logic with new Java-based functionality, leveraging the strengths of both technologies.