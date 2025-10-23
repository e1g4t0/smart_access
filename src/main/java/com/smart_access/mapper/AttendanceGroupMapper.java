package com.smart_access.mapper;

import com.smart_access.dto.AttendanceGroupBriefDTO;
import com.smart_access.dto.AttendanceGroupDTOWithSchedule;
import com.smart_access.dto.AttendanceGroupDTOwithTimesheetAndUserCount;
import com.smart_access.entity.AttendanceGroupEntity;

public class AttendanceGroupMapper {

    public static AttendanceGroupBriefDTO getAttendanceGroupBriefDTOFromAttendanceGroupEntity(AttendanceGroupEntity attendanceGroupEntity){

        return new AttendanceGroupBriefDTO(attendanceGroupEntity.getId(), attendanceGroupEntity.getTittle());
    }

    public static AttendanceGroupDTOwithTimesheetAndUserCount buldAttendanceGroupDTOwithTimesheetAndUserCount(AttendanceGroupEntity attendanceGroupEntity,
                                                                                                              String timesheet, int userCount){

        return new AttendanceGroupDTOwithTimesheetAndUserCount(attendanceGroupEntity.getId(), attendanceGroupEntity.getTittle(), timesheet, userCount);
    }

    public static AttendanceGroupDTOWithSchedule getAttendanceGroupDTOWithScheduleFromAttendanceGroupEntity(AttendanceGroupEntity attendanceGroupEntity){
        return new AttendanceGroupDTOWithSchedule(attendanceGroupEntity.getId(), attendanceGroupEntity.getTittle(), attendanceGroupEntity.getSchedule().getMonday(),
                attendanceGroupEntity.getSchedule().getTuesday(), attendanceGroupEntity.getSchedule().getWednesday(), attendanceGroupEntity.getSchedule().getThursday(), attendanceGroupEntity.getSchedule().getFriday(), attendanceGroupEntity.getSchedule().getSaturday(), attendanceGroupEntity.getSchedule().getStartTime(), attendanceGroupEntity.getSchedule().getEndTime());
    }
}
