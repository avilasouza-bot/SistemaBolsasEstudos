package bolsasestudos;

public class BolsaEstudo
package bolsasestudos;

import java.util.List;

public interface SistemaBolsa {

    void cadastrarBolsa(BolsaEstudo bolsa)
            throws Exception;

    List<BolsaEstudo> listarBolsas();

    BolsaEstudo buscarBolsa(int codigo)
            throws Exception;

    boolean excluirBolsa(int codigo);
}
{
}
