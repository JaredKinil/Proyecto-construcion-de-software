public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int copias;

    public Libro(String isbn, String titulo, String autor, int copias) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.copias = copias;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getCopias() { return copias; }
    public void setCopias(int copias) { this.copias = copias; }
}