package padroescriacao.singleton;

public class SessaoUsuario {
    private SessaoUsuario() {};
    private static SessaoUsuario instance = new SessaoUsuario();
    public static SessaoUsuario getInstance() {
        return instance;
    }
    private String nomeUsuario;
    private String token;
    private String nivelAcesso;
    public String getNomeUsuario() {
        return nomeUsuario;
    }
    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }
    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }
    public String getNivelAcesso() {
        return nivelAcesso;
    }
    public void setNivelAcesso(String nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }
}