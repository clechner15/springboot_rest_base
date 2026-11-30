package com.lechner.demo.termin;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TerminController {
	
	private final TerminRepository repo;

	/**
	 * Gets the termine.
	 *
	 * @return the termine
	 */
	@GetMapping("/termine")
	public List<Termin> getTermine()
	{
		return repo.findAll();
	}
	
}
