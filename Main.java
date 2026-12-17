void main() {
  BookGenerator bookGenerator = new BookGenerator();
  List<Book> books = bookGenerator.makeBooks();

  BookAlgo bookAlgoDiscount = new BookAlgo(books, 10, 2);
  bookAlgoDiscount.solve();
  Bookshelf bookshelfD = bookAlgoDiscount.makeBookshelf();
  bookshelfD.writeToFile("testAuthor");

  BookAlgo bookAlgoNorm = new BookAlgo(books, 10, 0);
  bookAlgoNorm.solve();
  Bookshelf bookshelfN = bookAlgoNorm.makeBookshelf();
  bookshelfN.writeToFile("testNormal");

  BookAlgo bookAlgoXtreme = new BookAlgo(books, 10, 500);
  bookAlgoXtreme.solve();
  Bookshelf bookshelfX = bookAlgoXtreme.makeBookshelf();
  bookshelfX.writeToFile("testXtreme");
}