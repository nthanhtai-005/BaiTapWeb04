package thanhtai.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Category")
public class Category {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String categoryname;
	private String description;
	private String image;

	@ManyToOne
	@JoinColumn(name = "userid") 
	private User user;

	// Getter & Setter cho id
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	// Getter & Setter cho categoryname
	public String getCategoryname() {
		return categoryname;
	}

	public void setCategoryname(String categoryname) {
		this.categoryname = categoryname;
	}

	// Getter & Setter cho description
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	// Getter & Setter cho image
	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	// Getter & Setter cho user
	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
