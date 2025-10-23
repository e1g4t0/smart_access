package com.smart_access.mapper;


import com.smart_access.dto.UserAndDateDTO;
import com.smart_access.dto.UserDTO;
import com.smart_access.dto.UserDTOForLogin;
import com.smart_access.dto.UserDTOwithGroup;
import com.smart_access.entity.AttendanceItemEntity;
import com.smart_access.entity.UserEntity;

public class UserMapper {

    public static UserDTOForLogin getUserDTOForLoginFromUserEntity(UserEntity userEntity){

        UserDTOForLogin userDTOForLogin = new UserDTOForLogin();

        userDTOForLogin.setId(userEntity.getId());
        userDTOForLogin.setFirstName(userEntity.getFirstName());
        userDTOForLogin.setLastName(userEntity.getLastName());
        userDTOForLogin.setMiddleName(userEntity.getMiddleName());
        userDTOForLogin.setRole(userEntity.getRole());
        userDTOForLogin.setEmail(userEntity.getEmail());
        userDTOForLogin.setPhoneNumber(userEntity.getPhoneNumber());
        userDTOForLogin.setOrganizationTitle(userEntity.getAttendanceGroup().getOrganization().getTittle());

        return userDTOForLogin;
    }

    public static UserDTO getUserDTOFromUserEntity(UserEntity userEntity){

        return new UserDTO(userEntity.getId(), userEntity.getFirstName(), userEntity.getLastName(), userEntity.getMiddleName(), userEntity.getEmail(),
                userEntity.getPhoneNumber(), userEntity.getRole(), userEntity.getAttendanceGroup().getOrganization().getTittle());
    }

    public static UserDTOwithGroup getUserDTOwithGroupFromUserEntityAndAttendanceItemAndAttendanceGrop(AttendanceItemEntity attendanceItem){

        UserEntity user = attendanceItem.getUser();
        return new UserDTOwithGroup(user.getId(), user.getFirstName(), user.getLastName(), user.getMiddleName(), attendanceItem.getArrivalTime(),
                user.getEmail(), user.getPhoneNumber(), AttendanceGroupMapper.getAttendanceGroupBriefDTOFromAttendanceGroupEntity(user.getAttendanceGroup()), user.getRole());
    }

    public static UserAndDateDTO getUserAndDateDTOFromAttendanceItem(AttendanceItemEntity attendanceItem){

        return new UserAndDateDTO(attendanceItem.getUser().getId(), attendanceItem.getUser().getFirstName() + " " + attendanceItem.getUser().getLastName(), attendanceItem.getArrivalTime());
    }

    public static UserDTOwithGroup getUserDTOwithGroupFromUserEntity(UserEntity user){

        return new UserDTOwithGroup(user.getId(), user.getFirstName(), user.getLastName(), user.getMiddleName(), null,
                user.getEmail(), user.getPhoneNumber(), AttendanceGroupMapper.getAttendanceGroupBriefDTOFromAttendanceGroupEntity(user.getAttendanceGroup()), user.getRole());
    }
//    public static TraineeDTO getTraineeDTOFromTraineeEntity(TraineeEntity traineeEntity){
//
//        TraineeDTO traineeDTO = new TraineeDTO();
//        UserEntity user = traineeEntity.getUser();
//        traineeDTO.setUsername(user.getUsername());
//        traineeDTO.setFirstName(user.getFirstName());
//        traineeDTO.setLastName(user.getLastName());
//        traineeDTO.setActive(user.isActive());
//        traineeDTO.setDateOfBirth(traineeEntity.getDateOfBirth());
//        traineeDTO.setAddress(traineeEntity.getAddress());
//
//        Set<TrainerForTraineeDTO> trainers = new HashSet<>();
//        for(TrainingEntity training : traineeEntity.getTrainings()){
//            trainers.add(TrainerMapper.getTrainerForTraineeDTOFromTrainerEntity(training.getTrainer()));
//        }
//        traineeDTO.setTrainers(trainers);
//
//        return traineeDTO;
//    }
}
