package dev.vic41148.somn.feature.settings.ui

import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.platform.LocalConfiguration

private val russianSearchTerms = mapOf(
    "theme" to "тема",
    "backup" to "резервная копия",
    "restore" to "восстановление",
    "export" to "экспорт",
    "import" to "импорт",
    "password" to "пароль",
    "tracking" to "отслеживание",
    "sensor" to "датчик",
    "battery" to "батарея",
    "alarm" to "будильник",
    "health" to "здоровье",
    "haptics" to "тактильная отдача",
    "language" to "язык",
    "updates" to "обновления"
)

/** Localizes the legacy settings UI while it is progressively moved to resource IDs. */
@Composable
internal fun Text(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: (androidx.compose.ui.text.TextLayoutResult) -> Unit = {},
    style: TextStyle = LocalTextStyle.current
) {
    val localized = if (LocalConfiguration.current.locales[0]?.language == "ru") {
        russianSettingsText(text)
    } else {
        text
    }
    androidx.compose.material3.Text(
        text = localized,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        fontFamily = fontFamily,
        letterSpacing = letterSpacing,
        textDecoration = textDecoration,
        textAlign = textAlign,
        lineHeight = lineHeight,
        overflow = overflow,
        softWrap = softWrap,
        maxLines = maxLines,
        minLines = minLines,
        onTextLayout = onTextLayout,
        style = style
    )
}

