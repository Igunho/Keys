import br.com.keys.keys_api.exception.EmpresaInexistenteException;
import br.com.keys.keys_api.model.dto.CreateEnterpriseRequestDTO;
import br.com.keys.keys_api.model.dto.CreateEnterpriseResponseDTO;
import br.com.keys.keys_api.model.entity.EmpresaEntity;
import br.com.keys.keys_api.repository.EmpresaRepository;
import br.com.keys.keys_api.service.EmpresaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmpresaServiceTest {
    @Mock
    EmpresaRepository empresaRepository;
    @InjectMocks
    private EmpresaService empresaService;

    @Test
    public void CriarEmpresaComSucesso() {
        CreateEnterpriseRequestDTO request = new CreateEnterpriseRequestDTO("11222333000181", "Empresa Teste");
        //Resultado simulado da busca da empresa, que retorna como se a empresa não existisse (embora nesse caso nem exista mesmo)
        when(empresaRepository.findById("11222333000181")).thenReturn(Optional.empty());
        CreateEnterpriseResponseDTO resposta = empresaService.criarEmpresa(request);
        assertEquals("Empresa Teste", resposta.nm_empresa());

    }

    @Test
    public void DeletarEmpresaComSucesso() {
        String cnpj = "11222333000181";
        EmpresaEntity empresa = new EmpresaEntity();
        //Resultado simulado da busca da empresa, que retorna a exclusão da empresa
        when(empresaRepository.findById(cnpj)).thenReturn(Optional.of(empresa));empresaService.deletarEmpresa(cnpj);
    }

    @Test
    public void DeletarEmpresaInsucesso() {
        String cnpj = "11111111111111";
        when(empresaRepository.findById(cnpj)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> empresaService.encontrarEmpresa(cnpj));
    }

}