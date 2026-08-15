package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession singleTrainingSession = new TrainingSession(
                group,
                coach,
                DayOfWeek.MONDAY,
                new TimeOfDay(13, 0)
        );

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> mondaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        Assertions.assertEquals(1, mondaySessions.size());
        Assertions.assertSame(singleTrainingSession, mondaySessions.get(0));

        List<TrainingSession> tuesdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        Assertions.assertTrue(tuesdaySessions.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );

        Group groupAdult = new Group(
                "Акробатика для взрослых",
                Age.ADULT,
                90
        );

        TrainingSession thursdayAdultTrainingSession =
                new TrainingSession(
                        groupAdult,
                        coach,
                        DayOfWeek.THURSDAY,
                        new TimeOfDay(20, 0)
                );

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group(
                "Акробатика для детей",
                Age.CHILD,
                60
        );

        TrainingSession mondayChildTrainingSession =
                new TrainingSession(
                        groupChild,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                );

        TrainingSession thursdayChildTrainingSession =
                new TrainingSession(
                        groupChild,
                        coach,
                        DayOfWeek.THURSDAY,
                        new TimeOfDay(13, 0)
                );

        TrainingSession saturdayChildTrainingSession =
                new TrainingSession(
                        groupChild,
                        coach,
                        DayOfWeek.SATURDAY,
                        new TimeOfDay(10, 0)
                );

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        List<TrainingSession> mondaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        Assertions.assertEquals(1, mondaySessions.size());
        Assertions.assertSame(
                mondayChildTrainingSession,
                mondaySessions.get(0)
        );

        List<TrainingSession> thursdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);

        Assertions.assertEquals(2, thursdaySessions.size());

        Assertions.assertSame(
                thursdayChildTrainingSession,
                thursdaySessions.get(0)
        );

        Assertions.assertSame(
                thursdayAdultTrainingSession,
                thursdaySessions.get(1)
        );

        List<TrainingSession> tuesdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        Assertions.assertTrue(tuesdaySessions.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group(
                "Акробатика для детей",
                Age.CHILD,
                60
        );

        Coach coach = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );

        TrainingSession singleTrainingSession =
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                );

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> sessionsAt13 =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                );

        Assertions.assertEquals(1, sessionsAt13.size());
        Assertions.assertSame(
                singleTrainingSession,
                sessionsAt13.get(0)
        );

        List<TrainingSession> sessionsAt14 =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY,
                        new TimeOfDay(14, 0)
                );

        Assertions.assertTrue(sessionsAt14.isEmpty());
    }

    @Test
    void testGetCountByCoachesSingleCoach() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );

        Group group = new Group(
                "Акробатика для детей",
                Age.CHILD,
                60
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(10, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.WEDNESDAY,
                        new TimeOfDay(12, 0)
                )
        );

        List<CounterOfTrainings> result =
                timetable.getCountByCoaches();

        Assertions.assertEquals(1, result.size());
        Assertions.assertSame(coach, result.get(0).getCoach());
        Assertions.assertEquals(2, result.get(0).getCount());
    }

    @Test
    void testGetCountByCoachesSortedDescending() {
        Timetable timetable = new Timetable();

        Coach firstCoach = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );

        Coach secondCoach = new Coach(
                "Семёнов",
                "Виктор",
                "Константинович"
        );

        Group group = new Group(
                "Акробатика",
                Age.ADULT,
                90
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        firstCoach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(10, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        firstCoach,
                        DayOfWeek.WEDNESDAY,
                        new TimeOfDay(10, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        firstCoach,
                        DayOfWeek.FRIDAY,
                        new TimeOfDay(10, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        secondCoach,
                        DayOfWeek.TUESDAY,
                        new TimeOfDay(15, 0)
                )
        );

        List<CounterOfTrainings> result =
                timetable.getCountByCoaches();

        Assertions.assertEquals(2, result.size());

        Assertions.assertSame(
                firstCoach,
                result.get(0).getCoach()
        );
        Assertions.assertEquals(
                3,
                result.get(0).getCount()
        );

        Assertions.assertSame(
                secondCoach,
                result.get(1).getCoach()
        );
        Assertions.assertEquals(
                1,
                result.get(1).getCount()
        );
    }

    @Test
    void testGetCountByCoachesSameCoachDifferentObjects() {
        Timetable timetable = new Timetable();

        Coach firstCoach = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );

        Coach sameCoach = new Coach(
                "Васильев",
                "Николай",
                "Сергеевич"
        );

        Group group = new Group(
                "Акробатика для детей",
                Age.CHILD,
                60
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        firstCoach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                )
        );

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        sameCoach,
                        DayOfWeek.FRIDAY,
                        new TimeOfDay(13, 0)
                )
        );

        List<CounterOfTrainings> result =
                timetable.getCountByCoaches();

        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(2, result.get(0).getCount());

        Assertions.assertEquals(
                firstCoach,
                result.get(0).getCoach()
        );
    }
}