package org.factoriaf5.project_inside_out.ui;

import java.util.Scanner;

import org.factoriaf5.project_inside_out.service.MomentService;

public class ConsoleUI {

    private final MomentService service;
    private final Scanner scanner;

    public ConsoleUI(MomentService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }
}