package hcom.example.teacher.specification;

import hcom.example.teacher.dao.entity.CustomEntity;
import org.springframework.data.jpa.domain.Specification;

public class CustomSpecification {
    public static Specification<CustomEntity> hasName(String name){
        return (root, query, cb) ->
                name == null? cb.conjunction() : cb.like(cb.lower(root.get("fullName")),"%"+name.toLowerCase()+"%" );
    }
    public static Specification<CustomEntity> hassurName(String surName){
        return (root, query, cb) ->
                surName == null? cb.conjunction() : cb.like(cb.lower(root.get("surName")),"%"+surName.toLowerCase()+"%" );
    }
    public static  Specification<CustomEntity> hasAge(Integer age){
        return (root, query, cb) ->
                age==null?cb.conjunction():cb.equal(root.get("age"),age);
    }

}
