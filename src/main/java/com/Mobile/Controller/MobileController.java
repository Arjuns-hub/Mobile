package com.Mobile.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GlobalExceptionHandler.ColorNotFound;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.Mobile.Service.MobileService;
import com.Mobile.entity.MobileEntity;

@RestController
@RequestMapping(value="/mob/api")
public class MobileController {
@Autowired
MobileService ms;
@PostMapping(value="/postAll")
public String postValue(@RequestBody List<MobileEntity> a) {
	return ms.postValue(a);
}
@GetMapping(value="/getAll")
public List<MobileEntity> getValue() {
	return ms.getValue();
}
@GetMapping(value="/getId/{b}")
public MobileEntity getId(@PathVariable int b) {
	return ms.getId(b);
}
@PutMapping(value="/update/{a}")
public String updateValue(@RequestBody MobileEntity m,@PathVariable Integer a) {
	return ms.updateValue(m,a);
}
@DeleteMapping(value="/delete/{a}")
public String deleteValue(@RequestBody MobileEntity m,@PathVariable Integer a ) {
	return ms.deleteValue(m,a);
}
@DeleteMapping(value="/deleteById/{a}")
public String deleteValueId(@PathVariable Integer a ) {
	return ms.deleteValueId(a);
	
}
@PatchMapping(value="/updatep/{a}")
public String updateValue1(@RequestBody MobileEntity m,@PathVariable Integer a ) {
	return ms.updateValue1(m,a);
}
@DeleteMapping(value="/deleteAll")
public String deleteValueAll() {
	return ms.deleteValueAll();
}
@GetMapping(value="/getMaxInteger")
public Integer getMax() {
	return ms.getMax();
}
@GetMapping(value="/getMaxObj")
public MobileEntity getMObj() {
    return ms.getMObj();
}
@GetMapping(value ="/getSortedList")
public List<MobileEntity> getSortedList(){
	return ms.getSortedList();
}
@GetMapping(value ="/getColorCount")
public Long colorCount(){
	return ms.colorCount();
}
@GetMapping(value="/getmax1")
public Integer getmax1() {
	return ms.getmax1();
}
@GetMapping(value="/getstart")
public List<MobileEntity> getstart() {
	return ms.getstart();
}
@GetMapping(value="/getmax2")
public List<MobileEntity> getmax2() {
	return ms.getmax2();
}
@GetMapping(value ="/getbetween")
public List<MobileEntity> getbetween() {
	return ms.getbetween();
}
@GetMapping(value ="/getequal")
public List<MobileEntity> getequal() { 
	return ms.getequal();
}
@GetMapping(value ="/getname/{a}")
public List<MobileEntity> getbrandname(@PathVariable String a){
	return ms.getbrandname(a);
}
@GetMapping(value ="/getprice1/{a}")
public List<MobileEntity> getbprice(@PathVariable int a){
	return ms.getbprice(a);
}
@GetMapping(value ="/getname1/{a}")
public List<MobileEntity> getbrandname1(@PathVariable String a){
	return ms.getbrandname1(a);
}
@GetMapping(value ="/getbrNameListjpql")
public List<String>getbrNameListjpql() {
	return ms.getbrNameListjpql();
}
@GetMapping(value ="/getbw/{a}/{b}")
public List<MobileEntity>getbw(@PathVariable Integer a,@PathVariable Integer b) {
	return ms.getbw(a,b);
}
@GetMapping(value="/getBrandname/{a}")
public List<MobileEntity> getBrandname(@PathVariable String a)throws NameNotFoundException {
	return ms.getBrandname(a);
}
@GetMapping(value="/getcolorname/{a}")
public List<MobileEntity> getcolorname(@PathVariable String a)throws ColorNotFound {
	return ms.getcolorname(a);
}
}