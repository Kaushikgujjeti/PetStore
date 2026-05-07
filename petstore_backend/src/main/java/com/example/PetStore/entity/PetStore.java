package com.example.PetStore.entity;

import java.time.Instant;

import org.hibernate.annotations.ManyToAny;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
@EntityListeners(AuditingEntityListener.class )
public class PetStore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String breed;
    private Integer age;
    private String gender;
    private String status;
    private Double price;
    @Lob
    private String image;
    
    @CreatedDate
    private Instant createdate;
    
    @LastModifiedDate
    private Instant lastmodifiedat;
    
    @ManyToOne
    @JoinColumn(name = "user_id") 
    @JsonBackReference
    private User user;

    public PetStore() {
    }
    
    public Instant getCreatedate() {
		return createdate;
	}

	public void setCreatedate(Instant createdate) {
		this.createdate = createdate;
	}

	public Instant getLastmodifiedat() {
		return lastmodifiedat;
	}

	public void setLastmodifiedat(Instant lastmodifiedat) {
		this.lastmodifiedat = lastmodifiedat;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBreed() {
		return breed;
	}

	public void setBreed(String breed) {
		this.breed = breed;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getImage() { 
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "PetStore [id=" + id + ", name=" + name + ", breed=" + breed + ", age=" + age + ", gender=" + gender
				+ ", status=" + status + ", price=" + price + ", image=" + image + ", createdate=" + createdate
				+ ", lastmodifiedat=" + lastmodifiedat + ", user=" + user + "]";
	}

	public PetStore(Integer id, String name, String breed, Integer age, String gender, String status, Double price,
			String image, Instant createdate, Instant lastmodifiedat, User user) {
		super();
		this.id = id;
		this.name = name;
		this.breed = breed;
		this.age = age;
		this.gender = gender;
		this.status = status;
		this.price = price;
		this.image = image;
		this.createdate = createdate;
		this.lastmodifiedat = lastmodifiedat;
		this.user = user;
	}

	
}