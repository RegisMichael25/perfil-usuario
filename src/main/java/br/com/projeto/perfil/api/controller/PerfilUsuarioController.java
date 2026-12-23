package br.com.projeto.perfil.api.controller;

import br.com.projeto.perfil.api.PerfilUsuarioApi;
import br.com.projeto.perfil.api.model.PerfilUsuario;
import br.com.projeto.perfil.api.model.PerfilUsuarioRequest;
import br.com.projeto.perfil.api.model.PerfilUsuarioResponse;
import br.com.projeto.perfil.api.service.PerfilUsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * @author Regis Michael
 * @since 2025-10-12
 */
@RestController
@RequestMapping("/perfil")
@AllArgsConstructor
public class PerfilUsuarioController implements PerfilUsuarioApi {

    @Autowired
    private final PerfilUsuarioService service;

    @Override
    public ResponseEntity<PerfilUsuarioResponse> createProfile(PerfilUsuarioRequest perfilUsuarioRequest) {
        PerfilUsuario perfilUsuario = new PerfilUsuario();
        perfilUsuario.setNome(perfilUsuarioRequest.getNome());
        perfilUsuario.setBio(perfilUsuarioRequest.getBio());
        perfilUsuario.setCodigo(perfilUsuarioRequest.getCodigo());
        perfilUsuario.setEmail(perfilUsuarioRequest.getEmail());
        perfilUsuario.setIdade(perfilUsuarioRequest.getIdade());
        perfilUsuario.setFormacaoAcademica(perfilUsuarioRequest.getFormacaoAcademica());
        perfilUsuario.setProfissao(perfilUsuarioRequest.getProfissao());
        perfilUsuario.setCaminhoImagem(perfilUsuarioRequest.getCaminhoImagem());

        PerfilUsuario perfilUsuarioSaved = service.create(perfilUsuario);

        PerfilUsuarioResponse response = new PerfilUsuarioResponse();
        response.setNome(perfilUsuarioSaved.getNome());
        response.setEmail(perfilUsuarioSaved.getEmail());
        response.setBio(perfilUsuarioSaved.getBio());
        response.setCodigo(perfilUsuarioSaved.getCodigo());
        response.setIdade(perfilUsuarioSaved.getIdade());
        response.setFormacaoAcademica(perfilUsuarioSaved.getFormacaoAcademica());
        response.setProfissao(perfilUsuarioSaved.getProfissao());
        response.setCaminhoImagem(perfilUsuarioSaved.getCaminhoImagem());

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(perfilUsuarioSaved.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @Override
    public ResponseEntity<List<PerfilUsuarioResponse>> listProfiles() {
        List<PerfilUsuario> perfis = service.findAll();

        List<PerfilUsuarioResponse> listResponse = perfis.stream().map(perfil -> {
            PerfilUsuarioResponse res = new PerfilUsuarioResponse();
            res.setNome(perfil.getNome());
            res.setEmail(perfil.getEmail());
            res.setBio(perfil.getBio());
            res.setCodigo(perfil.getCodigo());
            res.setIdade(perfil.getIdade());
            res.setFormacaoAcademica(perfil.getFormacaoAcademica());
            res.setProfissao(perfil.getProfissao());
            res.setCaminhoImagem(perfil.getCaminhoImagem());
            return res;
        }).toList();

        return ResponseEntity.ok(listResponse);
    }


}
