package com.Mobile.respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.Mobile.entity.MobileEntity;

public interface MobileRepository extends JpaRepository<MobileEntity,Integer>{

	@Query(value="SELECT max(price) FROM mobiletable", nativeQuery=true)
	public Integer getmax1();
	
	@Query(value="select * from mobiletable where brand like 'a%'", nativeQuery=true)
	public List<MobileEntity> getstart();

	@Query(value="SELECT * FROM mobiletable WHERE price=(SELECT max(price) FROM mobiletable)", nativeQuery=true)
	public List<MobileEntity> getmax2();

	@Query(value="select * from mobiletable where price  between 20000 and 45000", nativeQuery=true)
	public List<MobileEntity> getbetween();

	@Query(value="select * from mobiletable where brand='samsung'", nativeQuery=true)
	public List<MobileEntity> getequal();

	@Query(value="select * from mobiletable where brand=?1", nativeQuery=true)
	public List<MobileEntity> getbrandname(String a);

	@Query(value="select * from mobiletable where price=?1",nativeQuery=true)
	public List<MobileEntity> getbprice(int a);

	@Query(value="SELECT e from MobileEntity e where e.brand=?1")
	public List<MobileEntity> getbrandname1(String a);

	@Query(value="select e.brand from MobileEntity e")
	 public List<String> getbrNameListjpql();

	@Query(value="select e from MobileEntity e where e.price  between  ?1 and ?2")
	public List<MobileEntity> getbw(Integer a, Integer b);
	
	@Query(value="select * from mobiletable where brand=?1",nativeQuery=true)
	public List<MobileEntity> getBrandname (String a);
	
	@Query(value="select * from mobiletable where color=?1",nativeQuery=true)
	public List<MobileEntity> getcolorname(String a);
	
}
