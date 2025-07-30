package org.sfa.request.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "help_category", schema = "help_category")

public class HelpCategory {
    @Id
    private String catId;

    private String catName;

    @Column(length = 2000)
    private String catDesc;

    public String getCatId() {
        return catId;
    }

    public String getCatName() {
        return catName;
    }

    public String getCatDesc() {
        return catDesc;
    }

    // Optional: Setters if needed
    public void setCatId(String catId) {
        this.catId = catId;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public void setCatDesc(String catDesc) {
        this.catDesc = catDesc;
    }
}
