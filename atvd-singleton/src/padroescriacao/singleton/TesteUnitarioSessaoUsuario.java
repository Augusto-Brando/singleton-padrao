package padroescriacao.singleton;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TesteUnitarioSessaoUsuario {

    @Test
    public void testInstanciaUnica() {
        SessaoUsuario instancia1 = SessaoUsuario.getInstance();
        SessaoUsuario instancia2 = SessaoUsuario.getInstance();
        assertSame(instancia1, instancia2);
    }

    @Test
    public void testSetNomeUsuario() {
        SessaoUsuario sessao = SessaoUsuario.getInstance();
        sessao.setNomeUsuario("joao");
        assertEquals("joao", sessao.getNomeUsuario());
    }

    @Test
    public void testSetToken() {
        SessaoUsuario sessao = SessaoUsuario.getInstance();
        sessao.setToken("abc123");
        assertEquals("abc123", sessao.getToken());
    }

    @Test
    public void testSetNivelAcesso() {
        SessaoUsuario sessao = SessaoUsuario.getInstance();
        sessao.setNivelAcesso("admin");
        assertEquals("admin", sessao.getNivelAcesso());
    }

    @Test
    public void testInstanciaCompartilhaEstado() {
        SessaoUsuario instancia1 = SessaoUsuario.getInstance();
        instancia1.setNomeUsuario("maria");

        SessaoUsuario instancia2 = SessaoUsuario.getInstance();
        assertEquals("maria", instancia2.getNomeUsuario());
    }
}