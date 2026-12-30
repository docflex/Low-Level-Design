package com.scaler.Splitwise.homework;

/** Reads ids written as u4 (a user) or g1 (a group); "-" means no group. */
final class Ids {
    private Ids() {
    }

    static int user(String token) {
        return parse(token, 'u');
    }

    static Integer groupOrNone(String token) {
        return token.equals("-") ? null : parse(token, 'g');
    }

    static int parse(String token, char prefix) {
        if (token.length() < 2 || token.charAt(0) != prefix) {
            throw new IllegalArgumentException(
                    "expected " + prefix + "<id>, got " + token);
        }
        return Integer.parseInt(token.substring(1));
    }
}
