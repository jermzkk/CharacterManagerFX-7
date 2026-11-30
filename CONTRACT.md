## 1. Model (milik: [Nama Lengkap Kamu] / @jermzkk)
Package: `com.unpri.charactermanager.model`

* **Aturan umum:** Kelas pada package `model` murni Java standar (`java.*`) tanpa `import javafx.*` atau `javax.swing.*`, dan mempertahankan aturan bisnis dari v0.6.
* **`CharacterType` (enum):** `WARRIOR`, `MAGE`, `ARCHER`, `ROGUE`.
* **`Character`:**
  * Constructor: `Character(String name, CharacterType type)` dan `Character(String name, CharacterType type, int level, int mana)`.
  * Validasi: nama wajib diisi, tipe wajib dipilih, level `1..99` (`MAGE` maksimal level `60`), mana tidak boleh negatif; `hitPoints` dan `attackPower` dihitung otomatis dari level.
  * Getter/Setter utama: `getName()`, `getType()`, `getLevel()`, `setLevel(int)`, `getHitPoints()`, `getAttackPower()`, `getMana()`, `setMana(int)`, `isAlive()`, `setAlive(boolean)`, `getTotalCharacterCreated()`.
* **`CharacterManager`:**
  * Konstanta: `MAX_ROSTER_CAPACITY = 12`.
  * Method utama: `addCharacter(Character)`, `isNameTaken(String)`, `findByName(String)`, `removeCharacter(String)`, `getAllCharacters()`, `getTotalCharacters()`, `getAverageLevel()` (mengembalikan `0.0` saat daftar kosong), `findByType(CharacterType)`, `getCombatReadyCasters(int)`.