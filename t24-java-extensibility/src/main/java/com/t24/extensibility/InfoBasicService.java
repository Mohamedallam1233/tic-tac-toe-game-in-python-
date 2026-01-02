package com.t24.extensibility;

import java.util.Map;
import java.util.HashMap;
import com.t24.api.T24Context;
import com.t24.api.T24Exception;
import com.t24.services.ExtensibleService;
import com.t24.services.ServiceRequest;
import com.t24.services.ServiceResponse;

/**
 * T24 Java Extensibility Service to call InfoBasic routines in Release R21
 */
public class InfoBasicService implements ExtensibleService {
    
    private T24Context context;
    private InfoBasicCaller infoBasicCaller;
    
    @Override
    public void initialize(T24Context context) throws T24Exception {
        this.context = context;
        this.infoBasicCaller = new InfoBasicCaller(context);
    }
    
    @Override
    public ServiceResponse execute(ServiceRequest request) throws T24Exception {
        ServiceResponse response = new ServiceResponse();
        
        try {
            // Extract parameters from the service request
            String routineName = request.getParameter("ROUTINE_NAME", String.class);
            Map<String, Object> parameters = request.getParameters();
            
            if (routineName == null || routineName.trim().isEmpty()) {
                throw new T24Exception("ROUTINE_NAME parameter is required");
            }
            
            // Call the InfoBasic routine
            Map<String, Object> result = infoBasicCaller.callInfoBasicRoutine(routineName, parameters);
            
            // Set the result in the response
            response.setSuccess(true);
            response.setData(result);
            response.setMessage("InfoBasic routine executed successfully");
            
        } catch (Exception e) {
            response.setSuccess(false);
            response.setMessage("Error executing InfoBasic routine: " + e.getMessage());
            throw new T24Exception("Error in InfoBasicService: " + e.getMessage(), e);
        }
        
        return response;
    }
    
    /**
     * Method to call InfoBasic routine for record processing
     */
    public ServiceResponse callForRecord(ServiceRequest request) throws T24Exception {
        ServiceResponse response = new ServiceResponse();
        
        try {
            String routineName = request.getParameter("ROUTINE_NAME", String.class);
            String recordId = request.getParameter("RECORD_ID", String.class);
            Map<String, Object> recordData = (Map<String, Object>) request.getParameter("RECORD_DATA", Map.class);
            
            if (routineName == null || routineName.trim().isEmpty()) {
                throw new T24Exception("ROUTINE_NAME parameter is required");
            }
            
            if (recordId == null) {
                throw new T24Exception("RECORD_ID parameter is required");
            }
            
            // Call the InfoBasic routine for record processing
            Map<String, Object> result = infoBasicCaller.callInfoBasicRoutineForRecord(routineName, recordId, recordData);
            
            response.setSuccess(true);
            response.setData(result);
            response.setMessage("InfoBasic routine executed successfully for record: " + recordId);
            
        } catch (Exception e) {
            response.setSuccess(false);
            response.setMessage("Error executing InfoBasic routine for record: " + e.getMessage());
            throw new T24Exception("Error in InfoBasicService for record: " + e.getMessage(), e);
        }
        
        return response;
    }
    
    /**
     * Method to call InfoBasic routine with string input
     */
    public ServiceResponse callWithString(ServiceRequest request) throws T24Exception {
        ServiceResponse response = new ServiceResponse();
        
        try {
            String routineName = request.getParameter("ROUTINE_NAME", String.class);
            String inputString = request.getParameter("INPUT_STRING", String.class);
            
            if (routineName == null || routineName.trim().isEmpty()) {
                throw new T24Exception("ROUTINE_NAME parameter is required");
            }
            
            if (inputString == null) {
                throw new T24Exception("INPUT_STRING parameter is required");
            }
            
            // Call the InfoBasic routine with string input
            String result = infoBasicCaller.callInfoBasicRoutineWithString(routineName, inputString);
            
            response.setSuccess(true);
            response.setData(result);
            response.setMessage("InfoBasic routine executed successfully with string input");
            
        } catch (Exception e) {
            response.setSuccess(false);
            response.setMessage("Error executing InfoBasic routine with string: " + e.getMessage());
            throw new T24Exception("Error in InfoBasicService with string: " + e.getMessage(), e);
        }
        
        return response;
    }
}