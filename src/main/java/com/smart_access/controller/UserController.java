package com.smart_access.controller;

import com.google.zxing.WriterException;
import com.smart_access.dto.UserDTO;
import com.smart_access.dto.UserDTOForLogin;
import com.smart_access.dto.UserDTOwithGroup;
import com.smart_access.dto.UserDTOwithGroupAndPagination;
import com.smart_access.entity.OrganizationEntity;
import com.smart_access.entity.UserEntity;
import com.smart_access.mapper.UserMapper;
import com.smart_access.security.credentials.UserDetailsImpl;
import com.smart_access.security.credentials.UserDetailsServiceImpl;
import com.smart_access.security.jwt.JwtService;
import com.smart_access.service.LatestQueryService;
import com.smart_access.service.QrService;
import com.smart_access.service.UserSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private UserSerivce userSerivce;

    @Autowired
    private LatestQueryService latestQueryService;

    @Autowired
    private QrService qrService;
    @GetMapping("/sign-in")
    ResponseEntity<UserDTOForLogin> loginUser(@RequestParam(name = "email") String email,
                                              @RequestParam(name = "password") String password
                                      ){
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        } catch (DisabledException | BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        final UserDetailsImpl userDetails = (UserDetailsImpl) userDetailsService.loadUserByUsername(email);

        final String token = jwtService.generateToken(userDetails, new HashMap<>());

        UserEntity user = userDetails.getUser();

        UserDTOForLogin userDTOForLogin = UserMapper.getUserDTOForLoginFromUserEntity(user);
        userDTOForLogin.setJwtToken(token);

        return  new ResponseEntity<>(userDTOForLogin, HttpStatus.OK);

    }

    @PutMapping("/sign-in")
    ResponseEntity<Void> changeLogin(@RequestParam(name = "old_password") String oldPassword,
                                     @RequestParam(name = "new_password") String newPassword){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        UserEntity user = userDetails.getUser();

        if(!passwordEncoder.matches(oldPassword, user.getPassword())){
            return ResponseEntity.badRequest().build();
        }

        userSerivce.changeLogin(userDetails.getUsername(), newPassword);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/sign-in")
    ResponseEntity<Void> resetPassword(@RequestParam(name = "email") String email,
                                       @RequestParam(name = "password") String password){

        userSerivce.resetPassword(email, password);

        return ResponseEntity.ok().build();
    }

//    @GetMapping("/{email}")
//    public ResponseEntity<UserDTO> getByEmail(@PathVariable String email){
//
//        UserEntity userEntity = userSerivce.findByEmail(email);
//
//        UserDTO userDTO = UserMapper.getUserDTOFromUserEntity(userEntity);
//
//        return new ResponseEntity<>(userDTO, HttpStatus.OK);
//    }

    @PutMapping(value = {"", "/{id}"})
    public ResponseEntity<UserDTO> updateUser(@PathVariable(name = "id", required = false) Long userId,
                                              @RequestParam(name = "first_name", required = false) String firstName,
                                              @RequestParam(name = "last_name", required = false) String lastName,
                                              @RequestParam(name = "middle_name", required = false) String middleName,
                                              @RequestParam(name = "email", required = false) String email,
                                              @RequestParam(name = "phone_number", required = false) String phoneNumber,
                                              @RequestParam(name = "attendance_group_id", required = false) Long attendanceGroupId,
                                              @RequestParam(name = "role_id", required = false) Long roleId

    ){

        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        UserEntity userEntity = userSerivce.updateUser(userId, userDetails.getUsername(), firstName, lastName, middleName, email, phoneNumber, attendanceGroupId, roleId);

        UserDTO userDTO = UserMapper.getUserDTOFromUserEntity(userEntity);

        return new ResponseEntity<>(userDTO, HttpStatus.OK);
    }

    @PostMapping
    ResponseEntity<OrganizationEntity> create(@RequestParam(name = "first_name") String firstName,
                                              @RequestParam(name = "middle_name") String middleName,
                                              @RequestParam(name = "last_name") String lastName,
                                              @RequestParam(name = "email") String email,
                                              @RequestParam(name = "phone_number") String phoneNumber,
                                              @RequestParam(name = "attendance_group_id") Long attendanceGroupId,
                                              @RequestParam(name = "role_id") Long roleId,
                                              @RequestParam(name = "password") String password
    ){

        userSerivce.create(firstName, lastName, middleName, password, phoneNumber, email, attendanceGroupId, roleId);

        return ResponseEntity.status(201).build();
    }

    @GetMapping
    ResponseEntity<UserDTOwithGroupAndPagination> getAllUsersByOrganizationWithPagination(@RequestParam(name = "search_query", required = false) String searchQuery,
                                                                                          @RequestParam(name = "attendance_group_id", required = false) Long attendanceGroupId,
                                                                                          @RequestParam(name = "current_page") Integer currentPage,
                                                                                          @RequestParam(name = "items_per_page") Integer itemsPerPage){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();
        UserDTOwithGroupAndPagination userDTOwithGroupAndPagination = userSerivce.getUsersByAttendanceGroupPaginated(searchQuery, attendanceGroupId, organization, currentPage, itemsPerPage);

        return new ResponseEntity<>(userDTOwithGroupAndPagination, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    ResponseEntity<UserDTOwithGroup> getUserById(@PathVariable(name = "id") Long userId){

        UserDTOwithGroup userDTOwithGroup = userSerivce.getUserById(userId);
        return new ResponseEntity<>(userDTOwithGroup, HttpStatus.OK);
    }

    @GetMapping("/ids")
    ResponseEntity<List<Long>> getUserIdsByOrganization(){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();
        latestQueryService.updateLatestQuery(organization.getId());

        return ResponseEntity.ok(userSerivce.findUserIdsByOrganization(organization));
    }

    @GetMapping(value = "/{id}/qr", produces = MediaType.IMAGE_PNG_VALUE)
    BufferedImage getQrCode(@PathVariable(name = "id") Long userId) throws Exception {

        BufferedImage image = qrService.generateQRCodeImage(userId, 350, 350);
        ImageIO.write(image, "PNG", new File("./MyQRCode.png"));

        return image;
    }


//    @PostMapping("/change-password")
//    public ResponseEntity<Boolean> changePassword(@RequestParam(name = "old_password") String oldPassword,
//                                                  @RequestParam(name = "new_password") String newPassword){
//
//        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//
//    }



//    search_query: string,
//    group_id: integer,
//    current_page: integer,
//    items_per_page: integer


//    @GetMapping("/users")
//    ResponseEntity<List<UserDTO>> getAllUsers(@RequestParam(name = "search_query") String searchQuery,
//                                              @RequestParam(name = "group_id") String groupId,
//                                              @RequestParam(name = "current_page") String currentPage,
//                                              @RequestParam(name = "items_per_page") String itemsPerPage){
//
//
//    }

}
