package com.eventpower.dto.EventDTOs;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class EventRawDTO {

    private String name;
    private String url;
    private String info;

    private DatesRawDTO dates;

    private List<ClassificationRawDTO> classifications;

    @JsonProperty("_embedded")
    private EmbeddedRawDTO embedded;

    public EventRawDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getInfo() { return info; }
    public void setInfo(String info) { this.info = info; }

    public DatesRawDTO getDates() { return dates; }
    public void setDates(DatesRawDTO dates) { this.dates = dates; }

    public List<ClassificationRawDTO> getClassifications() { return classifications; }
    public void setClassifications(List<ClassificationRawDTO> classifications) { this.classifications = classifications; }

    public EmbeddedRawDTO getEmbedded() { return embedded; }
    public void setEmbedded(EmbeddedRawDTO embedded) { this.embedded = embedded; }
}

