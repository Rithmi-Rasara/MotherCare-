package com.nibm.mothercare.controller;

import com.nibm.mothercare.entity.Reminder;
import com.nibm.mothercare.service.ReminderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reminders")
@CrossOrigin
public class ReminderController {

    private final ReminderService reminderService;

    public ReminderController(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    // Add Reminder
    @PostMapping("/save")
    public Reminder saveReminder(@RequestBody Reminder reminder) {
        return reminderService.saveReminder(reminder);
    }

    // Get All Reminders for Mother
    @GetMapping("/mother/{motherId}")
    public List<Reminder> getReminders(
            @PathVariable Integer motherId) {

        return reminderService.getRemindersByMother(motherId);
    }

    // Get Reminders by Type
    @GetMapping("/mother/{motherId}/type/{type}")
    public List<Reminder> getRemindersByType(
            @PathVariable Integer motherId,
            @PathVariable String type) {

        return reminderService.getRemindersByType(motherId, type);
    }

    // Update Reminder Status
    @PutMapping("/status/{reminderId}")
    public Reminder updateReminderStatus(
            @PathVariable Integer reminderId,
            @RequestParam String status) {

        return reminderService.updateReminderStatus(
                reminderId, status
        );
    }

    // Delete Reminder
    @DeleteMapping("/delete/{reminderId}")
    public String deleteReminder(
            @PathVariable Integer reminderId) {

        reminderService.deleteReminder(reminderId);

        return "Reminder deleted successfully";
    }
}