package com.scriptsculpt.server;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Value("${SERVER_ID:server1}")
    private String serverId;

    @Value("${FAILURE_MODE:normal}")
    private String failureMode;

    @Value("${DELAY_IN_MILLIS:5000}")
    private long delayInMillis;


    @GetMapping("/")
    public ResponseEntity<String> home() {
        if("fail".equalsIgnoreCase(failureMode)) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Server " + serverId + " is returning 500 error!");
        }

        if("delay".equalsIgnoreCase(failureMode)) {
            try {
                Thread.sleep(delayInMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Server " + serverId + " was interrupted during delay!");
            }
            return ResponseEntity.ok("Hello from " + serverId + " after delay of " + delayInMillis + " ms!");
        }

        return ResponseEntity.ok("Hello from " + serverId + "!");
    }

    @GetMapping("/admin")
    public ResponseEntity<String> admin() {
        return ResponseEntity.ok("Hello from " + serverId + " admin!");
    }

}
