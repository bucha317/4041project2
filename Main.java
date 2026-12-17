void main() {
  BookGenerator bookGenerator = new BookGenerator();
  List<Book> books = bookGenerator.makeBooks();
  new BookAlgo(books, 10, 1);
}