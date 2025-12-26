package ru.leus.data_service.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.leus.data_service.model.UserEvent;

import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Repository
public class UserEventDAO {

    private final JdbcTemplate jdbcTemplate;

    public UserEventDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void insertUserEvents(List<UserEvent> userEvents) {
        //запрос для вставки данных
        String sql = "INSERT INTO db.user_events (id, event_type, event_time, event_date) VALUES (?, ?, ?, ?)";
        //вставляем данные
        jdbcTemplate.batchUpdate(sql, userEvents, 100, (PreparedStatement ps, UserEvent userEvent) -> {
            //генерируем случайный ID
            ps.setLong(1, Math.abs(UUID.randomUUID().getMostSignificantBits()));
            //берем тип события
            ps.setString(2, userEvent.getEventType());
            //преобразуем eventTime в Timestamp для колонки event_time
            ps.setTimestamp(3, Timestamp.from(userEvent.getEventTime().toInstant()));
            //выделяем дату для колонки event_date
            ps.setDate(4, new java.sql.Date(userEvent.getEventTime().toInstant().toEpochMilli()));
        });
    }
}
