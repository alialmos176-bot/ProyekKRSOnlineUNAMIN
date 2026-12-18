sequenceDiagram
    actor M as Mahasiswa
    participant F as KRSFacade
    participant U as CekTagihanUKT
    participant P as CekPrasyarat
    participant Q as CekKuotaKelas
    participant R as RegistryLayanan
    participant A as BankAdapter
    participant B as BankLegacy
    participant S as PenyimpananKRS
    participant N as NotifikasiAdapter

    M->>F: isiKRS(data mahasiswa, mata kuliah)
    F->>U: periksa(mahasiswa)
    U-->>F: Data tagihan UKT

    F->>P: periksa(mahasiswa, mata kuliah)
    P-->>F: Prasyarat valid

    loop Setiap mata kuliah
        F->>Q: pesan(mata kuliah)
        Q-->>F: Kuota berhasil dipesan
    end

    F->>R: ambilBank(namaBank)
    R-->>F: PembayaranTarget

    F->>A: bayar(tagihan)
    A->>B: Proses pembayaran
    B-->>A: Hasil pembayaran
    A-->>F: HasilPembayaran berhasil

    F->>S: simpan(data KRS)
    S-->>F: Data berhasil disimpan

    F->>R: ambilNotifikasi(namaKanal)
    R-->>F: NotifikasiTarget

    F->>N: kirim(tujuan, pesan)
    N-->>F: Notifikasi dikirim

    F-->>M: Pengisian KRS berhasil