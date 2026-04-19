# Тысячи курсов

Тестовое Android-приложение на `Kotlin` с `XML`, `MVVM`, `Clean Architecture`, `Retrofit`, `Room`, `Koin`, `AdapterDelegates` и многомодульной структурой.

## Модули

- `app` — точка входа, корневая навигация, DI startup
- `core:common` — общие зависимости
- `domain` — модели, репозитории, use cases
- `data` — Retrofit API, локальный mock interceptor, Room, реализации репозиториев
- `feature:auth` — экран входа
- `feature:main` — главный экран, избранное, аккаунт, нижнее меню

## Что реализовано

- вход с валидацией email и неактивной кнопкой до валидного состояния
- переход на главный экран после входа
- кнопки `VK` и `OK`, открывающие браузер
- нижнее меню с вкладками `Главная`, `Избранное`, `Аккаунт`
- загрузка курсов через `Retrofit`
- сортировка по `publishDate` по убыванию
- локальное избранное через `Room`
- экран-заглушка аккаунта

## Источник данных

Сетевой слой использует `Retrofit`, а ответ для `/courses` отдается локально из `data/src/main/assets/courses.json` через `OkHttp Interceptor`.

## Запуск

```bash
./gradlew assembleDebug
```

Для Windows:

```bat
gradlew.bat assembleDebug
```
