package com.example.jobportal.controller;

import com.example.jobportal.dto.JobPostingResponseDTO;
import com.example.jobportal.entity.JobStatusEnum;
import com.example.jobportal.entity.User;
import com.example.jobportal.service.JobService;
import com.example.jobportal.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final JobService jobService;

    @GetMapping("/users")
    public ResponseEntity<Page<User>> getAllUsers(Pageable pageable) {
        return ResponseEntity.ok(userService.getAllUsers(pageable));
    }

    @PutMapping("/users/{userId}/toggle-status")
    public ResponseEntity<Map<String, String>> toggleUserStatus(@PathVariable Long userId) {
        userService.toggleUserStatus(userId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User status updated");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Map<String, String>> deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User deleted");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/jobs/{jobId}/status")
    public ResponseEntity<JobPostingResponseDTO> approveJob(@PathVariable Long jobId, @RequestParam JobStatusEnum status) {
        return ResponseEntity.ok(jobService.updateJobStatus(jobId, status));
    }
}