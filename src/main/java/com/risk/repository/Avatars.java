package com.risk.repository;

import com.risk.model.Avatar;

import java.util.List;
import java.util.Random;

public class Avatars {

    public static final List<Avatar> AVATARS = List.of(
            new Avatar("/assets/avatar_1.png"),
            new Avatar("/assets/avatar_2.png"),
            new Avatar("/assets/avatar_3.png"),
            new Avatar("/assets/avatar_4.png"),
            new Avatar("/assets/avatar_5.png"),
            new Avatar("/assets/avatar_6.png")
    );

    public  static Avatar get() {
        Random random = new Random();
        return AVATARS.get(random.nextInt(AVATARS.size()));
    }
}
