package com.foodsocialnetwork.coreapi.dto;

public class FrontendRequestDTO {
    private FrontendRequestMetadataDTO metadata;
    private FrontendRequestPostInfoDTO postinfo;

    public FrontendRequestMetadataDTO getMetadata() {
        return metadata;
    }

    public void setMetadata(FrontendRequestMetadataDTO metadata) {
        this.metadata = metadata;
    }

    public FrontendRequestPostInfoDTO getPostInfo() {
        return postinfo;
    }

    public void setPostInfo(FrontendRequestPostInfoDTO postInfo) {
        this.postinfo = postInfo;
    }
}