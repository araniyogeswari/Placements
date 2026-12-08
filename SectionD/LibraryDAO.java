import java.sql.*;
import java.util.ArrayList;

public class LibraryDAO {
    private String url = "jdbc:mysql://localhost:3306/library_db";
    private String username = "root";
    private String password = "your_password";

    public ArrayList<Book> getAllBooks() throws Exception {
        ArrayList<Book> books = new ArrayList<>();

        try (Connection con = DriverManager.getConnection(url, username, password);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM books")) {

            while (rs.next()) {
                books.add(new Book(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getInt("available_copies")
                ));
            }
        }

        return books;
    }

    public void insertBook(Book b) throws Exception {
        String sql = "INSERT INTO books(book_name,author,price,available_copies) VALUES(?,?,?,?)";

        try (Connection con = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, b.getName());
            ps.setString(2, b.getAuthor());
            ps.setDouble(3, b.getPrice());
            ps.setInt(4, b.getAvailableCopies());

            ps.executeUpdate();
        }
    }

    public boolean updateAvailability(int id, int copies) throws Exception {
        if (copies < 0)
            throw new IllegalArgumentException("Copies cannot be negative");

        String sql = "UPDATE books SET available_copies=? WHERE book_id=?";

        try (Connection con = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, copies);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteBook(int id) throws Exception {
        String sql = "DELETE FROM books WHERE book_id=?";

        try (Connection con = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}