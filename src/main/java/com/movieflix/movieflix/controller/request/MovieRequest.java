package com.movieflix.movieflix.controller.request;

import java.util.List;

public record MovieRequest(String title,
                            String description,
                            String releaseDate,
                            double rating,
                            List<Long> categories,
                            List<Long> streamings
) {
    
}
