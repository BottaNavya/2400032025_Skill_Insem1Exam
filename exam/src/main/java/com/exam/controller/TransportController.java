package com.exam.controller;

import com.exam.model.Transport;
import com.exam.service.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transport")
public class TransportController {

    @Autowired
    private TransportService transportService;

    // POST  →  http://localhost:8080/transport/add
    @PostMapping("/add")
    public ResponseEntity<String> addTransport(@RequestBody Transport transport) {
        try {
            String result = transportService.addTransport(transport);
            if (result.startsWith("FAILED")) {
                return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
            }
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // DELETE  →  http://localhost:8080/transport/delete/{transportId}
    @DeleteMapping("/delete/{transportId}")
    public ResponseEntity<String> deleteTransport(@PathVariable String transportId) {
        try {
            String result = transportService.deleteTransport(transportId);
            if (result.startsWith("FAILED")) {
                return new ResponseEntity<>(result, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
