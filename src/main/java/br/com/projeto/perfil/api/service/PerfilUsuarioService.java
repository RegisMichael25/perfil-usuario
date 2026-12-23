package br.com.projeto.perfil.api.service;

import br.com.projeto.perfil.api.model.PerfilUsuario;
import br.com.projeto.perfil.api.repository.PerfilUsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

/**
 * @author pedrovictor
 * @since 2025-05-19
 */

@Service
@AllArgsConstructor
public class PerfilUsuarioService {

    @Autowired
    private PerfilUsuarioRepository perfilUsuarioRepository;

    @Transactional
    public PerfilUsuario create(PerfilUsuario perfilUsuario)
    {
        return perfilUsuarioRepository.saveAndFlush(perfilUsuario);
    }

    public List<PerfilUsuario> findAll()
    {
        return perfilUsuarioRepository.findAll();
    }

    public PerfilUsuario findById(UUID id)
    {
        return perfilUsuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Perfil não encontrado com o ID: " + id));
    }

    @Transactional
    public void update(UUID id, PerfilUsuario perfilUsuarioUpdate)
    {
        PerfilUsuario perfilUsuarioDB = findById(id);
        verifyPerfil(perfilUsuarioDB, perfilUsuarioUpdate);

    }

    @Transactional
    public void delete(UUID id){ perfilUsuarioRepository.deleteById(id);}

    public void verifyPerfil(PerfilUsuario updated, PerfilUsuario update) {
        updated.getNome()

    }
}
