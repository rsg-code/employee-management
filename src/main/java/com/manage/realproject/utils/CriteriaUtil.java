package com.manage.realproject.utils;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.manage.realproject.constants.model.Employee;


@Component
public class CriteriaUtil {

    @Autowired
    private EntityManager entityManager;

//    	CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
//    	CriteriaQuery<Employee> criteriaQuery = criteriaBuilder.createQuery(Employee.class);
//    	Root<Employee> itemRoot = criteriaQuery.from(Employee.class);
//    	Predicate predicateForName
//    	  = criteriaBuilder.equal(itemRoot.get("name"), "%" + name +"%");
//    	Predicate predicateForGradeA
//    	  = criteriaBuilder.equal(itemRoot.get("grade"), "D");
//    	Predicate predicateForBlueColorAndGradeA
//    	  = criteriaBuilder.and(predicateForBlueColor, predicateForGradeA);

//    	Predicate predicateForRedColor
//    	  = criteriaBuilder.equal(itemRoot.get("color"), "blue");
//    	Predicate predicateForGradeB
//    	  = criteriaBuilder.equal(itemRoot.get("grade"), "B");
//    	Predicate predicateForRedColorAndGradeB
//    	  = criteriaBuilder.and(predicateForRedColor, predicateForGradeB);
//
//    	Predicate finalPredicate
//    	  = criteriaBuilder
//    	  .or(predicateForBlueColorAndGradeA, predicateForRedColorAndGradeB);
//    	criteriaQuery.where(finalPredicate);
//    	List<Employee> items = entityManager.createQuery(criteriaQuery).getResultList();
    
}