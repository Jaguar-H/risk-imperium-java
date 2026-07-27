package com.risk.repository;

import com.risk.model.User;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
public class Users extends HashMap<String, User> {
}
