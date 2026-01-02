package com.t24.extensibility;

import java.util.Map;
import java.util.HashMap;
import com.t24.api.T24Context;
import com.t24.api.T24Exception;

/**
 * Example class demonstrating how to use the InfoBasic calling functionality
 * in T24 Java Extensibility for Release R21
 */
public class InfoBasicExample {
    
    public static void main(String[] args) {
        System.out.println("T24 Java Extensibility - InfoBasic Routine Call Example");
        System.out.println("=====================================================");
        
        // Note: This is a conceptual example
        // In a real T24 environment, you would get the context from T24
        try {
            // Simulate a T24 context (in real implementation, this would come from T24)
            T24Context context = null; // Would be provided by T24 in actual use
            
            // Create the InfoBasic caller service
            InfoBasicCaller caller = new InfoBasicCaller(context);
            
            // Example 1: Call InfoBasic routine with parameters
            System.out.println("\nExample 1: Calling InfoBasic routine with parameters");
            Map<String, Object> params = new HashMap<>();
            params.put("CUSTOMER_ID", "CUST001");
            params.put("AMOUNT", "1000.00");
            params.put("CURRENCY", "USD");
            
            Map<String, Object> result1 = caller.callInfoBasicRoutine("CUSTOM.CALC.FEE", params);
            System.out.println("Result: " + result1);
            
            // Example 2: Call InfoBasic routine with string input
            System.out.println("\nExample 2: Calling InfoBasic routine with string input");
            String input = "CUSTOMER_ID=CUST001^AMOUNT=1000.00^CURRENCY=USD";
            String result2 = caller.callInfoBasicRoutineWithString("CUSTOM.VALIDATE.INPUT", input);
            System.out.println("Result: " + result2);
            
            // Example 3: Call InfoBasic routine for record processing
            System.out.println("\nExample 3: Calling InfoBasic routine for record processing");
            Map<String, Object> recordData = new HashMap<>();
            recordData.put("ACCOUNT_NUMBER", "ACC001");
            recordData.put("BALANCE", "5000.00");
            recordData.put("STATUS", "ACTIVE");
            
            Map<String, Object> result3 = caller.callInfoBasicRoutineForRecord(
                "CUSTOM.ACCOUNT.PROCESS", "ACC001", recordData);
            System.out.println("Result: " + result3);
            
        } catch (T24Exception e) {
            System.err.println("Error in InfoBasic call: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("General error: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("\nExample completed.");
    }
    
    /**
     * Example method showing how this would be used within a T24 service
     */
    public void exampleUsageInService(T24Context context) {
        try {
            // Initialize the InfoBasic caller with the T24 context
            InfoBasicCaller caller = new InfoBasicCaller(context);
            
            // Prepare parameters for the InfoBasic routine
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("TRANSACTION_TYPE", "PAYMENT");
            parameters.put("AMOUNT", "1500.00");
            parameters.put("CURRENCY", "EUR");
            
            // Call the InfoBasic routine
            Map<String, Object> result = caller.callInfoBasicRoutine("PAYMENT.VALIDATION", parameters);
            
            // Process the result from the InfoBasic routine
            if (result.containsKey("VALIDATION_RESULT")) {
                String validationResult = result.get("VALIDATION_RESULT").toString();
                System.out.println("Validation result: " + validationResult);
                
                if ("APPROVED".equals(validationResult)) {
                    // Continue with transaction processing
                    System.out.println("Transaction approved, proceeding with processing...");
                } else {
                    // Handle rejection
                    System.out.println("Transaction rejected: " + result.get("REASON"));
                }
            }
            
        } catch (T24Exception e) {
            // Handle T24-specific exceptions
            System.err.println("T24 error: " + e.getMessage());
        }
    }
}