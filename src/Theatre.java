import java.util.ArrayList;
public class Theatre {

    public static void main(String[] args) {
        // 1. Создаём актёров и режиссёров
        Actor actor1 = new Actor("Иван", "Иванов", "мужской", 180);
        Actor actor2 = new Actor("Мария", "Петрова", "женский", 170);
        Actor actor3 = new Actor("Алексей", "Сидоров", "мужской", 185);

        Director director1 = new Director("Пётр", "Смирнов", "мужской", 10);
        Director director2 = new Director("Анна", "Козлова", "женский", 7);

        // 2. Создаём автора музыки и хореографа (только как Person)
        Person musicAuthor = new Person("Сергей", "Прокофьев", "мужской");
        Person choreographer = new Person("Юрий", "Григорович", "мужской");

        // 3. Создаём спектакли (передаём строки через getName() + getSurname())
        Show regularShow = new Show("Драма времён", 120, director1, new ArrayList<>());
        Opera operaShow = new Opera(
                "Евгений Онегин", 150, director2, new ArrayList<>(),
                musicAuthor.getName() + " " + musicAuthor.getSurname(),
                "Текст либретто оперы...", 50
        );
        Ballet balletShow = new Ballet(
                "Щелкунчик", 110, director1, new ArrayList<>(),
                musicAuthor.getName() + " " + musicAuthor.getSurname(),
                "Текст либретто балета...",
                choreographer.getName() + " " + choreographer.getSurname()
        );

        // 4. Распределяем актёров по спектаклям
        regularShow.addActor(actor1);
        regularShow.addActor(actor2);
        operaShow.addActor(actor2);
        operaShow.addActor(actor3);
        balletShow.addActor(actor1);
        balletShow.addActor(actor3);

        // 5. Выводим списки актёров для каждого спектакля
        System.out.println("=== СПИСКИ АКТЁРОВ ДО ЗАМЕНЫ ===");
        regularShow.printActorList();
        operaShow.printActorList();
        balletShow.printActorList();

        // 6. Заменяем актёра в одном из спектаклей
        System.out.println("\n=== ЗАМЕНА АКТЁРА В БАЛЕТЕ ===");
        balletShow.replaceActor(actor1, actor2);
        balletShow.printActorList();

        // 7. Пытаемся заменить несуществующего актёра
        System.out.println("\n=== ПОПЫТКА ЗАМЕНИТЬ НЕСУЩЕСТВУЮЩЕГО АКТЁРА ===");
        balletShow.replaceActor(
                new Actor("Неизвестный", "Актёр", "мужской", 175),
                actor1
        );

        // 8. Выводим либретто для оперы и балета
        System.out.println("\n=== ЛИБРЕТТО ОПЕРЫ ===");
        operaShow.printLibrettoText();

        System.out.println("\n=== ЛИБРЕТТО БАЛЕТА ===");
        balletShow.printLibrettoText();
    }
}