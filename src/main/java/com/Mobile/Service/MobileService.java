package com.Mobile.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.GlobalExceptionHandler.ColorNotFound;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.Mobile.dao.MobileDao;
import com.Mobile.entity.MobileEntity;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MobileService {
@Autowired
MobileDao md;
public String postValue(List<MobileEntity> a) {
	return md.postValue(a);
}
public List<MobileEntity> getValue() {
	return md.getValue();
}
public MobileEntity getId(@PathVariable int b) {
	return md.getId(b);
}
public String updateValue(MobileEntity m, Integer a) {
	return md.updateValue(m,a);
}
public String deleteValue(MobileEntity m,Integer a) {
	return md.deleteValue(m,a);
}
public String deleteValueId(Integer a) {
	// TODO Auto-generated method stub
	return md.deleteValueId(a);
}
public String updateValue1(MobileEntity m, Integer a) {
	return md.updateValue1(m,a);
}
public String deleteValueAll() {
	return md.deleteValueAll();
}
public Integer getMax() {
	List<MobileEntity> x=md.getValue();
	return x.stream().map(y-> y.getPrice()).max(Comparable::compareTo).get();
}
public MobileEntity getMObj() {
	List<MobileEntity> x=md.getValue();
	return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
}
public List<MobileEntity> getSortedList() {
	List<MobileEntity> x = md.getValue();
	return x.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
}
public Long colorCount() {
	List<MobileEntity> x = md.getValue();
	return x.stream().map(y->y.getColor()).count();
}
public Integer getmax1() {
	return md.getmax1();
}
public List<MobileEntity> getstart() {
	return md.getstart();
}
public List<MobileEntity> getmax2() {
	return md.getmax2();
}
public List<MobileEntity> getbetween() {
	return md.getbetween();
}
public List<MobileEntity> getequal() {
	return md.getequal();
}
public List<MobileEntity> getbrandname(String a) {
	return md.getbrandname(a);
}
public List<MobileEntity> getbprice(int a) {
	return md.getbprice(a);
}
public List<MobileEntity> getbrandname1(String a) {
	return md.getbrandname1(a);
}
public List<String> getbrNameListjpql() {
	return md.getbrNameListjpql() ;
}
public List<MobileEntity> getbw(Integer a, Integer b) {
	return md.getbw(a,b);
}
public List<MobileEntity> getBrandname (String a) throws NameNotFoundException {
	List<MobileEntity> result=md.getBrandname(a);
	if(result.isEmpty()) {
		throw new NameNotFoundException("NOT FOUND");
	}
	else {
		return md.getBrandname(a);
	}
}
public List<MobileEntity> getcolorname(String a) throws ColorNotFound {
	List<MobileEntity> result=md.getcolorname(a);
	if(result.isEmpty()) {
		throw new ColorNotFound("NOT FOUND");
	}
	else {
		return md.getcolorname(a);
	}
	
}
}
