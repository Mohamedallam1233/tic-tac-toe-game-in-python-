package com.t24.extensibility;

import java.util.Map;
import java.util.HashMap;
import com.t24.api.T24Context;
import com.t24.api.T24Exception;

/**
 * Java class to call InfoBasic routines from T24 Java Extensibility in Release R21
 */
public class InfoBasicCaller {
    
    private T24Context context;
    private T24InfoBasicAPI api;
    
    public InfoBasicCaller(T24Context context) throws T24Exception {
        this.context = context;
        this.api = new T24InfoBasicAPI(context);
    }
    
    /**
     * Calls an InfoBasic routine and returns the output
     * @param routineName Name of the InfoBasic routine to call
     * @param parameters Parameters to pass to the routine
     * @return Map containing the output from the InfoBasic routine
     * @throws T24Exception if there's an error during the call
     */
    public Map<String, Object> callInfoBasicRoutine(String routineName, Map<String, Object> parameters) throws T24Exception {
        Map<String, Object> result = new HashMap<>();
        
        // Execute the InfoBasic routine using our API wrapper
        Object output = api.executeInfoBasicRoutine(routineName, parameters);
        
        // Process the output from the InfoBasic routine
        if (output instanceof Map) {
            result = (Map<String, Object>) output;
        } else {
            result.put("OUTPUT", output);
        }
        
        return result;
    }
    
    /**
     * Calls an InfoBasic routine with string parameters
     * @param routineName Name of the InfoBasic routine to call
     * @param inputString Input string to pass to the routine
     * @return String output from the InfoBasic routine
     * @throws T24Exception if there's an error during the call
     */
    public String callInfoBasicRoutineWithString(String routineName, String inputString) throws T24Exception {
        // Execute the routine with string input using our API wrapper
        String output = api.executeInfoBasicRoutineWithString(routineName, inputString);
        
        return output;
    }
    
    /**
     * Calls an InfoBasic routine that processes a record
     * @param routineName Name of the InfoBasic routine to call
     * @param recordId ID of the record to process
     * @param recordData Data of the record to process
     * @return Processed record data
     * @throws T24Exception if there's an error during the call
     */
    public Map<String, Object> callInfoBasicRoutineForRecord(String routineName, String recordId, Map<String, Object> recordData) throws T24Exception {
        // Call the InfoBasic routine for record processing using our API wrapper
        Map<String, Object> result = api.executeInfoBasicRoutineForRecord(routineName, recordId, recordData);
        
        return result;
    }
}