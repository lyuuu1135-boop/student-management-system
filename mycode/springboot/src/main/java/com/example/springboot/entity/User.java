package com.example.springboot.entity;

import javax.persistence.*;

@Table(name = "user")
public class User extends Account {
    /**
     * 所属班级
     */
    @Column(name = "gradeId")
    private Integer gradeId;

    public Integer getGradeId() {
        return gradeId;
    }

    public void setGradeId(Integer gradeId) {
        this.gradeId = gradeId;
    }

    /**
     * 班级名
     */
    @Transient
    private String gradeName;

    public String getGradeName() {
        return gradeName;
    }

    public void setGradeName(String gradeName) {
        this.gradeName = gradeName;
    }
}