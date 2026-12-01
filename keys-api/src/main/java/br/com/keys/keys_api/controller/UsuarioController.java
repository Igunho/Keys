package br.com.keys.keys_api.controller;


import br.com.keys.keys_api.model.dto.FindAllUSersResponse;
import br.com.keys.keys_api.model.dto.FindUserByIdResponse;
import br.com.keys.keys_api.model.dto.UpdateUserRequest;
import br.com.keys.keys_api.model.dto.UpdateUserResponse;
import br.com.keys.keys_api.service.UsuarioService;
import br.com.keys.keys_api.model.dto.UpdateUserPasswordRequest;
import br.com.keys.keys_api.model.dto.FIndAuthenticatedUserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

@RestController
@RequestMapping("/api/")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping("/usuarios")
    public ResponseEntity<List<FindAllUSersResponse>> findAllUsers(@RequestHeader("Authorization") String token) {
        List<FindAllUSersResponse> listaUsuarios = this.usuarioService.buscarTodosUsuarios(token);
        return ResponseEntity.status(200).body(listaUsuarios);
    }

    @GetMapping("/usuarios/{id}")
    public ResponseEntity<FindUserByIdResponse> findUserById(@PathVariable("id") String id) {
        FindUserByIdResponse findUserByIdResponse = this.usuarioService.buscarUsuarioPorId(id);
        return ResponseEntity.status(200).body(findUserByIdResponse);
    }

    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable("id") String id, @RequestHeader("Authorization") String token) //só adm deleta
    {
        this.usuarioService.deletarUsuario(id, token);
        return ResponseEntity.noContent().build(); //retorna status 204 = no content, mas ação feita com sucesso
    }

    @PatchMapping("/usuarios/{id}")
    public ResponseEntity<UpdateUserResponse> updateUserById(@PathVariable("id") String id, @RequestBody UpdateUserRequest updateUserRequest, @RequestHeader("Authorization") String token) {
        UpdateUserResponse updateUserResponse = this.usuarioService.atualizarInformacoesUsuario(id, updateUserRequest, token);
        return ResponseEntity.status(200).body(updateUserResponse);
    }

    @PatchMapping("/usuarios/senha/{id}")
    public ResponseEntity<Void> updateUserPassword(@PathVariable("id") String id, @Valid @RequestBody UpdateUserPasswordRequest updateUserPasswordRequest, @RequestHeader("Authorization") String token) {
        this.usuarioService.atualizarSenhaUsuario(updateUserPasswordRequest, id, token);
        return ResponseEntity.noContent().build();
    }

    //Eu precisava de algo pra conseguir os dados do usuário logado no mobile, minha solução foi isso aqui
    @GetMapping("/usuario/perfil")
    public ResponseEntity<FIndAuthenticatedUserResponse> findAuthenticatedUser(@RequestHeader("Authorization") String token) {
        FIndAuthenticatedUserResponse findAuthenticatedUserResponse = usuarioService.buscarUsuarioLogado(token);

        return ResponseEntity.status(200).body(findAuthenticatedUserResponse);
    }
}
