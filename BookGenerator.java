import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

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

  public List<Book> makeBooks(String fileName) throws FileNotFoundException {
    Scanner scanner = new Scanner(new File(fileName));
    List<Book> books = new ArrayList<>();
    while (scanner.hasNextLine()) {
      String line = scanner.nextLine();
      String[] chunks = line.split(",");
      try {
        books.add(new Book(chunks[0].trim(), chunks[1].trim(), Integer.parseInt(chunks[2].trim()), Integer.parseInt(chunks[3].trim())));
      } catch (NumberFormatException _) {}
    }
    return books;
  }

  public void makeBookFile(String fileName, List<Book> books) {
    File file = new File(fileName);
    try {
      if (file.exists()) {
        return;
      }
      file.createNewFile();
      FileWriter fileWriter = new FileWriter(file);
      for (Book book: books) {
        fileWriter.append(book.getName());
        fileWriter.append(", ");
        fileWriter.append(book.getAuthor());
        fileWriter.append(", ");
        fileWriter.append(book.getHeight().toString());
        fileWriter.append(", ");
        fileWriter.append(book.getWidth().toString());
        fileWriter.append("\n");
      }
      fileWriter.close();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  public void makeBookFile(String fileName) {
    makeBookFile(fileName, makeBooks());
  }
}
