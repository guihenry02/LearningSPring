package com.movieflix.movieflix.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import com.movieflix.movieflix.controller.response.StreamingResponse;
import lombok.RequiredArgsConstructor;
import com.movieflix.movieflix.repository.StreamingRepository;
import java.util.List;
import com.movieflix.movieflix.mapper.StreamingMapper;
import com.movieflix.movieflix.models.StreamingModel;

@Service
@RequiredArgsConstructor
public class StreamingService {
    private final StreamingRepository streamingRepository;

    public List<StreamingResponse> getAllStreamings() { 
        List<StreamingModel> streamings = streamingRepository.findAll();
        return streamings.stream().map(streaming -> StreamingMapper.toStreamingResponse(streaming)).toList();
    }

    public StreamingResponse saveStreaming(StreamingModel streamingModel) {
        StreamingModel savedStreaming = streamingRepository.save(streamingModel);
        return StreamingMapper.toStreamingResponse(savedStreaming);
        
    }

    public StreamingResponse findById(Long id) {
        return streamingRepository.findById(id).map(StreamingMapper::toStreamingResponse).orElse(null);
    }

    public void deleteStreaming(Long id) {
        streamingRepository.deleteById(id);
    }
}
