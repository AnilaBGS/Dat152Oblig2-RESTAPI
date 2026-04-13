/**
 * 
 */
package no.hvl.dat152.rest.ws.controller;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import no.hvl.dat152.rest.ws.exceptions.AuthorNotFoundException;
import no.hvl.dat152.rest.ws.exceptions.BookNotFoundException;
import no.hvl.dat152.rest.ws.model.Author;
import no.hvl.dat152.rest.ws.model.Book;
import no.hvl.dat152.rest.ws.repository.AuthorRepository;
import no.hvl.dat152.rest.ws.service.AuthorService;
import no.hvl.dat152.rest.ws.service.BookService;

/**
 * 
 */
@RestController
@RequestMapping("/elibrary/api/v1")
public class AuthorController {

	@Autowired
	private AuthorService authorService;

	// TODO - getAllAuthor (@Mappings, URI, and method)
	@GetMapping("/authors")
	public ResponseEntity<Object> getAllAuthors() {

		Iterable<Author> allAuthors = authorService.findAll();
		if (allAuthors == null)
			return new ResponseEntity<>(allAuthors, HttpStatus.NO_CONTENT);

		return new ResponseEntity<>(allAuthors, HttpStatus.OK);
	}

	// TODO - getAuthor (@Mappings, URI, and method)
	@GetMapping("/authors/{id}")
	public ResponseEntity<Object> getAuthor(@PathVariable("id") int id) throws AuthorNotFoundException {

		Author author = authorService.findById(id);

		if (author != null)
			return new ResponseEntity<>(author, HttpStatus.OK);

		return new ResponseEntity<>("", HttpStatus.NOT_FOUND);
	}

	// TODO - getBooksByAuthorId (@Mappings, URI, and method)
	@GetMapping("/authors/{id}/books")
	public ResponseEntity<Set<Book>> getBooksByAuthorId(@PathVariable("id") int id) throws AuthorNotFoundException {

		Set<Book> books = authorService.findBooksByAuthorId(id);

		return new ResponseEntity<>(books, HttpStatus.OK);
	}

	// TODO - createAuthor (@Mappings, URI, and method)
	@PostMapping("/authors")
	public ResponseEntity<Author> createAuthor(@RequestBody Author author) {

		Author newAuthor = authorService.saveAuthor(author);

		return new ResponseEntity<>(newAuthor, HttpStatus.CREATED);
	}

	// TODO - updateAuthor (@Mappings, URI, and method)
	@PutMapping("/authors/{id}")
	public ResponseEntity<Author> updateAuthor(@RequestBody Author author,@PathVariable("id") int id) throws AuthorNotFoundException {

		Author cAuthor = authorService.updateAuthor(author, id);

		return new ResponseEntity<>(cAuthor, HttpStatus.OK);
	}

	// Wanted to check if I could delete by authorsID
	@DeleteMapping("/author/delete/{id}")
	public ResponseEntity<Object> deteleAuthroById(@PathVariable("id") int id) throws AuthorNotFoundException {

		authorService.deleteById(id);

		return new ResponseEntity<>("Author with the " + id + " was deleted!", HttpStatus.OK);

	}

}