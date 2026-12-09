package com.ampara.tourism.dto;

public record ViewTrackRequest(
    Long placeId,
    String category,
    String language,
    String placeName,
    String source,
    String town
) {
}