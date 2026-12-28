package com.cabinetmobile.redesign

/**
 * Единый конфиг подключения к живому API провайдера.
 * Для перехода с демо-данных на продакшн установите DEMO_MODE = false
 * и подключите авторизацию/эндпоинты https://my.mol.net.ua/api.
 */
object AppConfig {
    const val API_BASE_URL = "https://my.mol.net.ua/api"
    const val DEMO_MODE = true
    const val TELEGRAM_BOT_URL = "https://t.me/MakeevkaOnlineBot"
}
