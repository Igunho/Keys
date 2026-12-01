package br.com.keys.keys_api.controller;

import br.com.keys.keys_api.model.dto.CreateEnterpriseRequestDTO;
import br.com.keys.keys_api.model.dto.CreateEnterpriseResponseDTO;
import br.com.keys.keys_api.service.EmpresaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class EmpresaController {

    private final EmpresaService empresaService;

    @PostMapping("/empresa")
    public ResponseEntity<CreateEnterpriseResponseDTO> createEnterprise(@Valid @RequestBody CreateEnterpriseRequestDTO createEnterpriseRequest) {
        CreateEnterpriseResponseDTO createEnterpriseResponse = this.empresaService.criarEmpresa(createEnterpriseRequest);
        return ResponseEntity.status(201).body(createEnterpriseResponse);
    }

    @DeleteMapping("/empresa")

    public ResponseEntity<Void> deleteEnterprise(@RequestParam(name = "cnpj", required = true) String cnpj) {
        this.empresaService.deletarEmpresa(cnpj);
        return ResponseEntity.noContent().build();
    }
}
