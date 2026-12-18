
classDiagram
direction TB

class KRSFacade {
  -CekTagihanUKT cekUKT
  -CekPrasyarat cekPrasyarat
  -CekKuotaKelas cekKuota
  -PenyimpananKRS penyimpanan
  -RegistryLayanan registry
  +isiKRS(mahasiswa, mataKuliah, namaBank, namaKanal, tujuanNotifikasi) HasilKRS
}

class RegistryLayanan {
  -Map daftarBank
  -Map daftarNotifikasi
  +daftarkanBank(nama, adapter)
  +ambilBank(nama) PembayaranTarget
  +daftarkanNotifikasi(nama, adapter)
  +ambilNotifikasi(nama) NotifikasiTarget
}

class PembayaranTarget {
  <<interface>>
  +bayar(tagihan) HasilPembayaran
  +batalkan(kodeTransaksi) boolean
  +namaBank() String
}

class NotifikasiTarget {
  <<interface>>
  +kirim(tujuan, pesan)
  +namaKanal() String
}

class BankBNIAdapter
class BankBRIAdapter
class BankMandiriAdapter
class BankDanamonAdapter

class WhatsAppAdapter
class SMSAdapter
class EmailAdapter

class BankBNILegacy
class BankBRILegacy
class BankMandiriLegacy
class BankDanamonLegacy

class GatewayWhatsApp
class GatewaySMS
class GatewayEmail

class CekTagihanUKT
class CekPrasyarat
class CekKuotaKelas
class PenyimpananKRS

class Mahasiswa
class MataKuliah
class TagihanUKT
class HasilPembayaran
class HasilKRS
class KRS

PembayaranTarget <|.. BankBNIAdapter
PembayaranTarget <|.. BankBRIAdapter
PembayaranTarget <|.. BankMandiriAdapter
PembayaranTarget <|.. BankDanamonAdapter

NotifikasiTarget <|.. WhatsAppAdapter
NotifikasiTarget <|.. SMSAdapter
NotifikasiTarget <|.. EmailAdapter

BankBNIAdapter --> BankBNILegacy
BankBRIAdapter --> BankBRILegacy
BankMandiriAdapter --> BankMandiriLegacy
BankDanamonAdapter --> BankDanamonLegacy

WhatsAppAdapter --> GatewayWhatsApp
SMSAdapter --> GatewaySMS
EmailAdapter --> GatewayEmail

KRSFacade --> CekTagihanUKT
KRSFacade --> CekPrasyarat
KRSFacade --> CekKuotaKelas
KRSFacade --> PenyimpananKRS
KRSFacade --> RegistryLayanan

RegistryLayanan --> PembayaranTarget
RegistryLayanan --> NotifikasiTarget

KRSFacade --> Mahasiswa
KRSFacade --> MataKuliah
KRSFacade --> HasilKRS
KRSFacade --> KRS
