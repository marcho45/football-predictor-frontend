# Progress & Changelog

**[Instruksi untuk AI]** Setiap selesai satu tugas, tambahkan entri di **bagian atas** (terbaru dulu):

```
### YYYY-MM-DD — [Ax.y] Judul singkat
- Yang diubah: <file-file>
- Ringkasan: <1-3 kalimat>
- Gate: assembleDebug ✅/❌ · testDebugUnitTest ✅/❌ · lint ✅/❌
- Catatan/keputusan: <opsional>
```

---

### 2026-12-09 — [A0.1] Tahap 1 UI Statis (Matches + Match Detail Prediction)
- Yang diubah: `docs/build-spec.md`, `gradle/libs.versions.toml`, `app/build.gradle.kts`, `app/src/main/res/values/strings.xml`, `app/src/main/res/values/themes.xml`, `domain/model/{MatchModels.kt, FakeMatchData.kt}`, `presentation/theme/{Color.kt, Type.kt, Theme.kt}`, `presentation/components/{GlassCard.kt, TeamBadge.kt, WinProbabilityBar.kt, BottomNavBar.kt}`, `presentation/screen/matches/{MatchesUiState.kt, MatchesViewModel.kt, MatchesScreen.kt}`, `presentation/screen/detail/{MatchDetailUiState.kt, MatchDetailViewModel.kt, MatchDetailScreen.kt}`, `presentation/screen/table/TablePlaceholderScreen.kt`, `presentation/navigation/FootballPredictorNavGraph.kt`, `MainActivity.kt` (menghapus `ui/theme/*` bawaan template).
- Ringkasan: Sinkronisasi `build-spec.md` ke desain 4 layar Figma, penambahan dependency UI minimal (`navigation-compose`, `lifecycle-viewmodel-compose`, `lifecycle-runtime-compose`, `material-icons-extended`), pembuatan domain model & data statis `FakeMatchData` (4 laga Matchweek 11 pada `2026-11-07`), serta implementasi theme dark navy + glassmorphism untuk `MatchesScreen` dan `MatchDetailScreen` (tab `Prediction`, placeholder tab `Form` & layar `Table`).
- Gate: assembleDebug ✅ · testDebugUnitTest ✅ · lintDebug ✅ (`BUILD SUCCESSFUL in 37s`, 0 error, 0 warning Kotlin).
- Catatan/keputusan: Inkonsistensi mockup Figma disamakan menjadi `ARS 52%` (`52% / 26% / 22%`) dan tanggal `Sat, 7 Nov` di seluruh layar; `@Preview` tersedia di Android Studio (sidecar `compose-preview` belum aktif di lingkungan CLI).
