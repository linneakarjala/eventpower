package com.eventpower.dto.EventDTOs;

public class ClassificationRawDTO {

    private ClassificationItemRawDTO segment;
    private ClassificationItemRawDTO genre;

    public ClassificationRawDTO() {}

    public ClassificationItemRawDTO getSegment() { return segment; }
    public void setSegment(ClassificationItemRawDTO segment) { this.segment = segment; }

    public ClassificationItemRawDTO getGenre() { return genre; }
    public void setGenre(ClassificationItemRawDTO genre) { this.genre = genre; }
}

