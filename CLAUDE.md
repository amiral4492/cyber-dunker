# Cyber Dunker: Glitch Protocol — Guide Claude

> **Maintenance** : mettre ce fichier à jour à chaque ajout ou modification de fichier (nouveau fichier, changement de rôle, nouvelle règle). C'est la source de vérité pour naviguer dans le projet sans relire le code.

## Règles absolues
- **200 lignes max par fichier** — toujours respecté, sans exception
- Stack : Compose Multiplatform 1.7.3 · Kotlin 2.0.21 · AGP 8.7.3 · Koin 4.0.0 · DataStore 1.1.1
- Pattern : MVI (GameContract State/Intent) + StateFlow + ViewModel JetBrains lifecycle
- Targets : `androidMain` + `desktopMain` (JVM) via `commonMain`

## Commandes utiles
```bash
./gradlew run                          # lancer le jeu sur PC
./gradlew :app:assembleDebug           # générer l'APK debug
./gradlew :app:compileKotlinDesktop    # vérifier la compilation desktop
./gradlew :app:compileDebugKotlinAndroid  # vérifier la compilation Android
```

## Carte des fichiers

### Entrées / Navigation
| Fichier | Rôle |
|---------|------|
| `desktopMain/…/Main.kt` | Point d'entrée desktop : startKoin + Window Compose |
| `androidMain/…/MainActivity.kt` | Point d'entrée Android : enableEdgeToEdge + setContent |
| `androidMain/…/CyberDunkerApp.kt` | Application Android : startKoin |
| `commonMain/…/ui/screens/RootScreen.kt` | Navigation splash → jeu (état `showSplash`) |
| `commonMain/…/ui/screens/SplashScreen.kt` | Écran Admiral Break Studio, 2,5 s, Canvas + Text |

### Écrans
| Fichier | Rôle |
|---------|------|
| `commonMain/…/ui/screens/GameScreen.kt` | Écran principal : scoreboard, balle, prestige, upgrades — bascule sur SkillTreeScreen si `showSkillTree` |
| `commonMain/…/ui/screens/SkillTreeScreen.kt` | Arbre de compétences post-reboot, 3 tiers, scroll |

### Composants UI
| Fichier | Rôle |
|---------|------|
| `DunkBall.kt` | Balle cliquable, couleur animée NORMAL/CRITICAL/POWER |
| `ScoreBoard.kt` | Compteur DF, puissance clic, auto, niveau prestige |
| `PrestigeButton.kt` | Bouton reboot : seuil dynamique `1M × 2.5^niveau`, "+1 pt compétence" |
| `UpgradeList.kt` / `UpgradeItem.kt` | Liste des améliorations achetables |
| `SkillNodeCard.kt` | Carte d'un nœud de compétence (tier, icône, coût, prérequis) |
| `FloatingText.kt` | Texte flottant "+N DF" après un clic |
| `OnomaText.kt` | Onomatopées manga (DUNK!, SMASH!!, CRITICAL!!) avec animation pop |
| `GlitchText.kt` | Texte stylisé effet glitch |
| `CyberBackground.kt` | Fond sombre avec effets cyber |

### Thème
| Fichier | Rôle |
|---------|------|
| `core/theme/Color.kt` | Palette : NeonCyan, NeonMagenta, DeepBlack, DataGold, CriticalRed… |
| `core/theme/Theme.kt` | CyberDunkerTheme |
| `core/theme/Type.kt` | Typographie |
| `core/util/NumberFormat.kt` | `formatDataFame()`, `formatPerSecond()` |

### ViewModel / MVI
| Fichier | Rôle |
|---------|------|
| `viewmodel/GameContract.kt` | State (gameState, isLoading, floatingTexts, onomatopees, ballEffect, showSkillTree) + Intent (Dunk, BuyUpgrade, Prestige, BuySkill, CloseSkillTree…) |
| `viewmodel/GameViewModel.kt` | Logique MVI : handleDunk/Upgrade/Prestige/BuySkill, autoHacker loop, autoSave loop |
| `viewmodel/PlatformTime.kt` | `expect fun currentTimeMs()` + actuals android/desktop |

