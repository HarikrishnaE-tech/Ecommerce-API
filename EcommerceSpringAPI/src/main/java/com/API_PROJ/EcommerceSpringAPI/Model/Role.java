package com.API_PROJ.EcommerceSpringAPI.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Role {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleid;

    private String name;

    public Role(Long roleid, String name) {
        this.roleid = roleid;
        this.name = name;
    }

    public Role() {
    }

    public Long getRoleid() {
        return roleid;
    }

    public String getName() {
        return name;
    }

    public void setRoleid(Long roleid) {
        this.roleid = roleid;
    }

    public void setName(String name) {
        this.name = name;
    }




}
