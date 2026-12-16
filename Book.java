public class Book implements Comparable{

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
    return name + ", by " + author;
  }

  @Override
  public int compareTo(Object o) {
    try{
      Book obj = (Book) o;
      int authorComparison = author.compareTo(obj.getAuthor());
      if(authorComparison != 0) {
        return authorComparison;
      }
      int nameComparison = name.compareTo(obj.getName());
      if(nameComparison != 0) {
        return authorComparison;
      }
      if(height - obj.getHeight() != 0) {
        return height - obj.getHeight();
      }
      if(width - obj.width != 0) {
        return width - obj.width;
      }
      return 0;
    } catch (ClassCastException e) {
      throw new ClassCastException();
    } catch (NullPointerException e) {
      throw new NullPointerException();
    }
  }
}