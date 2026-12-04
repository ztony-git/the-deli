package com.pluralsight.cli;

import com.pluralsight.ui.UserInterface;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CliRunner implements CommandLineRunner {
    private final UserInterface ui;

    public CliRunner(UserInterface ui) {
        this.ui = ui;
    }

    @Override
    public void run(String... args) throws Exception {
        ui.display();
    }
}
