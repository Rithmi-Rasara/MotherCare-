package com.nibm.mothercare.service;

import com.nibm.mothercare.entity.Reminder;
import com.nibm.mothercare.repository.ReminderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReminderService {

    private final ReminderRepository reminderRepository;

    public ReminderService(ReminderRepository reminderRepository) {
        this.reminderRepository = reminderRepository;
    }

    // Add Reminder
    public Reminder saveReminder(Reminder reminder) {

        if (reminder.getMotherId() == null) {
            throw new RuntimeException("Mother ID is required");
        }

        if (reminder.getReminderDate() == null ||
                reminder.getReminderDate().isEmpty()) {
            throw new RuntimeException("Reminder date is required");
        }

        if (reminder.getReminderTime() == null ||
                reminder.getReminderTime().isEmpty()) {
            throw new RuntimeException("Reminder time is required");
        }

        if (reminder.getStatus() == null ||
                reminder.getStatus().isEmpty()) {
            reminder.setStatus("PENDING");
        }

        return reminderRepository.save(reminder);
    }

    // Get All Reminders by Mother ID
    public List<Reminder> getRemindersByMother(Integer motherId) {

        return reminderRepository
                .findByMotherIdOrderByReminderDateAscReminderTimeAsc(motherId);
    }

    // Get Reminders by Type
    public List<Reminder> getRemindersByType(
            Integer motherId,
            String type) {

        return reminderRepository
                .findByMotherIdAndTypeOrderByReminderDateAscReminderTimeAsc(
                        motherId, type
                );
    }

    // Delete Reminder
    public void deleteReminder(Integer reminderId) {

        if (!reminderRepository.existsById(reminderId)) {
            throw new RuntimeException("Reminder not found");
        }

        reminderRepository.deleteById(reminderId);
    }

    // Update Reminder Status
    public Reminder updateReminderStatus(
            Integer reminderId,
            String status) {

        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() ->
                        new RuntimeException("Reminder not found"));

        reminder.setStatus(status);

        return reminderRepository.save(reminder);
    }
}