package com.lechner.demo.termin;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Termin {
	
	/** The id. */
	@Id
	String id;
	
	/** The name. */
	String name;
	
	/** The date. */
	LocalDate date;

}
