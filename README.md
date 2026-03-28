Что было сделано:
1. Настройка проекта
Создан проект с Empty Views Activity
Добавлены зависимости для Navigation Component, Material Design, ViewModel и LiveData
Включен View Binding для работы с XML-разметкой
2. Создание структуры навигации
Создано меню (bottom_nav_menu.xml) с 4 пунктами:
Home (Домой)
Dashboard (Панель управления)
Notifications (Уведомления)
New (Новый фрагмент) — добавлен для выполнения задания
3. Создание фрагментов
Созданы 4 фрагмента с соответствующими ViewModel:
HomeFragment + HomeViewModel
DashboardFragment + DashboardViewModel
NotificationsFragment + NotificationsViewModel
NewFragment + NewViewModel — новый фрагмент
4. Создание layout-файлов
Для каждого фрагмента создан XML-файл разметки:
fragment_home.xml
fragment_dashboard.xml
fragment_notifications.xml
fragment_new.xml
5. Настройка Navigation Graph
Создан файл mobile_navigation.xml
Настроены все 4 фрагмента с их ID и путями
Установлен стартовый фрагмент (Home)
6. Настройка MainActivity
Добавлен BottomNavigationView
Настроен NavController

В AppBarConfiguration добавлен ID нового фрагмента

Результат:
✅ В приложении появилась новая кнопка "New" в нижней панели навигации
✅ При нажатии на кнопку открывается новый фрагмент
✅ Приложение работает корректно, навигация между всеми 4 фрагментами осуществляется без ошибок
