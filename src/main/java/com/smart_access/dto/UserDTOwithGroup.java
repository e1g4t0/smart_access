package com.smart_access.dto;

import com.smart_access.entity.RoleEntity;

import java.time.LocalDateTime;

public class UserDTOwithGroup {

    private Long id;
    private String firstName;
    private String lastName;
    private String middleName;
    private LocalDateTime lastVisitDate;
    private String email;
    private String phoneNumber;
    private AttendanceGroupBriefDTO group;
    private RoleEntity role;

    public UserDTOwithGroup() {
    }

    public UserDTOwithGroup(Long id, String firstName, String lastName, String middleName, LocalDateTime lastVisitDate, String email, String phoneNumber, AttendanceGroupBriefDTO group, RoleEntity role) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.lastVisitDate = lastVisitDate;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.group = group;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public LocalDateTime getLastVisitDate() {
        return lastVisitDate;
    }

    public void setLastVisitDate(LocalDateTime lastVisitDate) {
        this.lastVisitDate = lastVisitDate;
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

    public AttendanceGroupBriefDTO getGroup() {
        return group;
    }

    public void setGroup(AttendanceGroupBriefDTO group) {
        this.group = group;
    }

    public RoleEntity getRole() {
        return role;
    }

    public void setRole(RoleEntity role) {
        this.role = role;
    }
}