### Domaine
| Fichier | Rôle |
|---------|------|
| `domain/models/GameState.kt` | État du jeu : DF, clickPower, autoHackerPower, prestige, upgrades, skillPoints, skills — computed: effectiveClickPower, dataFamePerSecond, criticalChance, prestigeThreshold |
| `domain/models/Upgrade.kt` | `@Serializable Upgrade` + `UpgradeType` (CLICK/AUTO) + `initialList()` |
| `domain/models/SkillNode.kt` | `@Serializable SkillNode` + `SkillType` (CLICK_BOOST/AUTO_BOOST/CRIT_BOOST/PRESTIGE_BOOST) + `initialTree()` 9 nœuds 3 tiers |
| `domain/usecases/PerformDunkUseCase.kt` | Calcule gain + critique (utilise `state.criticalChance`) |
| `domain/usecases/PurchaseUpgradeUseCase.kt` | Achète une amélioration si fonds suffisants |
| `domain/usecases/AutoHackerUseCase.kt` | Ajoute DF automatique basé sur delta temps |
| `domain/usecases/PrestigeUseCase.kt` | Reset jeu, +1 niveau, +1 skillPoint, conserve skills |

### Data / DI
| Fichier | Rôle |
|---------|------|
| `data/local/DataStoreManager.kt` | Persistance DataStore : tous les champs GameState dont skillPoints + skills (JSON) |
| `data/repository/GameRepository.kt` | Expose `gameStateFlow` + `save()` |
| `di/AppModule.kt` | `commonModule` Koin : DataStoreManager, GameRepository, UseCases, GameViewModel |
| `androidMain/…/di/AndroidModule.kt` | `androidModule` : DataStore Android via `PreferenceDataStoreFactory` |
| `desktopMain/…/di/DesktopModule.kt` | `desktopModule` : DataStore desktop `~/.cyberdunker/` |

### Son
| Fichier | Rôle |
|---------|------|
| `commonMain/…/sound/SoundEngine.kt` | `expect object SoundEngine` : playDunk, playPower, playUpgrade, playPrestige |
| `androidMain/…/sound/SoundEngine.kt` | `actual` via AudioTrack PCM synthèse sine wave |
| `desktopMain/…/sound/SoundEngine.kt` | `actual` via javax.sound.sampled SourceDataLine |

### Publication
| Fichier | Rôle |
|---------|------|
| `fdroid-metadata.yml` | Modèle F-Droid reproductible : module app, détection automatique de l'APK, tag et APK GitHub signé |
| `fastlane/metadata/android/{en-US,fr-FR}/images/icon.png` | Icône catalogue PNG 512 × 512, export fidèle de l'icône Android |

## Logique clé à retenir
- **Seuil prestige** : `1_000_000 × 2.5^prestigeLevel` (dynamique, pas constant)
- **Multiplicateur effectif** : `clickPower × prestigeMultiplier × (1 + prestigeSkillBonus) × (1 + clickSkillBonus)`
- **Skill tree** : s'affiche via `showSkillTree = true` dans State, déclenché par Prestige
- **Skills persistent** entre les reboots, upgrades sont reset
- **Son** : PCM programmatique, aucun fichier audio, 22050 Hz mono 16-bit
- **Taille fenêtre desktop** : 420 × 820 dp
- **Convention release** : `versionName 1.2.3` ↔ tag `v1.2.3` ↔ asset signé `CyberDunker-1.2.3.apk`
- **Build release** : clone Git normal et propre, commit final avant compilation ; lancer Gradle depuis app.
- **Signature** : même keystore, v2 uniquement et `--alignment-preserved true` avec apksigner 36.1.0.
- **Validation release** : vérifier l'empreinte puis `apksigcopier compare --unsigned` avant publication.
