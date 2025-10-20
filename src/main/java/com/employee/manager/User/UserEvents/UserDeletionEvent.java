package com.employee.manager.User.UserEvents;

import java.util.UUID;

public record UserDeletionEvent(
        Long id ,
        UUID tracking_id
) {
}
