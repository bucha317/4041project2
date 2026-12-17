public class Book implements Comparable<Book>{

  private String name;
  private String author;
  private int height;
  private int width;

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
    return name + ", by " + author + ", Height: " + height;
  }

  /**
   *
   * Note: this class has a natural ordering that is inconsistent with equals.
   * (Only sorts by author name, not anything else)
   *
   * @param o
   * @return
   */
  @Override
  public int compareTo(Book o) {
    try{
      return author.compareTo(o.getAuthor());
//      int authorComparison = author.compareTo(o.getAuthor());
//      if(authorComparison != 0) {
//      return authorComparison;
//      }
//      int nameComparison = name.compareTo(o.getName());
//      if(nameComparison != 0) {
//        return authorComparison;
//      }
//      if(height - o.getHeight() != 0) {
//        return height - o.getHeight();
//      }
//      if(width - o.width != 0) {
//        return width - o.width;
//      }
//      return 0;
    } catch (ClassCastException e) {
      throw new ClassCastException();
    } catch (NullPointerException e) {
      throw new NullPointerException();
    }
  }

}