package com.example.jwt.user;

import java.util.List;

public record UsersResponse(List<UserSummary> users) {
}
