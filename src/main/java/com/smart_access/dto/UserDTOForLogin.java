package com.smart_access.dto;

import com.smart_access.entity.RoleEntity;

public class UserDTOForLogin {

    private Long id;
    private RoleEntity role;
    private String firstName;
    private String lastName;
    private String middleName;
    private String jwtToken;
    private String email;
    private String phoneNumber;
    private String organizationTitle;

    public UserDTOForLogin() {
    }

    public UserDTOForLogin(Long id, RoleEntity role, String firstName, String lastName, String middleName, String jwtToken, String email, String phoneNumber, String organizationTitle) {
        this.id = id;
        this.role = role;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.jwtToken = jwtToken;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.organizationTitle = organizationTitle;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public RoleEntity getRole() {
        return role;
    }

    public void setRole(RoleEntity role) {
        this.role = role;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getOrganizationTitle() {
        return organizationTitle;
    }

    public void setOrganizationTitle(String organizationTitle) {
        this.organizationTitle = organizationTitle;
    }
}
