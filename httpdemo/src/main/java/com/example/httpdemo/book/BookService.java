package com.example.httpdemo.book;

import com.example.httpdemo.author.Author;
import com.example.httpdemo.author.AuthorService;
import com.example.httpdemo.exception.ResourceNotFoundException;
import com.example.httpdemo.service.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class BookService
{
    public final static String RESOURCE_NOT_FOUND_BY_ID_EXCEPTION_MESSAGE = "The book with id %d could not be found.";

    @Autowired
    private BookMapper mapper;
    @Autowired
    private MainService mainService;
    @Autowired
    private AuthorService authorService;
    @Autowired
    private BookRepository bookRepository;

    public URI create(BookDTO bookDto)
    {
        return getLocation(createBook(bookDto));
    }

    public Book createBook(BookDTO bookDto)
    {
        Book newBook = mapper.toEntity(bookDto);

        Author author = authorService.findById(newBook.getAuthor().getId());
        newBook.setAuthor(author);

        return bookRepository.save(newBook);
    }

    public URI createAsynchronous(BookDTO bookDto)
    {
        Book book = createBook(bookDto);

        CompletableFuture.runAsync(() -> {
            // Perform non-result producing task
            try
            {
                Thread.sleep(5000L);    // simulate some heavy lifting~
                System.out.println("Task executed asynchronously");
                book.setTitle(book.getTitle() + " with async processing");
                bookRepository.save(book);
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        });

        return getLocation(book);   // dennoch direkt antworten und die Location der Ressource rausgeben
    }

    public URI getLocation(Book book)
    {
        return mainService.getLocation(book);
    }

    public BookDTO getById(Long id)
    {
        return mapper.toDto(findById(id));
    }

    public List<BookDTO> getAll()
    {
        return bookRepository.findAll()
                .stream().map(book -> mapper.toDto(book))
                .toList();
    }

    public List<BookDTO> getAllByAuthorId(Long authorId)
    {
        if (!authorService.existsById(authorId))
        {
            throw new ResourceNotFoundException(String.format(AuthorService.RESOURCE_NOT_FOUND_BY_ID_EXCEPTION_MESSAGE, authorId));
        }
        return bookRepository.findByAuthorId(authorId)
                .stream()
                .map(book -> mapper.toDto(book))
                .toList();
    }

    private Book findById(Long id)
    {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(RESOURCE_NOT_FOUND_BY_ID_EXCEPTION_MESSAGE, id)));
    }

    public void update(Long id, BookDTO bookDto)
    {
        Book bookToUpdate = findById(id);
        Book updatedBook = mergeWithDto(bookToUpdate, bookDto);
        bookRepository.save(updatedBook);
    }

    private Book mergeWithDto(Book bookToUpdate, BookDTO bookDto)
    {
        bookToUpdate.setTitle(bookDto.title());
        return bookToUpdate;
    }

    public void delete(Long id)
    {
        Book bookToDelete = findById(id);
        bookRepository.delete(bookToDelete);
    }
}