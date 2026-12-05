package springboot.Entity;


import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;
private LocalDateTime DateTime;
@OneToMany(mappedBy = "orders",cascade = CascadeType.ALL)
List<OrderItems>items;
public Integer getId() {
	return id;
}
public void setId(Integer id) {
	this.id = id;
}
public LocalDateTime getDateTime() {
	return DateTime;
}
public void setDateTime(LocalDateTime dateTime) {
	DateTime = dateTime;
}
public List<OrderItems> getItems() {
	return items;
}
public void setItems(List<OrderItems> items) {
	this.items = items;
}


}
