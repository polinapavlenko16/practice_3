# practice_3

# Вложенные классы, обработка событий и GUI-приложения на Swing

Данный репозиторий содержит решения трёх частей практической работы № 3. В ходе работы освоены создание оконных приложений на Swing (JFrame, JPanel, JButton, JLabel, JComboBox, меню), статические члены класса и константы (класс Circle, массивы объектов, StopWatch), а также вложенные и внутренние классы — статические, нестатические, локальные и анонимные — и механизм обработки событий через интерфейс ActionListener.

## Структура проекта

Код разделён на три независимые директории, соответствующие трём частям практики:

part1_swing — Основы Swing: JFrame, JPanel, JButton, JLabel, размещение компонентов, программа-счётчик футбольного матча, массив из 10 объектов Circle со случайными радиусами.

part2_circle — Статические переменные и константы: класс Circle с полями radius/numberOfObjects, статический метод getNumberOfObjects(), массив объектов Circle, вычисление суммарной площади, задачи на модификатор static, класс StopWatch для измерения времени выполнения кода.

part3_gui_events — Вложенные и внутренние классы, обработка событий: калькулятор на анонимном ActionListener, выбор страны через JComboBox, приложение с меню и кнопками, кнопочный калькулятор с внутренним классом-обработчиком.

## Содержание выполненных работ

## Часть 1. Основы Swing

FirstGui. Окно JFrame с заголовком "My First GUI", закрытием через setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE), размером 300×300 и одной кнопкой JButton("Press"), добавленной в контент-панель окна.

SecondGui. То же окно с двумя кнопками, добавленными в контент-панель последовательно — демонстрация того, что без менеджера раскладки компоненты накладываются друг на друга.

ThirdGui. Правильное размещение: кнопки помещаются на JPanel, панель добавляется в окно, вызов frame.pack() подгоняет размер окна под содержимое. Показано, что раскладка панели задаётся setLayout().

LabelDemo. Метка JLabel с текстом и выравниванием JLabel.CENTER, добавленная прямо в окно.

FootballScore. Окно с двумя кнопками ("AC Milan", "Real Madrid"), метками "Result: 0 X 0", "Last Scorer: N/A" и "Winner: DRAW". Нажатие на кнопку увеличивает счёт соответствующей команды, обновляет результат, запоминает последнего забившего и определяет победителя (при 2:0 и выше — "AC Milan", при равенстве — "DRAW").

CircleArrayDemo. Массив из 10 объектов Circle, создаваемых в цикле for; радиус каждого — случайное значение через Math.random(). Вывод радиусов и площадей всех кругов, подсчёт суммарной площади.

## Часть 2. Статические члены, массивы объектов, StopWatch

Класс Circle. Поле экземпляра double radius; статическая переменная static int numberOfObjects = 0, увеличиваемая в обоих конструкторах (по умолчанию радиус 1.0 и с параметром); константа final static double PI = 3.14159265358979323846; статический метод getNumberOfObjects(); метод экземпляра getArea() через Math.PI.

TestCircleWithStaticMembers. До создания объектов Circle.numberOfObjects равно 0; после new Circle() — 1, после new Circle(5) — 2; изменение c1.radius = 9 меняет поле экземпляра только у c1 и не влияет на c2; обращение к статическому полю через имя класса Circle.numberOfObjects и через Circle.getNumberOfObjects().

TotalArea. Метод createCircleArray() создаёт массив из 5 кругов со случайными радиусами (Math.random() * 100); printCircleArray() выводит радиус и площадь каждого; sum(Circle[]) суммирует площади.

TestStatic. Задание 1: допустимые и недопустимые обращения к полям/методам класса F. Задание 2: расстановка static в классе Test. Задание 3: исправление ошибки вызова метода экземпляра method1() из статического main — метод делается статическим либо создаётся объект new C().

TestDate. Массив java.util.Date[10] создан, но элемент dates[0] равен null — вызов dates[0].toString() даёт NullPointerException; программа демонстрирует, что массив объектов не создаёт сами объекты.

