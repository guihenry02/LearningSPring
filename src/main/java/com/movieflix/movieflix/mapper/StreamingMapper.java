package com.movieflix.movieflix.mapper;

import com.movieflix.movieflix.controller.request.StreamingRequest;
import com.movieflix.movieflix.controller.response.StreamingResponse;
import com.movieflix.movieflix.models.StreamingModel;

import lombok.experimental.UtilityClass;

@UtilityClass
public class StreamingMapper {

    public static StreamingModel toStreamingModel(StreamingRequest streamingRequest) {
        return StreamingModel
                .builder()
                .name(streamingRequest.name())
                .build();
    }

    public static StreamingResponse toStreamingResponse(StreamingModel streamingModel) {
        return StreamingResponse
                .builder()
                .id(streamingModel.getId())
                .name(streamingModel.getName())
                .build();
    }

}
