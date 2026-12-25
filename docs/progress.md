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

### 2026-12-26 — [A1.1] Header Unification Checkpoint & PoissonMatchPredictor (Milestone A1)
- Yang diubah: `presentation/components/AppTopHeader.kt`, `presentation/screen/matches/{MatchesScreen.kt, MatchesViewModel.kt}`, `presentation/screen/table/TableScreen.kt`, `presentation/navigation/FootballPredictorNavGraph.kt`, `domain/model/{MatchModels.kt, FakeMatchData.kt}`, `domain/predictor/MatchPredictor.kt`, `data/local/PoissonMatchPredictor.kt`, `presentation/screen/detail/MatchDetailViewModel.kt`, `app/src/test/java/com/portfolio/footballpredictor/data/local/PoissonMatchPredictorTest.kt`. Commit checkpoint Prompt 2 + fix header: `da1aca8`.
- Ringkasan: Menyamakan header atas lewat `AppTopHeader` dan transisi `fadeIn`/`fadeOut` `150ms` di `NavHost` agar tidak bergeser saat berpindah tab; menambahkan `TeamMatchStats`, interface `MatchPredictor`, dan implementasi `PoissonMatchPredictor` (matriks Poisson `0..5`, largest-remainder 100%, top-3 skor, strength `0..100`) yang terhubung ke `MatchesViewModel` dan `MatchDetailViewModel`, beserta 6 unit test.
- Gate: assembleDebug ✅ · testDebugUnitTest ✅ (7 tests passed: 6 `PoissonMatchPredictorTest` + 1 `ExampleUnitTest`) · lintDebug ✅ (`BUILD SUCCESSFUL in 1m 20s`, 0 error, 0 warning Kotlin).
- Catatan/keputusan: Masih tanpa Retrofit, Room, Hilt/Koin, dan TFLite sesuai batasan Milestone A1.

### 2026-12-09 — [A0.2] Prompt 2: 20 Logo Tim, Tab Form, Layar Table, & Polish Matches
- Yang diubah: 20 aset PNG (`app/src/main/res/drawable/badge_*.png`), `app/src/main/res/values/strings.xml`, `domain/model/{MatchModels.kt, StandingModels.kt, FakeMatchData.kt, FakeStandingsData.kt}`, `presentation/theme/Color.kt`, `presentation/components/TeamBadge.kt`, `presentation/screen/matches/MatchesScreen.kt`, `presentation/screen/detail/MatchDetailScreen.kt`, `presentation/screen/table/{TableUiState.kt, TableViewModel.kt, TableScreen.kt}`, `presentation/navigation/FootballPredictorNavGraph.kt` (menghapus `TablePlaceholderScreen.kt`). Commit checkpoint Prompt 1: `194b4a7`.
- Ringkasan: Mengimport 20 logo klub dari Figma (`40x40 px`) ke `TeamBadge` dengan fallback monogram, melengkapi tab `Form` (`homeLast5`/`awayLast5`) di `MatchDetailScreen`, membangun layar `TableScreen` 20 tim lengkap untuk tab `Overall`/`Home`/`Away` beserta zona UCL/UEL/Relegation, serta menambah bottom padding scroll `MatchesScreen` (`132.dp`).
- Gate: assembleDebug ✅ · testDebugUnitTest ✅ · lintDebug ✅ (`BUILD SUCCESSFUL in 1m 42s`, 0 error, 0 warning Kotlin).
- Catatan/keputusan: Karena batas kuota `download_assets` pada Starter plan Figma MCP, ke-20 logo diekspor dari URL resmi `get_design_context` frame `39:1706` (`40x40 px`, total ~68 KB); data `FakeMatchData` Chelsea `Last 5` diselaraskan urutannya agar skor tiap laga cocok dengan badge `W/D/W/L/W`.

### 2026-12-09 — [A0.1] Tahap 1 UI Statis (Matches + Match Detail Prediction)
- Yang diubah: `docs/build-spec.md`, `gradle/libs.versions.toml`, `app/build.gradle.kts`, `app/src/main/res/values/strings.xml`, `app/src/main/res/values/themes.xml`, `domain/model/{MatchModels.kt, FakeMatchData.kt}`, `presentation/theme/{Color.kt, Type.kt, Theme.kt}`, `presentation/components/{GlassCard.kt, TeamBadge.kt, WinProbabilityBar.kt, BottomNavBar.kt}`, `presentation/screen/matches/{MatchesUiState.kt, MatchesViewModel.kt, MatchesScreen.kt}`, `presentation/screen/detail/{MatchDetailUiState.kt, MatchDetailViewModel.kt, MatchDetailScreen.kt}`, `presentation/screen/table/TablePlaceholderScreen.kt`, `presentation/navigation/FootballPredictorNavGraph.kt`, `MainActivity.kt` (menghapus `ui/theme/*` bawaan template).
- Ringkasan: Sinkronisasi `build-spec.md` ke desain 4 layar Figma, penambahan dependency UI minimal (`navigation-compose`, `lifecycle-viewmodel-compose`, `lifecycle-runtime-compose`, `material-icons-extended`), pembuatan domain model & data statis `FakeMatchData` (4 laga Matchweek 11 pada `2026-11-07`), serta implementasi theme dark navy + glassmorphism untuk `MatchesScreen` dan `MatchDetailScreen` (tab `Prediction`, placeholder tab `Form` & layar `Table`).
- Gate: assembleDebug ✅ · testDebugUnitTest ✅ · lintDebug ✅ (`BUILD SUCCESSFUL in 37s`, 0 error, 0 warning Kotlin).
- Catatan/keputusan: Inkonsistensi mockup Figma disamakan menjadi `ARS 52%` (`52% / 26% / 22%`) dan tanggal `Sat, 7 Nov` di seluruh layar; `@Preview` tersedia di Android Studio (sidecar `compose-preview` belum aktif di lingkungan CLI).
