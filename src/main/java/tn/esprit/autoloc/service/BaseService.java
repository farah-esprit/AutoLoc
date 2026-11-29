package tn.esprit.autoloc.service;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

/**
 * Logique CRUD commune. Chaque service concret fournit seulement :
 *  - newEntity() : creation d'une entite vide
 *  - fill()      : DTO -> entite (resolution des relations par id)
 *  - toDto()     : entite -> DTO
 */
@Transactional(readOnly = true)
public abstract class BaseService<E, D> {

    private final JpaRepository<E, Long> repository;
    private final String label;

    protected BaseService(JpaRepository<E, Long> repository, String label) {
        this.repository = repository;
        this.label = label;
    }

    protected abstract E newEntity();

    protected abstract void fill(E entity, D dto);

    protected abstract D toDto(E entity);

    protected static <T> T getOrThrow(CrudRepository<T, Long> repo, Long id, String label) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException(label, id));
    }

    public List<D> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    public D findById(Long id) {
        return toDto(getOrThrow(repository, id, label));
    }

    @Transactional
    public D create(D dto) {
        E entity = newEntity();
        fill(entity, dto);
        return toDto(repository.saveAndFlush(entity));
    }

    @Transactional
    public D update(Long id, D dto) {
        E entity = getOrThrow(repository, id, label);
        fill(entity, dto);
        return toDto(repository.saveAndFlush(entity));
    }

    @Transactional
    public void delete(Long id) {
        E entity = getOrThrow(repository, id, label);
        repository.delete(entity);
        repository.flush();
    }
}
