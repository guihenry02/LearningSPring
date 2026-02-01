package com.movieflix.movieflix.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.movieflix.movieflix.controller.request.StreamingRequest;
import com.movieflix.movieflix.controller.response.StreamingResponse;
import com.movieflix.movieflix.mapper.StreamingMapper;
import com.movieflix.movieflix.service.StreamingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/movieflix/streamings")
@RequiredArgsConstructor
public class StreamingController {
    private final StreamingService streamingService;

    @GetMapping
    public List<StreamingResponse> getAllStreamings() {
        return streamingService.getAllStreamings();
    }

    @PostMapping("/create")
    public StreamingResponse createStreaming(@RequestBody StreamingRequest streamingRequest) {
        return streamingService.saveStreaming(StreamingMapper.toStreamingModel(streamingRequest));
    }
    
    @DeleteMapping("/delete/{id}")
    public void deleteStreaming(@PathVariable Long id) {
        streamingService.deleteStreaming(id);
    }

    @GetMapping("/findById/{id}")
    public StreamingResponse getStreamingById(@PathVariable Long id) {
        return streamingService.findById(id);
    }
}
