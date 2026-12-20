# Roadmap pemisahan Void Client dari fitur port Meteor

Tujuan: menghapus fitur dan kode hasil port Meteor Client dari Void Client, mempertahankan fitur yang dibuat khusus untuk Void, lalu memastikan semua versi yang didukung tetap bisa dibangun. Penghapusan dilakukan per lapisan agar dependensi dan regresi terlihat sebelum pekerjaan berikutnya dimulai.

## Aturan pelaksanaan

- Jangan menghapus file hanya berdasarkan nama paket. Telusuri asal kode, pemanggil, mixin, resource, serta perilaku yang masih dibutuhkan fitur Void.
- Fitur Void yang saat ini bergantung pada implementasi Meteor tidak otomatis dianggap kode Meteor. Pisahkan implementasinya terlebih dahulu bila masih termasuk fitur Void yang ingin dipertahankan; bila tidak, hapus fitur tersebut dan dokumentasinya secara konsisten.
- Pertahankan atribusi dan kewajiban lisensi untuk materi turunan yang masih tersisa. Hapus atribusi hanya setelah kode/resource terkait benar-benar sudah tidak ada dan kewajiban lisensinya sudah diperiksa.
- Tiap fase harus lolos pemeriksaan statis yang relevan dan `./gradlew build` untuk konfigurasi Stonecutter sebelum berlanjut.
- Uji GitHub Actions pada branch kerja yang sama setelah perubahan didorong. Jangan menganggap pemanggilan workflow terhadap commit lama sebagai pengujian perubahan lokal.

## Tahapan

### Fase 0 — Pemetaan dan baseline

- [x] Petakan paket hasil port, dependensi, pemeriksaan lisensi CI, serta bagian README yang menyebut Meteor/Baritone.
- [x] Catat baseline build dan status workflow GitHub pada branch ini.
- [x] Buat inventaris awal fitur berdasarkan asalnya: Void, hasil port, dan komponen campuran yang perlu diputuskan saat refactor. Rincian: [METEOR-REMOVAL-INVENTORY.md](METEOR-REMOVAL-INVENTORY.md).

Build baseline GitHub Actions pada commit `94ff1f0` berhasil (run `50571027559`). Audit matrix masih berjalan saat roadmap dicatat (run `50571027628`). Build lokal tidak dapat dijalankan di sandbox karena Java tidak terpasang.

### Fase 1 — Lepas fitur port dari UI dan pendaftaran fitur

- [x] Identifikasi awal: modul port terdaftar di enam kategori; peta dependensi ada di [inventaris](METEOR-REMOVAL-INVENTORY.md).
- [x] Combat tidak lagi didaftarkan lewat `Modules.init()`; dokumentasi sementara sudah diperbarui.
- [x] Player tidak lagi didaftarkan lewat `Modules.init()` dan command `fake-player` dilepas karena bergantung pada modul tersebut.
- [x] Movement tidak lagi didaftarkan lewat `Modules.init()` dan command `wasp` dilepas. `HighwayBuilder` dan hook input Sneak memakai lookup null-safe setelah modul Movement dilepas.
- [x] World tidak lagi didaftarkan lewat `Modules.init()`; dokumentasi untuk Excavator/Stash Finder disesuaikan. Hook terkait sudah memakai lookup null-safe.
- [x] Misc tidak lagi didaftarkan lewat `Modules.init()`; command `notebot` dan `swarm` dilepas, dokumentasi fitur yang ikut dinonaktifkan diperbarui.
- [x] Render tidak lagi didaftarkan lewat `Modules.init()`; hook kamera, item, nametag, dan Xray mengabaikan module yang sudah tidak terdaftar.
- [ ] Hilangkan fitur port lainnya dari pendaftaran dan kontrol tanpa mematikan tab/fitur Void yang masih valid.
- [ ] Rapikan kontrol dan README setelah seluruh fitur port tidak lagi tersedia.
- [x] Build semua target Minecraft setelah Combat dan Player dilepas (GitHub Actions run `50572233167` lulus).
- [x] Build semua target Minecraft setelah Movement dilepas dan konsumen langsung dibuat null-safe (GitHub Actions run `50583136521` lulus).

### Fase 2 — Hapus implementasi fitur port

- Hapus command, modul, sistem, HUD, pengelola akun, dukungan Starscript, integrasi Baritone, mixin, dan resource yang hanya dipakai fitur Meteor.
- Pindahkan atau ganti komponen bersama yang masih dibutuhkan fitur Void dengan implementasi Void, bukan salinan yang masih bergantung pada subsistem port.
- Hapus tekstur dan konfigurasi yang tidak lagi dirujuk.
- Jalankan audit referensi; tidak boleh ada fitur Meteor yang masih dapat diaktifkan lewat command, keybind, config lama, atau UI.

### Fase 3 — Bersihkan build, CI, dan atribusi

- Hapus dependensi Orbit/Starscript/Baritone serta repository Maven terkait jika tidak ada pemakai lagi.
- Ganti atau hapus pemeriksaan header Meteor di GitHub Actions sesuai kondisi sumber setelah fase 2.
- Perbarui `CREDITS.md`, resource metadata, dan dokumentasi lisensi dengan tetap memenuhi kewajiban atas materi turunan yang masih tersisa.
- Cari ulang nama paket, namespace, dan referensi Meteor di sumber, resource, konfigurasi build, skrip, serta README.

### Fase 4 — Dokumentasi dan verifikasi rilis

- Susun ulang README agar hanya menjelaskan fitur Void yang tersedia, dengan keybind, command, persyaratan, dan kompatibilitas yang terverifikasi.
- Jalankan `./gradlew build` untuk seluruh versi yang dikonfigurasi serta skrip guard/audit yang tersedia.
- Dorong perubahan ke branch `arena/a0350cf4-void-client`, tunggu workflow `build` dan `audit`, lalu perbaiki kegagalan sampai seluruh check relevan lulus.

## Definisi selesai

- Tidak ada fitur port Meteor/fitur Baritone yang dapat dipakai dari Void Client.
- Fitur yang dipertahankan berjalan tanpa subsistem hasil port Meteor.
- README, CREDITS, dependensi, source, resource, dan pemeriksaan CI konsisten dengan isi mod.
- Build lokal dan GitHub Actions lulus untuk seluruh target yang didukung.

## Catatan status

Roadmap dibuat pada branch `arena/a0350cf4-void-client`. Fase implementasi belum dimulai. Fase 0 perlu dilengkapi dengan hasil baseline dan inventaris sebelum penghapusan kode dimulai.
