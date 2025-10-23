//package com.smart_access.entity;
//
//import javax.persistence.*;
//
//@Entity
//@Table(name = "user_attendance")
//public class UserAttendanceEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "user_attendance_id")
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "user_id")
//    private UserEntity user;
//
//    @ManyToOne
//    @JoinColumn(name = "attendance_group_id")
//    private AttendanceGroupEntity attendanceGroup;
//
//
//    public UserAttendanceEntity() {
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public UserEntity getUser() {
//        return user;
//    }
//
//    public void setUser(UserEntity user) {
//        this.user = user;
//    }
//
//    public AttendanceGroupEntity getAttendanceGroup() {
//        return attendanceGroup;
//    }
//
//    public void setAttendanceGroup(AttendanceGroupEntity attendanceGroup) {
//        this.attendanceGroup = attendanceGroup;
//    }
//}
