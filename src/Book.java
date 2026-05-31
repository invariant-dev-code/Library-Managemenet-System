public class Book {
    private int id;
    private String title;
    private boolean borrowed = false;

    public Book(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    void showBook() {
        System.out.println("Book ID: " + id);
        System.out.println("Book Title: " + title);

        if (borrowed) {
            System.out.println("Status: Borrowed");
        } else {
            System.out.println("Status: Available");
        }

        System.out.println("----------------------");
    }
}
