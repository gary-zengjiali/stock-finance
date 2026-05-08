//package com.stock.financial.controller;
//
//import com.stock.financial.mongdb.User;
//import com.stock.financial.mongdb.UserService;
//import lombok.extern.slf4j.Slf4j;
////import org.springframework.data.domain.Page;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Map;
//
///**
// * @ClassName: MongDbController
// * @description: TODO
// * @author: gary
// * @date: Created in 2024/6/4
// * @Version: 1.0
// **/
//@Slf4j
//@RestController
//@RequestMapping("/users")
//public class MongDbController {
//
//    private final UserService userService;
//
//    @GetMapping("listAll")
//    public List<Map> listAll(String collectionName) {
//        return userService.listAll(collectionName);
//    }
//
//    @GetMapping("list")
//    public Page<Map> list(String fieldName, String fieldValue, int pageNum, int pageSize, String collectionName) {
//        return userService.list(fieldName, fieldValue, pageNum, pageSize, collectionName);
//    }
//
//    @DeleteMapping("deleteEntityById")
//    public void deleteEntityById(String id, String collectionName) {
//        userService.deleteEntityById(id, collectionName);
//    }
//
//    @GetMapping("findEntityById")
//    public Map<String, Object> findEntityById(@RequestParam String id, String collectionName) {
//        return userService.findEntityById(id, collectionName);
//    }
//
//    @PostMapping("addFieldAndSetValue")
//    public void addFieldAndSetValue(@RequestParam String id, @RequestParam String collectionName, @RequestBody Map<String, Object> fields) {
//        userService.addFieldAndSetValue(id, fields, collectionName);
//    }
//
//    @PostMapping("addFieldAndSetValueNew")
//    public void addFieldAndSetValueNew(@RequestParam String id, @RequestBody Map<String, Object> fields) {
//        userService.addFieldAndSetValueNew(id, fields);
//    }
//
//    @PostMapping("addField1")
//    public String addField1(String id, String value) {
//        userService.addField1(id, value);
//        return "ok";
//    }
//
//    @PostMapping("addField")
//    public String addField(String id, String newField) {
//        userService.addField(id, newField);
//        return "ok";
//    }
//
//
//    @GetMapping("/getUserById")
//    public User getUserById(@PathVariable String id) {
//        return userService.getUserById(id);
//    }
//
//    @GetMapping("getAllUsers")
//    public List<User> getAllUsers() {
//        return userService.getAllUsers();
//    }
//
//    @PostMapping("addUser")
//    public User addUser(@RequestBody User user) {
//        return userService.addUser(user);
//    }
//
//
//    @PutMapping("/{id}")
//    public User updateUser(@PathVariable String id, @RequestBody User user) {
//        return userService.updateUser(id, user);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteUser(@PathVariable String id) {
//        userService.deleteUser(id);
//    }
//
//    public MongDbController(UserService userService) {
//        this.userService = userService;
//    }
//}
