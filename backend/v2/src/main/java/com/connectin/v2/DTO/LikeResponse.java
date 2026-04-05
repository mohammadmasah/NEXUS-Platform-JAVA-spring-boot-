package com.connectin.v2.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class LikeResponse {
    private boolean liked;

    @JsonProperty("likes_count")
    private Long likeCount;
}
