import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BookGenerator {
  private Random rand;
  private static final String[] authors = {"Alice", "Bob", "Carol", "Dan", "Erin", "Frank"}; //TODO get more authors. add last names?
  private static final String[] bookNames =
      {"The", "Final", "Sting", "Winter", "Window", "A", "Spring", "Judgment", "Summer", "Fall",
      "Birds", "Hero", "Path", "Night", "Amazing", "Apprentice", "Wind", "Golden", "Eyes", "Jewel",
      "Magician", "Star", "Sword", "Silence", "Dagger", "Dragon", "Dark", "Earth", "Fire", "Water",
      "Air", "Great", "Soul", "Valley", "Mountain", "River", "Ocean", "Plains", "Forest", "Day", "Jade",
      "War", "Ice", "Sand", "Desert", "Sun", "Glass", "City", "Hill", "Clock", "Mist", "Silver", "Steel"
      };


  BookGenerator() {
    rand = new Random();
  }

  public List<Book> makeBooks() {
    return makeBooks(rand.nextInt(30,50), 1,5,1,5);
  }

  public List<Book> makeBooks(int numberOfBooks, int minHeight, int maxHeight, int minWidth, int maxWidth) {
    List<Book> books = new ArrayList<>(numberOfBooks);

    int booksForAuthor = rand.nextInt(1, numberOfBooks / authors.length + 2);
    int authorNum = 0;
    for (int i = 0; i < numberOfBooks; i++) {
      if(booksForAuthor == 0) {
        booksForAuthor = rand.nextInt(1, numberOfBooks / authors.length +2);
        authorNum++;
        if(authorNum == authors.length) {
          authorNum = 0;
        }
      }
      booksForAuthor--;
      books.add(makeBook(authors[authorNum], minHeight, maxHeight, minWidth, maxWidth));
    }
    return books;
  }

  private Book makeBook(String author, int minHeight, int maxHeight, int minWidth, int maxWidth) {
    return new Book(
        bookNames[rand.nextInt(bookNames.length)] + " " + bookNames[rand.nextInt(bookNames.length)],
        author,
        rand.nextInt(minHeight, maxHeight),
        rand.nextInt(minWidth,maxWidth)
    );
  }
}
