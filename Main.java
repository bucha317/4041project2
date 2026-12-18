void main() {
  BookGenerator bookGenerator = new BookGenerator();
  try {
    String fileName = "InputFile";
    bookGenerator.makeBookFile(fileName);  //makes InputFile and adds books if InputFile doesn't exist
    List<Book> books = bookGenerator.makeBooks(fileName); //gets books from file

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
  } catch (FileNotFoundException e) {
    throw new RuntimeException(e);
  }



}