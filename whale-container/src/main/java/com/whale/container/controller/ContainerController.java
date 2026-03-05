package com.whale.container.controller;

import com.whale.common.result.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/container")
@RequiredArgsConstructor
public class ContainerController {

    @GetMapping("/list")
    public Result<List<Map<String, Object>>> listContainers(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        // TODO: implement with MyBatis Plus pagination
        return Result.success(List.of());
    }

    @GetMapping("/{id}")
    public Result<Map<String, Object>> getContainer(@PathVariable Long id) {
        // TODO: query container by id
        return Result.success(Map.of("id", id, "status", "NEWLY_REGISTERED"));
    }

    @PostMapping("/import")
    public Result<Map<String, Object>> importContainers(@RequestBody Map<String, Object> report) {
        // TODO: bulk import container records from report
        return Result.success(Map.of("imported", 0));
    }

    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        // TODO: validate state transition and publish RabbitMQ event
        return Result.success();
    }

    @GetMapping("/{id}/timeline")
    public Result<List<Map<String, Object>>> getTimeline(@PathVariable Long id) {
        // TODO: return container event timeline
        return Result.success(List.of());
    }
}