StopWatch. Класс с полями startTime/endTime и геттерами, методами start() (фиксирует startTime), stop() (фиксирует время окончания) и getElapsedTime() (прошедшее время в миллисекундах). Проверка — измерение времени выполнения цикла из 100 000 итераций.

## Часть 3. Вложенные классы и обработка событий

Calculator. Калькулятор по образцу листинга 15.6: два текстовых поля для чисел, четыре кнопки (+, −, *, /), один анонимный ActionListener на все кнопки, источник события определяется через getSource(). Деление на ноль перехватывается (ArithmeticException) и выводится в диалоговом окне ошибки; некорректный ввод — NumberFormatException с сообщением "Введите числа!". Результат — в JLabel.

CountryInfo. Выбор страны через JComboBox: Австралия, Китай, Англия, Россия. При выборе пункта анонимный ItemListener (реакция только на ItemEvent.SELECTED) выводит в нередактируемую JTextArea в JScrollPane информацию о стране: столица и характерный факт.

MenuApp. Приложение с меню JMenuBar/JMenu/JMenuItem: "Файл" (Сохранить, Выйти), "Правка" (Копировать, Вырезать, Вставить), "Справка" (О программе); две кнопки "Button 1"/"Button 2" и JTextArea в JScrollPane. "Сохранить" — диалог подтверждения, "Выйти" — System.exit(0), пункты "Правка" вызывают copy()/cut()/paste() текстовой области, "О программе" — диалог с названием работы, кнопки дописывают строки в текстовую область. Классы по замечанию методички: GridLayout, JButton, JFrame, JMenu, JMenuBar, JMenuItem, JPanel, JTextArea.

CalcPanel. Кнопочный калькулятор вида рис. 15.10: панель GridLayout(4, 4) с цифрами 0–9, точкой, операциями и "=". Логика — во внутреннем (inner) классе ButtonHandler implements ActionListener: цифры дописываются в JTextField (выравнивание вправо), операция запоминает первое число, "=вычисляет черезswitch и выводит результат; деление на ноль даёт «Error». Внутренний класс имеет доступ к полям главного окна (num1, num2, operator, display`) без передачи параметров — демонстрация нестатического вложенного класса.

## Использованные классы и методы

Swing/AWT: JFrame, JPanel, JButton, JLabel, JTextField, JTextArea, JComboBox, JScrollPane, JMenuBar, JMenu, JMenuItem, JOptionPane, менеджеры раскладки FlowLayout, BorderLayout, GridLayout, setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE), pack(), EventQueue.invokeLater(...).

Статические члены: static int numberOfObjects, static int getNumberOfObjects(), final static double PI, обращение через имя класса Circle.numberOfObjects и через экземпляр, статический метод не может обращаться к полям экземпляра без ссылки на объект.

Массивы объектов: Circle[] circleArray = new Circle[10] — массив из 10 ссылок, инициализация в цикле circleArray[i] = new Circle(), вызов метода экземпляра circleArray[1].getArea(), Math.random() для случайного радиуса.

Измерение времени: System.currentTimeMillis(), класс StopWatch с start(), stop(), getElapsedTime().

Вложенные классы: статический вложенный (public static class Nested), нестатический внутренний (public class Inner, создание outer.new Inner(), доступ к приватным полям), локальный (в блоке метода, ограничения: без модификаторов доступа, без статических объявлений, доступ к final-переменным метода), анонимный (new ActionListener() { public void actionPerformed(ActionEvent e) { ... } } — без имени, без конструктора, один экземпляр, короткое тело).

Обработка событий: ActionListener (пакет java.awt.event), метод actionPerformed(ActionEvent e), регистрация component.addActionListener(...), определение источника через getSource(), ItemListener/itemStateChanged для JComboBox, исключения NumberFormatException и ArithmeticException с диалогами JOptionPane.ERROR_MESSAGE.
