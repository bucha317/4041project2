void main() {
  BookGenerator bookGenerator = new BookGenerator();
  List<Book> books = bookGenerator.makeBooks();
  BookAlgo bookAlgo= new BookAlgo(books, 10, 3);
  bookAlgo.solve();
  Bookshelf bookshelf = bookAlgo.makeBookshelf();
  System.out.println(bookshelf);
}