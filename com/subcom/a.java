package com.subcom;

import static com.a.greet;
// import static packages_static.message; packages_static class is not in a package, (in a default package) and nothing can
// be imported form them.
import static com.subcom.b.caller;
public class a {
    public static void main(String[] args) {
        System.err.println("I am the duplicate class a");
        greet();
        // message();
        caller();
    }
}
