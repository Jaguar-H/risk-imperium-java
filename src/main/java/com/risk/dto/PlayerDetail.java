package com.risk.dto;

import com.risk.model.Avatar;

public record PlayerDetail(String name, String id, Avatar avatar, boolean isHost) {
}