internal fun russianSettingsText(text: String): String {
    val searchTranslation = russianSearchTerms[text.lowercase()]
    if (searchTranslation != null) return searchTranslation
    if (text.endsWith(" hours")) return text.removeSuffix(" hours") + " ч"
    if (text.endsWith("s to confirm")) return text.removeSuffix("s to confirm") + " с на подтверждение"
    if (text.startsWith("Deleted after ")) return text
        .removePrefix("Deleted after ")
        .replace(" days", " дн.")
        .replace(" day", " дн.")
        .let { "Удаляется через $it" }
    if (text.startsWith("Model download failed: ")) return "Не удалось загрузить модель: " + text.removePrefix("Model download failed: ")
    if (text.startsWith("No settings match \"")) return "Нет настроек по запросу «" + text
        .removePrefix("No settings match \"")
        .removeSuffix("\".") + "»."
    if (text.startsWith("Somn v")) return text
    return when (text) {
    "Settings" -> "Настройки"
    "Search settings" -> "Поиск настроек"
    "Updates" -> "Обновления"
    "Sleep" -> "Сон"
    "Sleep Target" -> "Цель сна"
    "Oversleep Threshold" -> "Порог пересыпания"
    "Flag a session as oversleep once it runs this far beyond your target sleep hours." ->
        "Отмечать сеанс как пересыпание, когда он превышает цель сна на это время."
    "Seasonal Analysis" -> "Сезонный анализ"
    "Seasons are detected from your timezone. If the app labels the wrong season for your location, set your hemisphere here." ->
        "Сезон определяется по вашему часовому поясу. Если приложение ошибается, выберите здесь полушарие."
    "Wind-Down Toolkit" -> "Инструменты для расслабления"
    "Breathing Exercise (4-7-8)" -> "Дыхательное упражнение (4-7-8)"
    "Cognitive Dump" -> "Выгрузка мыслей"
    "ADHD Cooldown" -> "Успокоение при СДВГ"
    "Tracking" -> "Отслеживание"
    "Sensor Mode" -> "Режим датчика"
    "Accelerometer" -> "Акселерометр"
    "Sonar (Beta)" -> "Сонар (бета)"
    "Accelerometer - phone on the bed, low battery usage." -> "Акселерометр — телефон на кровати, низкий расход батареи."
    "Sonar (Beta) - contactless, phone on nightstand. Uses speaker + mic continuously. Significantly higher battery drain." ->
        "Сонар (бета) — бесконтактный режим, телефон на тумбочке. Динамик и микрофон работают постоянно, расход батареи выше."
    "Pets and partners moving may affect accuracy. Test on a physical device only." ->
        "Движения питомцев и партнёра могут влиять на точность. Проверяйте только на реальном устройстве."
    "Auto Do Not Disturb" -> "Автоматический режим «Не беспокоить»"
    "Battery Threshold" -> "Порог батареи"
    "Tracking enters standby mode below this level." -> "Ниже этого уровня отслеживание переходит в режим ожидания."
    "Recovery" -> "Восстановление"
    "Rest Mode" -> "Режим восстановления"
    "On. Nights logged now will not move your streak or baselines. Turn it off when you are back and counting resumes." ->
        "Включён. Новые ночи не изменят серии и базовые показатели. Выключите режим, когда вернётесь к обычному ритму."
    "Turn on while sick or injured so bad nights do not poison your streak, baselines, or correlations." ->
        "Включайте при болезни или травме, чтобы тяжёлые ночи не влияли на серии, базовые показатели и корреляции."
    "Show streaks and scores" -> "Показывать серии и оценки"
    "Off shows just your sleep times and stages, no streak, no rings, no badges. For nights when any score feels like pressure." ->
        "При выключении останутся только время и фазы сна, без серий, колец и значков. Для ночей, когда оценки создают давление."
    "Wind-down reminder" -> "Напоминание о подготовке ко сну"
    "A gentle nudge before your usual bedtime. No scores, no streaks, and never while Rest Mode is on." ->
        "Мягкое напоминание перед обычным временем сна. Без оценок и серий, и никогда в режиме восстановления."
    "Anti-Snore Nudge" -> "Сигнал при храпе"
    "Vibrate on Snoring" -> "Вибрировать при храпе"
    "Sleep-Talk Recordings" -> "Записи разговоров во сне"
    "Somn saves a short audio clip when it detects you talking in your sleep. Set this to \"keep forever\" only if you want them to stay on the device indefinitely." ->
        "Somn сохраняет короткую аудиозапись, когда обнаруживает разговор во сне. Выбирайте «хранить всегда», только если хотите хранить их на устройстве бессрочно."
    "Kept until you delete them" -> "Хранятся до удаления"
    "Delete all recordings now" -> "Удалить все записи"
    "Delete all recordings?" -> "Удалить все записи?"
    "Every sleep-talk audio clip on this device will be permanently deleted. Your sleep history and the events themselves are kept - only the audio goes. This cannot be undone." ->
        "Все аудиозаписи разговоров во сне будут удалены навсегда. История сна и события сохранятся. Это действие нельзя отменить."
    "Delete" -> "Удалить"
    "Cancel" -> "Отмена"
    "Alarm" -> "Будильник"
    "Alarm CAPTCHA" -> "CAPTCHA будильника"
    "Require a task to dismiss the morning alarm." -> "Требовать задание для отключения утреннего будильника."
    "Basic Math" -> "Простая математика"
    "Physical Shake" -> "Встряхивание"
    "Typed Sequence" -> "Ввод последовательности"
    "QR Code Scan" -> "Сканирование QR-кода"
    "NFC Tag Tap" -> "Касание NFC-метки"
    "Set up QR Code" -> "Настроить QR-код"
    "Update QR Code" -> "Обновить QR-код"
    "QR Code configured" -> "QR-код настроен"
    "Wake-Up Verification" -> "Проверка пробуждения"
    "Confirm You Are Awake" -> "Подтвердить, что вы проснулись"
    "Appearance" -> "Внешний вид"
    "Language" -> "Язык"
    "Theme" -> "Тема"
    "Match My Wallpaper" -> "Подстроить под обои"
    "Morning Ready Card" -> "Карточка готовности утром"
    "Haptics" -> "Тактильная отдача"
    "Haptic Feedback" -> "Тактильная отдача"
    "Feel a tap for toggles, confirmations, and completed background tasks." ->
        "Ощущайте касание при переключениях, подтверждениях и завершении фоновых задач."
    "System touch feedback is off - some effects may be muted. Fix in phone settings." ->
        "Системная тактильная отдача выключена, поэтому некоторые эффекты могут быть приглушены. Измените это в настройках телефона."
    "Intensity" -> "Интенсивность"
    "Tap to feel it" -> "Нажмите, чтобы почувствовать"
    "Light" -> "Слабая"
    "Standard" -> "Стандартная"
    "Strong" -> "Сильная"
    "Health" -> "Здоровье"
    "Health Connect" -> "Health Connect"
    "Sync with Health Connect" -> "Синхронизация с Health Connect"
    "Connected" -> "Подключено"
    "Not authorized" -> "Нет разрешения"
    "Health Connect is not installed on this device" -> "Health Connect не установлен на этом устройстве"
    "Connect Health Connect" -> "Подключить Health Connect"
    "Cycle & hormones" -> "Цикл и гормоны"
    "Menopause check-in: 10 questions on how symptoms have bothered you the last 2 weeks, with an honest read at the end." ->
        "Проверка менопаузы — 10 вопросов о симптомах за последние 2 недели и честный результат в конце."
    "Review check-in" -> "Посмотреть ответы"
    "Start check-in" -> "Начать проверку"
    "Data" -> "Данные"
    "Data Export & Backup" -> "Экспорт и резервное копирование"
    "Backup" -> "Резервное копирование"
    "Back" -> "Назад"
    "The chosen directory grants only temporary access. Pick a directory from a provider that supports persistent access" ->
        "Выбранная папка даёт только временный доступ. Выберите папку у провайдера с постоянным доступом."
    "Backup Directory" -> "Папка резервных копий"
    "Change Directory" -> "Изменить папку"
    "Select Backup Directory" -> "Выбрать папку для резервных копий"
    "Auto-backup runs on alarm dismiss" -> "Автокопирование запускается при отключении будильника"
    "Backup Now" -> "Создать копию"
    "Recovery Key" -> "Ключ восстановления"
    "Your recovery key encrypts the backups" -> "Ваш ключ восстановления шифрует резервные копии"
    "You set no recovery key. Backups stay on this device only. Off-site sync stays off. An upload is not a backup when it dies with the phone." ->
        "Ключ восстановления не задан. Резервные копии хранятся только на устройстве, а внешняя синхронизация выключена. Копия, исчезающая вместе с телефоном, не является резервной."
    "Replace Recovery Key" -> "Заменить ключ восстановления"
    "Generate Recovery Key" -> "Создать ключ восстановления"
    "Replace recovery key?" -> "Заменить ключ восстановления?"
    "You can open the existing backups only with the current key. Keep the key somewhere safe. Without the key you lose access to the backups." ->
        "Существующие резервные копии открываются только текущим ключом. Храните его в безопасном месте. Без ключа доступ к копиям будет потерян."
    "Replace" -> "Заменить"
    "Save your recovery key" -> "Сохраните ключ восстановления"
    "You see this key once. Without the key you cannot open an encrypted backup. We cannot open it either." ->
        "Этот ключ показывается один раз. Без него нельзя открыть зашифрованную копию. Мы тоже не сможем её открыть."
    "I saved it" -> "Я сохранил ключ"
    "Save to file…" -> "Сохранить в файл…"
    "Restore" -> "Восстановление"
    "Replace everything on this device with the contents of a backup file. Sessions recorded after that backup are discarded, so a copy of the current data is saved first. The app re-arms the restored alarms automatically on the next app start." ->
        "Заменить все данные на устройстве содержимым резервной копии. Сеансы после этой копии будут потеряны, поэтому сначала сохранится копия текущих данных. При следующем запуске приложение автоматически восстановит будильники."
    "Restore From Backup File" -> "Восстановить из файла резервной копии"
    "Restore database?" -> "Восстановить базу данных?"
    "This replaces all sleep data on this device. Sessions recorded after this backup will be lost. A portable copy of your current data is saved automatically first. Enter your recovery key if the backup is encrypted; leave it blank for a plaintext backup." ->
        "Все данные сна на устройстве будут заменены. Сеансы после этой копии будут потеряны. Сначала автоматически сохранится переносимая копия текущих данных. Введите ключ восстановления для зашифрованной копии или оставьте поле пустым для незашифрованной."
    "Recovery key" -> "Ключ восстановления"
    "Restore is complete. Close Somn fully. Reopen Somn to load the restored data." ->
        "Восстановление завершено. Полностью закройте Somn и откройте снова, чтобы загрузить данные."
    "Export & Import" -> "Экспорт и импорт"
    "Export All Data (CSV)" -> "Экспортировать все данные (CSV)"
    "Export All Data (JSON + CSV, .zip)" -> "Экспортировать все данные (JSON + CSV, .zip)"
    "Import from Sleep as Android" -> "Импорт из Sleep as Android"
    "Best effort import. Sleep as Android documents no official export format, so cycle and biological context, sleep stages, and audio events do not transfer." ->
        "Импорт выполняется по мере возможности. Sleep as Android не документирует официальный формат экспорта, поэтому данные о цикле, биологическом контексте, фазах сна и аудиособытия не переносятся."
    "Select sleep-export.csv" -> "Выбрать sleep-export.csv"
    "Backup, restore, export & import" -> "Резервные копии, восстановление, экспорт и импорт"
    "Backups, recovery key, CSV/JSON export, Sleep as Android import" ->
        "Резервные копии, ключ восстановления, экспорт CSV/JSON, импорт Sleep as Android"
    "NAS Sync (Self-Hosted)" -> "Синхронизация NAS (свой сервер)"
    "NAS Sync" -> "Синхронизация NAS"
    "Enable NAS Sync" -> "Включить синхронизацию NAS"
    "Protocol" -> "Протокол"
    "SMB and NFS support are planned for a future release." -> "Поддержка SMB и NFS появится в будущей версии."
    "Host / IP" -> "Хост / IP"
    "Port" -> "Порт"
    "Path" -> "Путь"
    "Use HTTPS" -> "Использовать HTTPS"
    "HTTPS is off. Credentials would be sent unencrypted, and the connection will be refused by Android." ->
        "HTTPS выключен. Учётные данные будут передаваться без шифрования, поэтому Android отклонит соединение."
    "Username" -> "Имя пользователя"
    "Password" -> "Пароль"
    "Leave blank to keep existing" -> "Оставьте пустым, чтобы сохранить текущий"
    "Test Connection" -> "Проверить соединение"
    "Sync Now" -> "Синхронизировать"
    "Sync queued…" -> "Синхронизация в очереди…"
    "Syncing…" -> "Синхронизация…"
    "Sync complete" -> "Синхронизация завершена"
    "Sync failed — check the server log" -> "Синхронизация не удалась — проверьте журнал сервера"
    "Uploads are encrypted with AES-256-GCM using a key derived from your recovery key, so they stay readable on a new device." ->
        "Загрузки шифруются AES-256-GCM ключом, производным от ключа восстановления, поэтому их можно прочитать на новом устройстве."
    "Delete Data" -> "Удаление данных"
    "Clear all habit logs" -> "Очистить все журналы привычек"
    "Clear habit logs?" -> "Очистить журналы привычек?"
    "Every caffeine, alcohol, exercise, stress and medication entry will be permanently deleted. Sleep sessions are kept. This cannot be undone." ->
        "Все записи о кофеине, алкоголе, упражнениях, стрессе и лекарствах будут удалены навсегда. Сеансы сна сохранятся. Это действие нельзя отменить."
    "Delete sessions older than 90 days" -> "Удалить сеансы старше 90 дней"
    "Delete old sessions?" -> "Удалить старые сеансы?"
    "Completed sessions older than 90 days will be permanently deleted, with their audio clips, epochs and vitals. This cannot be undone." ->
        "Завершённые сеансы старше 90 дней вместе с аудиозаписями, эпохами и показателями будут удалены навсегда. Это действие нельзя отменить."
    "Delete everything" -> "Удалить всё"
    "Delete everything?" -> "Удалить всё?"
    "Every sleep session, habit log, tag, recording, and setting on this device will be permanently deleted. Somn restarts as a fresh install. This cannot be undone." ->
        "Все сеансы сна, журналы привычек, метки, записи и настройки на устройстве будут удалены навсегда. Somn запустится как после новой установки. Это действие нельзя отменить."
    "About" -> "О приложении"
    "Lock Somn on start" -> "Блокировать Somn при запуске"
    "Ask for biometrics or the device PIN before showing your sleep data. Tracking, alarms, and backups keep running while locked." ->
        "Запрашивать биометрию или PIN устройства перед показом данных сна. Отслеживание, будильники и резервные копии продолжают работать при блокировке."
    "Open source licenses" -> "Лицензии открытого ПО"
    "Every bundled library and its license" -> "Все включённые библиотеки и их лицензии"
    "Experimental" -> "Экспериментальные функции"
    "ML Audio Classification (YAMNet)" -> "Классификация аудио ML (YAMNet)"
    "Model not downloaded yet - switch it off and on to download." -> "Модель ещё не загружена — выключите и включите параметр, чтобы скачать её."
    "Download ML model?" -> "Скачать ML-модель?"
    "This downloads the ~4 MB YAMNet audio model once over the internet (HTTPS, checksum-verified, open-source Apache-2.0). It then runs entirely on-device - audio never leaves your phone." ->
        "Будет один раз загружена аудиомодель YAMNet размером около 4 МБ через HTTPS с проверкой контрольной суммы. Затем она работает полностью на устройстве, аудио не покидает телефон."
    "Download" -> "Скачать"
    "Not now" -> "Не сейчас"
    "Downloading model..." -> "Загрузка модели…"
    "Retry" -> "Повторить"
    "Open source • Privacy first • No subscriptions" -> "Открытый код • Приватность прежде всего • Без подписок"
    "Setup QR Code" -> "Настройка QR-кода"
    "Scan the QR code you want to use for alarm dismissal. Scan something far from your bed!" ->
        "Отсканируйте QR-код, который хотите использовать для отключения будильника. Выберите что-то далеко от кровати."
    else -> text
    }
}
