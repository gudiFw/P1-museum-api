package com.joyfe.museumapi.dto;

import com.joyfe.museumapi.model.ExhibitCategory;

import java.util.Map;

public record MuseumStatsResponse(Long museumId, String museumName, int totalExhibits,
                                  Map<ExhibitCategory, Long> exhibitsByCategory,
                                  double totalInsuranceValue, double averageYear) {
}
