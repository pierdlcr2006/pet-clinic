package com.tecsup.petclinic.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 
 * @author jgomezm
 *
 */
@Entity(name = "pets")
@NoArgsConstructor
@Data
@AllArgsConstructor
@ToString(exclude = "owner")
@EqualsAndHashCode(exclude = "owner")
public class Pet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	@Column(name = "type_id")
	private int typeId;
	@Column(name = "owner_id")
	private int ownerId;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "birth_date")
	private LocalDate birthDate;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "owner_id", insertable = false, updatable = false)
	private Owner owner;

	public Pet(Integer id, String name, int typeId, int ownerId, LocalDate birthDate) {
		this.id = id;
		this.name = name;
		this.typeId = typeId;
		this.ownerId = ownerId;
		this.birthDate = birthDate;
	}

	public Pet(String name, int typeId, int ownerId, LocalDate birthDate) {
		this.name = name;
		this.typeId = typeId;
		this.ownerId = ownerId;
		this.birthDate = birthDate;
	}
}
