package com.techmarket.controller;

import com.techmarket.dto.TransferRequestDTO;
import com.techmarket.dto.TransferResponseDTO;
import com.techmarket.service.TransferService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService){
        this.transferService = transferService;
    }

    @PostMapping
    public ResponseEntity<TransferResponseDTO> transfer(@RequestHeader(value="Idempotency-Key", required=false) String idempotencyKey,
                                                        @RequestBody TransferRequestDTO req) {
        // accept idempotency-key header or from body
        if ((req.getIdempotencyKey() == null || req.getIdempotencyKey().isEmpty()) && idempotencyKey != null) {
            req.setIdempotencyKey(idempotencyKey);
        }
        TransferResponseDTO resp = transferService.transfer(req);
        if ("COMPLETED".equals(resp.getStatus())) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, "application/json")
                    .body(resp);
        } else {
            return ResponseEntity.badRequest().body(resp);
        }
    }
}
