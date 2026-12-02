package com.scaler.LLD.Module_3.Class_2.mvc;

/** Prints each call going down through the layers and each result coming back up, indented by depth. */
final class CallTrace {
    private static int depth;

    private CallTrace() {
    }

    static void enter(String call) {
        System.out.println("  " + "    ".repeat(depth) + "-> " + call);
        depth++;
    }

    static <T> T exit(T result) {
        depth--;
        System.out.println("  " + "    ".repeat(depth) + "<- " + result);
        return result;
    }
}
