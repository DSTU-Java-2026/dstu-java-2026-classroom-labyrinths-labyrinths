package ru.dstu.labyrinths;

import ru.dstu.labyrinths.cli.CommandLineParser;

public class Main {
    public static void main(String[] args) {
        CommandLineParser parser = new CommandLineParser();
        parser.parseAndExecute(args);
    }
}
