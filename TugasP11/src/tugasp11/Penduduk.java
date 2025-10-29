/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugasp11;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author ANANDA AYU KARTIKA S
 */
@Entity
@Table(name = "penduduk")
@NamedQueries({
    @NamedQuery(name = "Penduduk.findAll", query = "SELECT p FROM Penduduk p"),
    @NamedQuery(name = "Penduduk.findByNip", query = "SELECT p FROM Penduduk p WHERE p.nip = :nip"),
    @NamedQuery(name = "Penduduk.findByNama", query = "SELECT p FROM Penduduk p WHERE p.nama = :nama"),
    @NamedQuery(name = "Penduduk.findByKelamin", query = "SELECT p FROM Penduduk p WHERE p.kelamin = :kelamin"),
    @NamedQuery(name = "Penduduk.findByPekerjaan", query = "SELECT p FROM Penduduk p WHERE p.pekerjaan = :pekerjaan"),
    @NamedQuery(name = "Penduduk.findByAlamat", query = "SELECT p FROM Penduduk p WHERE p.alamat = :alamat")})
public class Penduduk implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "nip")
    private String nip;
    @Basic(optional = false)
    @Column(name = "nama")
    private String nama;
    @Basic(optional = false)
    @Column(name = "kelamin")
    private String kelamin;
    @Column(name = "pekerjaan")
    private String pekerjaan;
    @Column(name = "alamat")
    private String alamat;

    public Penduduk() {
    }

    public Penduduk(String nip) {
        this.nip = nip;
    }

    public Penduduk(String nip, String nama, String kelamin) {
        this.nip = nip;
        this.nama = nama;
        this.kelamin = kelamin;
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKelamin() {
        return kelamin;
    }

    public void setKelamin(String kelamin) {
        this.kelamin = kelamin;
    }

    public String getPekerjaan() {
        return pekerjaan;
    }

    public void setPekerjaan(String pekerjaan) {
        this.pekerjaan = pekerjaan;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (nip != null ? nip.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Penduduk)) {
            return false;
        }
        Penduduk other = (Penduduk) object;
        if ((this.nip == null && other.nip != null) || (this.nip != null && !this.nip.equals(other.nip))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "tugasp11.Penduduk[ nip=" + nip + " ]";
    }
    
}
