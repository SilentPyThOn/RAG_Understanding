package com.Hr.assistance.Dto;

import java.util.List;

public record ChatResponse(
        String answer,
        List<SourceResponse> sources
) {
}
