//package com.stock.financial.mongdb;
//
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.mongodb.core.MongoTemplate;
//import org.springframework.data.mongodb.core.query.Criteria;
//import org.springframework.data.mongodb.core.query.Query;
//import org.springframework.data.mongodb.core.query.Update;
//import org.springframework.data.support.PageableExecutionUtils;
//import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestBody;
//
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//import java.util.regex.Pattern;
//
///**
// * @ClassName: UserService
// * @description: TODO
// * @author: gary
// * @date: Created in 2024/6/4
// * @Version: 1.0
// **/
//@Slf4j
//@Service
//public class UserService {
//
//
//    private final UserRepository userRepository;
//
//    private final MongoTemplate mongoTemplate;
//
//    public void deleteEntityById(String id, String collectionName) {
//        Query query = new Query(Criteria.where("_id").is(id));
//        mongoTemplate.remove(query, collectionName); // 使用实际集合名称
//    }
//
//    public Map<String, Object> findEntityById(String id, String collectionName) {
//        Query query = new Query(Criteria.where("_id").is(id));
//        return mongoTemplate.findOne(query, Map.class, collectionName);
//    }
//
//    public void addFieldAndSetValue(String id, Map<String, Object> fields, String collectionName) {
//        Query query = new Query(Criteria.where("_id").is(id));
//        // 检查传递的 _id 是否已经存在于集合中
////        if(!mongoTemplate.exists(query,collectionName)){
////            // 如果 _id 不存在，执行插入操作
////            mongoTemplate.insert(fields, collectionName);
////            return;
////        }
//        Update update = new Update();
//        for (Map.Entry<String, Object> entry : fields.entrySet()) {
//            update.set(entry.getKey(), entry.getValue());
//        }
//        mongoTemplate.upsert(query, update, collectionName);
//    }
//
//    public void addFieldAndSetValueNew(String id, Map<String, Object> fields) {
//        Optional<User> optionalEntity = userRepository.findById(id);
//        User entity;
//        if (optionalEntity.isPresent()) {
//            entity = optionalEntity.get();
//            try {
//                entity.getFields().putAll(fields);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//
//        } else {
//            entity = new User();
//            entity.setId(id);
//            entity.setFields(fields);
//        }
//        userRepository.save(entity);
//    }
//
//    public void deleteUser(@PathVariable String id) {
//        userRepository.deleteById(id);
//    }
//
//    public User updateUser(String id, User user) {
//        user.setId(id);
//        return userRepository.save(user);
//    }
//
//    public User addUser(@RequestBody User user) {
//        try {
//            return userRepository.save(user);
//        } catch (Exception e) {
//            log.error("addUser occurred.", e);
//        }
//        return null;
//    }
//
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }
//
//    public User getUserById(@PathVariable String id) {
//        return userRepository.findById(id).orElse(null);
//    }
//
//    public void addField(String id, String newField) {
//        Query query = new Query(Criteria.where("_id").is(id));
//        Update update = new Update().set("newField", newField);
//        mongoTemplate.updateFirst(query, update, User.class);
//    }
//
//    public void addField1(String id, String value) {
//        User entity = userRepository.findById(id).orElse(null);
//        if (entity != null) {
//            userRepository.save(entity);
//        }
//    }
//
//    public Page<Map> list(String fieldName, String fieldValue, int pageNum, int pageSize, String collectionName) {
//        Query query = new Query();
//        if (StringUtils.isNotBlank(fieldName)) {
////            query.addCriteria(Criteria.where(fieldName).regex(fieldValue, "i")); // 模糊查询，忽略大小写
//
////            Pattern pattern = Pattern.compile("^.*" + fieldValue + ".*$", Pattern.CASE_INSENSITIVE);
////            query.addCriteria(Criteria.where(fieldName).regex(pattern)); // 模糊查询，忽略大小写
//
//            query.addCriteria(Criteria.where(fieldName).regex(".*" + fieldValue + ".*")); // 模糊查询，忽略大小写
//        }
//        query.with(PageRequest.of(pageNum, pageSize));
//
//        // 查询数据
//        List<Map> content = mongoTemplate.find(query, Map.class, collectionName);
//        // 查询总记录数
//        long total = mongoTemplate.count(query, collectionName);
//
//        // 强制类型转换为 List<Map<String, Object>>
//        return PageableExecutionUtils.getPage(content, PageRequest.of(pageNum, pageSize), () -> total);
//    }
//
//    public List<Map> listAll(String collectionName) {
//        Query query = new Query();
//        // 查询数据
//        return mongoTemplate.findAll(Map.class, collectionName);
//    }
//
//    public UserService(UserRepository userRepository, MongoTemplate mongoTemplate) {
//        this.userRepository = userRepository;
//        this.mongoTemplate = mongoTemplate;
//    }
//}
