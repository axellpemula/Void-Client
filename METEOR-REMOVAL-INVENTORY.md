# Inventaris pemisahan fitur port dan fitur Void

Pemetaan awal untuk [roadmap penghapusan Meteor](ROADMAP-METEOR-REMOVAL.md). Hitungan berdasarkan source tree saat commit `ebbe9cf`; jumlah file dapat berubah saat refactor. Penanda asal yang dipakai: komentar `Original: https://github.com/MeteorDevelopment/meteor-client/blob/`.

## Source client

| Area | Java files | Dengan tautan source Meteor | Catatan |
|---|---:|---:|---|
| `client/meteor/commands` | 58 | 58 | Command dan argument parser hasil port. Registrasi/prefix `/vc` terhubung dengan `VoidCore`. |
| `client/meteor/events` | 56 | 56 | Event bus bridge yang dipakai mixin, modul, HUD, dan beberapa controller. |
| `client/meteor/gui` | 1 | 1 | Komponen UI yang dipakai antarmuka port. |
| `client/meteor/mixininterface` | 14 | 13 | Interface mixin; satu file tidak ber-header perlu verifikasi asal sebelum penghapusan. |
| `client/meteor/pathing` | 7 | 7 | Integrasi Baritone opsional; halaman, Excavator, dan fitur terkait. |
| `client/meteor/renderer` | 6 | 6 | Renderer port; dipakai modul render dan overlay. |
| `client/meteor/settings` | 34 | 34 | Framework settings yang juga dikonsumsi dashboard dan audit. |
| `client/meteor/systems` | 244 | 242 | Modul, HUD, accounts, profiles, friends, config, macros, systems. Dua file tanpa header perlu pemeriksaan asal. |
| `client/meteor/utils` | 77 | 77 | Utilitas bersama yang dirujuk oleh subsistem port. |
| **Total paket `client/meteor`** | **498** | **494** | 4 file belum terklasifikasi lewat header, bukan bukti bahwa semuanya orisinal Void. |

Di luar paket tersebut, pencarian awal menemukan 41 file dashboard dengan 4 file mengimpor paket `client.meteor`, 10 file `compat` dengan 1 file yang mengimpor paket itu, dan 210 file mixin dengan 163 yang mengimpor paket itu. `autopilot` memiliki 14 file tanpa import langsung dari paket Meteor. Angka import tidak menghitung dependensi tak langsung, refleksi, resource, atau akses via event.

## Batas fitur yang perlu dipertahankan atau diputuskan

- Fitur standalone Void berada terutama di `client/` (controllers, `autopilot`, screens/dashboard) dan `src/main/java`; jangan menganggap satu paket folder sebagai batas ownership fitur.
- Dashboard saat ini menggabungkan fitur Void dan daftar modul port melalui `ModuleListView`, `VoidDashboardScreen`, `NavCategory`, `VoidCore`, dan `Modules`.
- `Modules` mendaftarkan modul port di keenam kategori Combat, Player, Movement, World, Misc, dan Render. Halaman command, bind, settings, favorites, dan module HUD mengambil data dari registry yang sama.
- `VoidCore` adalah entrypoint framework lokal yang membungkus Orbit dan menginisialisasi subsistem port. Controller/layanan Void mengimpor event/settings/utilitas tersebut; penghapusan framework perlu didahului pemindahan perilaku yang masih dibutuhkan.
- Fitur UI yang secara eksplisit diberi label port/opsional di README: modul, HUD + editor + Starscript, akun, Baritone + Excavator/setting/pathing. Command client, friends, macros, profiles, renderer, settings, event bus, dan utilities juga berasal dari port walau tidak semuanya dipisah sebagai judul README.
- Fitur Void yang tampak tumpang tindih dengan modul port (misalnya Auto-Totem, Fullbright, Criticals, Waypoints, Vein & Tree, Auto Pilot) perlu dipertahankan sebagai implementasi Void, lalu dilepaskan dari registry/utility Meteor yang saat ini menghubungkannya.

## Tindakan lanjutan fase 1

1. Telusuri dan kategorikan seluruh pemanggil dari komponen campuran; jumlah import hanya perkiraan awal.
2. Buat batas layanan Void minimal untuk event/settings/UI yang benar-benar diperlukan fitur Void.
3. Lepas pendaftaran dan navigasi fitur port satu kategori pada satu waktu, build tiap target, lalu hapus implementasinya setelah tidak ada konsumen.
4. Jangan hapus dependensi/license guard atau kredit sebelum pemakaian hasil port benar-benar habis.
