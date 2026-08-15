package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, List<TrainingSession>> timetable =
            new EnumMap<>(DayOfWeek.class);

    private final Map<DayOfWeek, Map<Integer, List<TrainingSession>>> sessionsByTime =
            new EnumMap<>(DayOfWeek.class);

    public Timetable() {
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new ArrayList<>());
            sessionsByTime.put(day, new HashMap<>());
        }
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();

        List<TrainingSession> sessions = timetable.get(day);
        sessions.add(trainingSession);

        // Сохраняем занятия сразу в порядке времени начала
        sessions.sort(
                Comparator.comparingInt(
                                (TrainingSession session) ->
                                        session.getTimeOfDay().getHours()
                        )
                        .thenComparingInt(
                                session ->
                                        session.getTimeOfDay().getMinutes()
                        )
        );

        int time = getTimeInMinutes(trainingSession.getTimeOfDay());

        // Отдельно сохраняем занятия для быстрого поиска
        // по конкретному дню и времени
        sessionsByTime
                .get(day)
                .computeIfAbsent(time, key -> new ArrayList<>())
                .add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(
            DayOfWeek dayOfWeek
    ) {
        return timetable.get(dayOfWeek);
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(
            DayOfWeek dayOfWeek,
            TimeOfDay timeOfDay
    ) {
        int time = getTimeInMinutes(timeOfDay);

        return sessionsByTime
                .get(dayOfWeek)
                .getOrDefault(time, Collections.emptyList());
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> countByCoach = new HashMap<>();

        // Считаем количество тренировок каждого тренера
        for (List<TrainingSession> sessions : timetable.values()) {
            for (TrainingSession session : sessions) {
                Coach coach = session.getCoach();

                countByCoach.merge(
                        coach,
                        1,
                        Integer::sum
                );
            }
        }

        List<CounterOfTrainings> result = new ArrayList<>();

        // Переводим данные из Map в список
        for (Map.Entry<Coach, Integer> entry : countByCoach.entrySet()) {
            result.add(
                    new CounterOfTrainings(
                            entry.getKey(),
                            entry.getValue()
                    )
            );
        }

        // Сначала должны идти тренеры,
        // которые проводят больше всего тренировок
        result.sort(
                Comparator.comparingInt(CounterOfTrainings::getCount)
                        .reversed()
        );

        return result;
    }

    private int getTimeInMinutes(TimeOfDay timeOfDay) {
        return timeOfDay.getHours() * 60
                + timeOfDay.getMinutes();
    }
}