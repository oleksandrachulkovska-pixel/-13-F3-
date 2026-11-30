package ua.edu.lab.service;

import ua.edu.lab.dao.RecordDAO;
import ua.edu.lab.model.Record;
import java.time.LocalDate;
import java.util.List;

public class RecordService {
    private final RecordDAO dao = new RecordDAO();

    public List<Record> getAll() { return dao.getAll(); }
    public Record getById(int id) { return dao.getById(id); }

    public Record add(Record record) {
        validate(record);
        return dao.add(record);
    }

    public boolean update(Record record) {
        validate(record);
        if (record.getId() <= 0) throw new IllegalArgumentException("ID має бути додатним");
        return dao.update(record);
    }

    public boolean delete(int id) {
        if (id <= 0) throw new IllegalArgumentException("ID має бути додатним");
        return dao.delete(id);
    }

    public void validate(Record record) {
        if (record == null) throw new IllegalArgumentException("Дані підписки відсутні");
        if (record.getUsername() == null || record.getUsername().isBlank())
            throw new IllegalArgumentException("Введіть ім'я користувача");
        if (record.getSubscriptionType() == null || record.getSubscriptionType().isBlank())
            throw new IllegalArgumentException("Введіть тип підписки");
        if (record.getEndDate() == null)
            throw new IllegalArgumentException("Вкажіть дату завершення");
    }
}
