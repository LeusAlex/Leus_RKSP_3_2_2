package ru.leus.data_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.leus.data_service.dao.UserEventDAO;
import ru.leus.data_service.api.EventsApi;
import ru.leus.data_service.model.UserEvent;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserEventController implements EventsApi {

    private final UserEventDAO userEventDAO;

    @Override
    public ResponseEntity<Object> eventsPost(List<UserEvent> userEvent) {
        //передаем список событий для вставки в БД
        userEventDAO.insertUserEvents(userEvent);
        //возвращаем статус клиенту
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}