package com.movieflix.movieflix.controller.response;

import lombok.Builder;

@Builder
public record StreamingResponse(String name, long id) {
    
}
