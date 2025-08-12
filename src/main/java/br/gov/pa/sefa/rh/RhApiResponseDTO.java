package br.gov.pa.sefa.rh;

import java.util.Date;
import java.util.List;

public class RhApiResponseDTO {
    private String matricula;
    private String nome;
    private String usuarioLDAP;
    private String email;
    private TipoColaborador tipoColaborador;
    private Date dataNascimento;
    private Sexo sexo;
    private TipoDocumento tipoDocumento;
    private String numeroDocumento;
    private List<VinculoFuncionarioDTO> vinculos;

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getUsuarioLDAP() {
        return usuarioLDAP;
    }

    public void setUsuarioLDAP(String usuarioLDAP) {
        this.usuarioLDAP = usuarioLDAP;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TipoColaborador getTipoColaborador() {
        return tipoColaborador;
    }

    public void setTipoColaborador(TipoColaborador tipoColaborador) {
        this.tipoColaborador = tipoColaborador;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public List<VinculoFuncionarioDTO> getVinculos() {
        return vinculos;
    }

    public void setVinculos(List<VinculoFuncionarioDTO> vinculos) {
        this.vinculos = vinculos;
    }
}
