# Кабинет MOL — Android-проект (редизайн v2.0, демо)

Готовый к сборке Android Gradle-проект (Kotlin + WebView) с обновлённым **русскоязычным** интерфейсом «Кабинета MOL». Украинская локализация полностью удалена.

## Что внутри
- `app/src/main/java/com/cabinetmobile/redesign/AppConfig.kt` — единый конфиг (`API_BASE_URL = "https://my.mol.net.ua/api"`, `DEMO_MODE = true`).
- `app/src/main/java/com/cabinetmobile/redesign/MainActivity.kt` — обёртка WebView с синхронизацией светлой/тёмной статус-строки и навигации через `AndroidBridge`.
- `app/src/main/assets/www/index.html` — автономный мобильный интерфейс (все 4 вкладки, диагностика, чат заявок, автоплатёж, кредит на 2 дня, профиль, тёмная тема).
- `app/src/main/AndroidManifest.xml` — чистый манифест (`INTERNET`, `ACCESS_NETWORK_STATE`, `allowBackup="false"`, `minSdk 24`, `targetSdk 35`).
- `.github/workflows/build-apk.yml` — автосборка готового `.apk` в GitHub Actions за ~2 минуты.

## Как получить реальный `.apk`

### Вариант 1 — GitHub Actions (без установки Android Studio)
1. Создайте репозиторий на GitHub и загрузите содержимое этого архива.
2. Откройте вкладку **Actions** → **Build Cabinet MOL APK** → **Run workflow** (или просто сделайте push в `main`).
3. После завершения скачайте артефакт `CabinetMOL-debug-apk` — внутри будет готовый `app-debug.apk`.

### Вариант 2 — Android Studio (локально)
1. Откройте папку `CabinetMOL-Android-Project` в **Android Studio (Ladybug / новее)**.
2. Дождитесь синхронизации Gradle.
3. Выберите **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

### Вариант 3 — Командная строка
```bash
gradle assembleDebug
```
Готовый файл появится по пути `app/build/outputs/apk/debug/app-debug.apk`.

## Важно перед публикацией
- Сейчас приложение работает на **демо-данных**. Для работы с живой базой абонентов необходимо подключить запросы к `https://my.mol.net.ua/api` (авторизация, баланс, операции, тарифы, заявки, кредит) и переключить `DEMO_MODE = false` в `AppConfig.kt`.
- Для публикации в Google Play или раздачи абонентам подпишите release-сборку вашим официальным keystore (`signingConfigs`) и соберите `.aab` (`gradle bundleRelease`).
