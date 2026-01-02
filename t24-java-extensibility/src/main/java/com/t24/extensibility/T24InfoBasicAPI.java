package com.t24.extensibility;

import java.util.Map;
import java.util.HashMap;
import com.t24.api.T24Context;
import com.t24.api.T24Exception;
import com.t24.api.T24Connection;
import com.t24.api.T24Record;

/**
 * API class to interface with T24 InfoBasic routines in Release R21
 */
public class T24InfoBasicAPI {
    
    private T24Context context;
    private T24Connection connection;
    
    public T24InfoBasicAPI(T24Context context) throws T24Exception {
        this.context = context;
        this.connection = context.getConnection();
    }
    
    /**
     * Executes an InfoBasic routine directly
     * @param routineName The name of the InfoBasic routine to execute
     * @param parameters Parameters to pass to the routine
     * @return The result from the InfoBasic routine
     * @throws T24Exception
     */
    public Object executeInfoBasicRoutine(String routineName, Map<String, Object> parameters) throws T24Exception {
        try {
            // In T24 R21, this would typically involve:
            // 1. Creating a temporary record or using a specific transaction
            // 2. Calling the InfoBasic routine through the T24 API
            
            // For demonstration, this shows how you might structure the call
            // Actual implementation would depend on your specific T24 setup
            
            // Create a record to pass parameters
            T24Record record = new T24Record(connection, routineName);
            
            // Set parameters in the record
            for (Map.Entry<String, Object> entry : parameters.entrySet()) {
                record.setField(entry.getKey(), entry.getValue().toString());
            }
            
            // Execute the InfoBasic routine
            // This is a conceptual implementation - actual T24 API calls would differ
            Object result = callRoutineInternal(routineName, record);
            
            return result;
            
        } catch (Exception e) {
            throw new T24Exception("Error executing InfoBasic routine: " + e.getMessage(), e);
        }
    }
    
    /**
     * Executes an InfoBasic routine that expects and returns string data
     * @param routineName The name of the InfoBasic routine to execute
     * @param inputString Input string for the routine
     * @return Output string from the routine
     * @throws T24Exception
     */
    public String executeInfoBasicRoutineWithString(String routineName, String inputString) throws T24Exception {
        try {
            // In T24 R21, this might involve calling a specific service transaction
            // that acts as a wrapper for the InfoBasic routine
            
            // Create a parameter map with the input string
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("INPUT", inputString);
            parameters.put("ROUTINE_NAME", routineName);
            
            // Execute the routine
            Object result = executeInfoBasicRoutine("SYS.INFOBASIC.CALLER", parameters);
            
            if (result != null) {
                return result.toString();
            } else {
                return "";
            }
            
        } catch (Exception e) {
            throw new T24Exception("Error executing InfoBasic routine with string: " + e.getMessage(), e);
        }
    }
    
    /**
     * Internal method to call the InfoBasic routine
     * @param routineName Name of the routine
     * @param record The record containing parameters
     * @return Result from the routine
     * @throws T24Exception
     */
    private Object callRoutineInternal(String routineName, T24Record record) throws T24Exception {
        try {
            // In a real T24 R21 environment, this would use the actual T24 Java API
            // to call the InfoBasic routine. This is a conceptual implementation.
            
            // Save the record which might trigger the InfoBasic routine
            record.save();
            
            // Retrieve the result
            String result = record.getField("RESULT");
            
            // Parse the result based on expected format
            return parseResult(result);
            
        } catch (Exception e) {
            throw new T24Exception("Error in internal routine call: " + e.getMessage(), e);
        }
    }
    
    /**
     * Parses the result from the InfoBasic routine
     * @param resultString The raw result string
     * @return Parsed result object
     */
    private Object parseResult(String resultString) {
        if (resultString == null) {
            return null;
        }
        
        // Simple parsing - in reality, this would depend on your routine's output format
        if (resultString.startsWith("{") && resultString.endsWith("}")) {
            // JSON-like structure - would need proper JSON parsing in real implementation
            return resultString;
        } else if (resultString.startsWith("[") && resultString.endsWith("]")) {
            // Array-like structure
            return resultString;
        } else {
            // Plain text result
            return resultString;
        }
    }
    
    /**
     * Calls an InfoBasic routine for a specific record
     * @param routineName Name of the InfoBasic routine
     * @param recordId ID of the record to process
     * @param recordData Data of the record to process
     * @return Processed result
     * @throws T24Exception
     */
    public Map<String, Object> executeInfoBasicRoutineForRecord(String routineName, String recordId, Map<String, Object> recordData) throws T24Exception {
        try {
            // Create parameters including record information
            Map<String, Object> parameters = new HashMap<>(recordData);
            parameters.put("RECORD_ID", recordId);
            parameters.put("ROUTINE_NAME", routineName);
            
            // Execute the routine
            Object result = executeInfoBasicRoutine(routineName, parameters);
            
            // Return the result as a map
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("RESULT", result);
            resultMap.put("RECORD_ID", recordId);
            
            return resultMap;
            
        } catch (Exception e) {
            throw new T24Exception("Error executing InfoBasic routine for record: " + e.getMessage(), e);
        }
    }
}