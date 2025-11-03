package com.techmarket.dto;

public class TransferResponseDTO {
    private String operationCode;
    private String status;
    private String message;

    public String getOperationCode(){ return operationCode; }
    public void setOperationCode(String operationCode){ this.operationCode = operationCode; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status = status; }

    public String getMessage(){ return message; }
    public void setMessage(String message){ this.message = message; }
}
