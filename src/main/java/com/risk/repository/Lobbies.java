package com.risk.repository;

import com.risk.model.Lobby;
import org.springframework.stereotype.Repository;

import java.util.HashMap;

@Repository
public class Lobbies extends HashMap<String, Lobby> {
}
