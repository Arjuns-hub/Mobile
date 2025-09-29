package com.Mobile.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.Mobile.entity.MobileEntity;
import com.Mobile.respository.MobileRepository;

@Repository
public class MobileDao {
@Autowired
MobileRepository mr;
public String postValue(List<MobileEntity> a) {
	mr.saveAll(a);
	return "Saved Successfully";
}
public List<MobileEntity>getValue() {
	return mr.findAll();
}
public MobileEntity getId(@PathVariable int b) {
	return mr.findById(b).orElse(null);
}
public String updateValue(MobileEntity m, Integer a) {
	MobileEntity x=mr.findById(a).get();
	x.setBrand(m.getBrand());
	x.setPrice(m.getPrice());
	x.setColor(m.getColor());
	x.setSize(m.getSize());
	mr.save(x);
	return "update successfully";
}
public String deleteValue(MobileEntity m,Integer a) {
	MobileEntity x=mr.findById(a).get();
	x.setBrand(m.getBrand());
	x.setPrice(m.getPrice());
	x.setColor(m.getColor());
	x.setSize(m.getSize());
	mr.delete(x);
	return "delete Successfully";
}
public String deleteValueId(Integer a) {
	mr.deleteById(a);
	return "delete Successfully";
}
public String updateValue1(MobileEntity m, Integer a) {
	MobileEntity x=mr.findById(a).get();
	x.setBrand(m.getBrand());
	mr.save(x);
	return "updated successfully";
}
public String deleteValueAll() {
	mr.deleteAll();
	return "deleted successfully";
}
public Integer getmax1() {
	return mr.getmax1();
}
public List<MobileEntity> getstart() {
	return mr.getstart();
}
public List<MobileEntity> getmax2() {
	return mr.getmax2();
}
public List<MobileEntity> getbetween() {
	return mr.getbetween();
}
public List<MobileEntity> getequal() {
	return mr.getequal();
}
public List<MobileEntity> getbrandname(String a) {
	return mr.getbrandname(a);
}
public List<MobileEntity> getbprice(int a) {
	return mr.getbprice(a);
}
public List<MobileEntity> getbrandname1(String a) {
	return mr.getbrandname1(a);
}
public List<String> getbrNameListjpql() {
	return mr.getbrNameListjpql() ;
}
public List<MobileEntity> getbw(Integer a, Integer b) {
	return mr.getbw(a,b);
}
public List<MobileEntity> getBrandname (String a) {
	return mr.getBrandname(a);
}
public List<MobileEntity> getcolorname(String a) {
	return mr.getcolorname(a);
}
}
