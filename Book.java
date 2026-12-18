public class Book implements Comparable<Book>{

  private String name;
  private String author;
  private int height;
  private int width;

  /**
   * Constructor for Book.
   *
   * @param name book title
   * @param author book author
   * @param height height of book
   * @param width width of book
   */
  public Book(String name, String author, int height, int width) {
    this.name = name;
    this.author = author;
    this.height = height;
    this.width = width;
  }

  public String getName() {
    return name;
  }

  public String getAuthor() {
    return author;
  }

  public Integer getHeight() {
    return height;
  }

  public Integer getWidth() {
    return width;
  }

  @Override
  public boolean equals(Object obj) {
    if(!(obj instanceof Book)) {
      return false;
    }
    return
        ((Book) obj).getName().equals(name)
        && ((Book) obj).getAuthor().equals(author)
        && ((Book) obj).getHeight() == height
        && ((Book) obj).getWidth() == width;
  }

  @Override
  public String toString() {
    return name + " by " + author;
  }

  /**
   * Compares this book to another.
   * Note: this class has a natural ordering that is inconsistent with equals.
   * (Only sorts by author name, not anything else)
   *
   * @param o the book to compare to
   * @return a negative integer, zero, or a positive integer as this book is less than, equal to, or greater than the specified book.
   */
  @Override
  public int compareTo(Book o) {
    try{
      return author.compareTo(o.getAuthor());
    } catch (ClassCastException e) {
      throw new ClassCastException();
    } catch (NullPointerException e) {
      throw new NullPointerException();
    }
  }

  /**
   * Provides extra height and width info compared to toString.
   *
   * @return string formated as: "name (height,width) author"
   */
  public String getExtraStringInfo() {
    return name + " (" + height + "," + width + ") by " + author;
  }
}