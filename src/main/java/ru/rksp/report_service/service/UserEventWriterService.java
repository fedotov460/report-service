package ru.rksp.report_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import ru.rksp.report_service.dto.UserEventRequest;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class UserEventWriterService {

    private final JdbcTemplate jdbcTemplate;

    public int writeEvents(List<UserEventRequest> events) {
        String sql = """
            INSERT INTO analytics.user_events
            (event_date, event_time, id, event_type)
            VALUES (?, ?, ?, ?)
        """;

        AtomicLong idGenerator = new AtomicLong(System.currentTimeMillis());

        jdbcTemplate.batchUpdate(sql, events, events.size(), (ps, e) -> {
            LocalDate date = e.getEventTime()
                    .atZoneSameInstant(ZoneOffset.UTC)
                    .toLocalDate();

            ps.setObject(1, date);
            ps.setObject(2, e.getEventTime().toInstant());
            ps.setLong(3, idGenerator.getAndIncrement());
            ps.setString(4, e.getEventType());
        });

        return events.size();
    }
}
