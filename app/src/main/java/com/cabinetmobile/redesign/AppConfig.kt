package com.cabinetmobile.redesign

/**
 * Конфигурация подключения к живому API провайдера.
 * Для перехода с демо-данных на продакшн установите DEMO_MODE = false
 * и подключите обработчики авторизации/токенов в WebView или нативном слое.
 */
object AppConfig {
    const val API_BASE_URL = "https://my.mol.net.ua/api"
    const val DEMO_MODE = true
    const val TELEGRAM_BOT_URL = "https://t.me/MakeevkaOnlineBot"
}
