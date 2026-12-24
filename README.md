# Курс Java — Артём Данилюк

Java 27, IntelliJ IDEA.

## Урок 1. Основы, массивы и строки

| Задача | Папка | Статус |
| --- | --- | --- |
| 1. Знак зодиака и год по японскому календарю | src/lesson01/task1 | готово |
| 2. Счастливый билет | src/lesson01/task2 | готово |
| 3. Ёлочка | src/lesson01/task3 | готово |
| 4. Массив: среднее и элементы меньше среднего | src/lesson01/task4 | готово |
| 5. Двумерный массив: удаление строки | src/lesson01/task5 | готово |
| 6. Числа Армстронга | src/lesson01/task6 | готово |

## Урок 2. ООП и исключения

| Задача | Папка | Статус |
| --- | --- | --- |
| 1. Класс Point | src/lesson02/task1 | готово |
| 2. Банковский счёт с исключениями | src/lesson02/task2 | готово |

## Урок 3. Практические задания (Module 01, Module 02 part 1, Module 02 part 3)

| Задача | Источник | Папка | Статус |
| --- | --- | --- | --- |
| 1. Надпись «Fall seven times and stand up eight» | Module 01, №1 | src/lesson03/task1 | готово |
| 2. Сумма, разница и произведение двух чисел | Module 01, №2 | src/lesson03/task2 | готово |
| 3. Переворот четырёхзначного числа | Module 01, №3 | src/lesson03/task3 | готово |
| 4. Приветствие по часам | Module 01, №4 | src/lesson03/task4 | готово |
| 5. Счастливый билет | Module 01, №5 | src/lesson03/task5 | готово |
| 6. Fizz Buzz | Module 01, №6 | src/lesson03/task6 | готово |
| 7. Факториал числа | Module 01, №7 | src/lesson03/task7 | готово |
| 8. Простые числа в диапазоне | Module 01, №8 | src/lesson03/task8 | готово |
| 9. Сумма, среднее и вывод массива | Module 01, №9 | src/lesson03/task9 | готово |
| 10. Количество вхождений числа в массив | Module 01, №10 | src/lesson03/task10 | готово |
| 11. Метод суммы чисел в диапазоне | Module 01, №11 | src/lesson03/task11 | готово |
| 12. Метод факториалов элементов массива | Module 01, №12 | src/lesson03/task12 | готово |
| 13. Класс «Человек» | Module 02 part 1, №1 | src/lesson03/task13 | готово |
| 14. Класс «Город» | Module 02 part 1, №2 | src/lesson03/task14 | готово |
| 15. Класс «Страна» | Module 02 part 1, №3 | src/lesson03/task15 | готово |
| 16. Класс «Дробь» | Module 02 part 1, №4 | src/lesson03/task16 | готово |
| 17. Шаблонный метод максимума из трёх | Module 02 part 3, №1 | src/lesson03/task17 | готово |
| 18. Шаблонный метод минимума из пяти | Module 02 part 3, №2 | src/lesson03/task18 | готово |
| 19. Шаблонный метод среднего в массиве | Module 02 part 3, №3 | src/lesson03/task19 | готово |
| 20. Шаблонный метод максимума в массиве | Module 02 part 3, №4 | src/lesson03/task20 | готово |
| 21. Шаблонный метод минимума в массиве | Module 02 part 3, №5 | src/lesson03/task21 | готово |
| 22. Шаблонный метод сортировки массива | Module 02 part 3, №6 | src/lesson03/task22 | готово |
| 23. Шаблонный метод двоичного поиска | Module 02 part 3, №7 | src/lesson03/task23 | готово |

## Проект «Передача фотографий» (`src/project_photo`)

Клиентско-серверное приложение: клиент выбирает картинку и отправляет её на сервер, сервер сохраняет файл в папку `images`, показывает миниатюры в списке и открывает выбранную картинку в отдельном окне.

- **back** (`project_photo.back.PhotoServer`) — сеть, сохранение, список файлов и масштабирование
- **front** (`project_photo.front`) — `ServerWindow`, `ClientWindow`

Запуск: сначала `project_photo.front.ServerWindow`, затем `project_photo.front.ClientWindow` (порт 5555, папка `images`).
