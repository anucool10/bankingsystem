package com.anucool.bankingsystem.model;
import jakarta.persistence.*;


@Entity
@Table(name="users")

public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password; // This will store the BCrypt encrypted hash, NEVER plain text!

	

	public User() {
		// TODO Auto-generated constructor stub
	}
	public User(Long id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }
	
	// Getters
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
