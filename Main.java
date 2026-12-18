void main() {
  BookGenerator bookGenerator = new BookGenerator();
  try {
    String fileName = "InputFile";
    bookGenerator.makeBookFile(fileName);  //makes InputFile and adds books if InputFile doesn't exist
    List<Book> books = bookGenerator.makeBooks(fileName); //gets books from file

    BookAlgo bookAlgoDiscount = new BookAlgo(books, 15, 2);
    bookAlgoDiscount.solve();
    Bookshelf bookshelfD = bookAlgoDiscount.makeBookshelf();
    bookshelfD.writeToFile("WithAuthorDiscount");

    BookAlgo bookAlgoNorm = new BookAlgo(books, 15, 0);
    bookAlgoNorm.solve();
    Bookshelf bookshelfN = bookAlgoNorm.makeBookshelf();
    bookshelfN.writeToFile("WithoutAuthorDiscount");

    BookAlgo bookAlgoXtreme = new BookAlgo(books, 15, 500);
    bookAlgoXtreme.solve();
    Bookshelf bookshelfX = bookAlgoXtreme.makeBookshelf();
    bookshelfX.writeToFile("WithMassiveAuthorDiscount");
  } catch (FileNotFoundException e) {
    throw new RuntimeException(e);
  }



}