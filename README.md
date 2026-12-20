# 🧠 Игры разума (Java)

[![hexlet-check](https://github.com/the-tk-official/java-project-61/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/the-tk-official/java-project-61/actions)

Консольный набор математических мини-игр на Java.<br>
Пользователь выбирает игру в меню, отвечает на три вопроса подряд и получает поздравление при победе.<br>
При первой же ошибке игра заканчивается.

Учебный проект Хекслета: https://ru.hexlet.io/programs/java

## 🎲 Игры

| №   | Игра                | Задача                                                |
| --- | ------------------- | ----------------------------------------------------- |
| 1   | Greet               | Приветствие по имени                                  |
| 2   | Even                | Определить, чётное ли число (`yes` / `no`)            |
| 3   | Calc                | Вычислить результат выражения (`+`, `-`, `*`)         |
| 4   | GCD                 | Найти наибольший общий делитель двух чисел            |
| 5   | Progression         | Найти пропущенное число в арифметической прогрессии   |
| 6   | Prime               | Определить, простое ли число (`yes` / `no`)           |

## 📦 Стек

- Java
- Gradle (wrapper в комплекте)
- Spotless: форматирование кода
- GitHub Actions: автоматические проверки

## 🗳️ Установка

Требуется установленный JDK 25.

```bash
git clone https://github.com/the-tk-official/java-project-61.git
cd java-project-61/app
make install-dist
```

## 🕹️ Запуск

Из каталога `app`:

```bash
make run-dist
```

В меню введите номер игры и нажмите Enter. Для выхода из игры введите `0`.

## 🎬 Использование

### Проверка на чётность:

[![asciicast](https://asciinema.org/a/HIcxJ4A6aN3M0K41.svg)](https://asciinema.org/a/HIcxJ4A6aN3M0K41)

### Калькулятор:

[![asciicast](https://asciinema.org/a/0bq6rrul18jqT8jA.svg)](https://asciinema.org/a/0bq6rrul18jqT8jA)

### НОД:

[![asciicast](https://asciinema.org/a/h0b0isCRjxQZuiIC.svg)](https://asciinema.org/a/h0b0isCRjxQZuiIC)

### Арифметическая прогрессия:

[![asciicast](https://asciinema.org/a/NDFA1g1RjQ33Hsp5.svg)](https://asciinema.org/a/NDFA1g1RjQ33Hsp5)

### Простое ли число?:

[![asciicast](https://asciinema.org/a/9CEbPQBXpYa7xb9w.svg)](https://asciinema.org/a/9CEbPQBXpYa7xb9w)

---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.
