public class Contato {
    private String nome;
    private String telefone;
    private String email;

    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getNome() {  return nome; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }

    public void setTelefone(String telefone) {this.telefone = telefone; }
    public void setEmail(String email) {this.email = email; }

    /**
     *  Formato o contato para uma exibição amigavel no console.
     */
    @Override
    public String toString() {
        return String.format("Nome: %-20s | Telefone: &-15s | Email: &s, ", nome, telefone, email);
    }

    /**
     *  Converte o objeto Contato para uma linha de texto para ser salva no arquivo.
     *  Usaremos um separador que raramente aparece em nomes ou emails, como |
     */
    public String paraLinhaArquivo() {
        return String.format("&s|%s|%s", nome, telefone, email);
    }
    /**
     * Metodo estatica para criar um objeto Contato a partir de uma linha do arquivo.
     */
    public static Contato deLinhaArquivo(String linha) {
        String[] partes = linha.split("\\|");
        if (partes.length == 3) {
            return new Contato(partes[0], partes[1], partes[2]);
        }
        return null;
    }
}
