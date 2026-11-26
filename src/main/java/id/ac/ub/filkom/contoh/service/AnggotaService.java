package id.ac.ub.filkom.contoh.service;

import id.ac.ub.filkom.contoh.entity.Anggota;
import id.ac.ub.filkom.contoh.repository.AnggotaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Service: logika untuk fitur anggota. */
@Service
public class AnggotaService {

    private final AnggotaRepository anggotaRepository;

    public AnggotaService(AnggotaRepository anggotaRepository) {
        this.anggotaRepository = anggotaRepository;
    }

    public List<Anggota> lihatSemuaAnggota() {
        return anggotaRepository.findAll();
    }

    public Anggota tambahAnggota(String idAnggota, String nama, int batasPinjam) {
        if (idAnggota == null || idAnggota.isBlank() || nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("ID dan nama anggota wajib diisi");
        }
        if (batasPinjam < 1) {
            throw new IllegalArgumentException("Batas pinjam minimal 1 buku");
        }
        String id = idAnggota.trim();
        if (anggotaRepository.existsById(id)) {
            throw new IllegalArgumentException("ID anggota " + id + " sudah dipakai");
        }
        return anggotaRepository.save(new Anggota(id, nama.trim(), batasPinjam));
    }
}