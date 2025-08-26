package com.guvi.hospitalManagement.Entity;


import jakarta.persistence.*;


import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "role")
public class Role {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

 private String name;

 @ManyToOne
 @JoinColumn(name = "user_id", nullable = false)
 private User user;




 /*@ManyToMany(mappedBy = "role")
 private Set<User> users = new HashSet<>();*/



 public Long getId() {
  return id;
 }

 public void setId(Long id) {
  this.id = id;
 }

 public String getName() {
  return name;
 }

 public void setName(String name) {
  this.name = name;
 }

 public User getUser() {
  return user;
 }

 public void setUser(User user) {
  this.user = user;
 }
}


