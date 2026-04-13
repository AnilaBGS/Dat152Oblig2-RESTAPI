/**
 * 
 */
package no.hvl.dat152.rest.ws.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import no.hvl.dat152.rest.ws.exceptions.AuthorNotFoundException;
import no.hvl.dat152.rest.ws.model.Author;
import no.hvl.dat152.rest.ws.model.Book;
import no.hvl.dat152.rest.ws.repository.AuthorRepository;
import no.hvl.dat152.rest.ws.repository.BookRepository;

/**
 * @author tdoy
 */
@Service
public class AuthorService {

	// New method form original source code ??? 
	public Author newFindById(int i) {
		// TODO Auto-generated method stub
		return null;
	}

	// TODO copy your solutions from previous tasks!

	@Autowired
	private AuthorRepository authorRepository;
	private BookRepository bookRepository; // Is this allowed?

	public Author findById(int authorId) throws AuthorNotFoundException {

		Author author = authorRepository.findById(authorId)
				.orElseThrow(() -> new AuthorNotFoundException("Author with the id: " + authorId + "not found!"));

		return author;
	}

	// TODO public saveAuthor(Author author)
	public Author saveAuthor(Author author) {

		return authorRepository.save(author);
	}

	// TODO public Author updateAuthor(Author author, int id)
	public Author updateAuthor(Author author, int authorId) throws AuthorNotFoundException {

		Author cAuthor = authorRepository.findById(authorId)
				.orElseThrow(() -> new AuthorNotFoundException("Author with id = " + authorId + " not found!"));

		for (Book x : author.getBooks()) {
			cAuthor.addBook(x);
		}

		cAuthor.setFirstname(author.getFirstname());
		cAuthor.setLastname(author.getLastname());
		cAuthor.setBooks(author.getBooks());

		saveAuthor(cAuthor);

		return cAuthor;
	}

	// TODO public List<Author> findAll()
	public List<Author> findAll() {

		return (List<Author>) authorRepository.findAll();

	}

	/*
	 * public Iterable<Author> findAll() {
	 * 
	 * return authorRepository.findAll(); }
	 */

	// TODO public void deleteById(int id) throws AuthorNotFoundException
	public void deleteById(int authorId) throws AuthorNotFoundException {

		authorRepository.deleteById(authorId);
	}

	// TODO public Set<Book> findBooksByAuthorId(int id)
	public Set<Book> findBooksByAuthorId(int authorId) throws AuthorNotFoundException {

		/*
		 * Optional<Author> author = authorRepository.findById(id);
		 * 
		 * List<Book> books = (List<Book>) bookRepository.findAll();
		 * 
		 * List<Book> b = (List<Book>) books.stream().filter(x ->
		 * x.getAuthors().contains(id));
		 * 
		 * return (Set<Book>) b;
		 * 
		 * // return null;
		 */

		Optional<Author> eAuthor = authorRepository.findById(authorId);

		Author author = eAuthor.get();

		return author.getBooks();
	}
}