package com.centauro.aplication;

import java.util.List;
import java.util.UUID;

import com.centauro.entity.Pessoa;
import com.centauro.repository.RepositoryPessoas;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;

@Path("/pessoas")
public class PessoasResouce {

  @Inject
  private RepositoryPessoas repositoryPessoas;

  @POST
  @Transactional
  public Pessoa criarPessoa(@Valid Pessoa pessoa) {
    repositoryPessoas.persist(pessoa);
    return pessoa;
  }

  @GET
  @Path("/{id}")
  public Pessoa getPessoa(@PathParam("id") UUID id) {
    return repositoryPessoas.findById(id);
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public void deletarPessoa(@PathParam("id") UUID id) {
    repositoryPessoas.deleteById(id);
  }

  @PUT
  @Path("/{id}")
  @Transactional
  public Pessoa atualizarPessoa(@PathParam("id") UUID id, Pessoa pessoaAtualizada) {
    Pessoa pessoa = repositoryPessoas.findById(id);
    if (pessoa != null) {
      pessoa.setNome(pessoaAtualizada.getNome());
      pessoa.setEmail(pessoaAtualizada.getEmail());
      pessoa.setDataNascimento(pessoaAtualizada.getDataNascimento());
      repositoryPessoas.persist(pessoa);
    }
    return pessoa;
  }

  @GET
  public List<Pessoa> listarPessoas(
      @QueryParam("page") @DefaultValue("0") int page,
      @QueryParam("size") @DefaultValue("10") int size) {
    return repositoryPessoas.findAll().page(page, size).list();
  }
}
