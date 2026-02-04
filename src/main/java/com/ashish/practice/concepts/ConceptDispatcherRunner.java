package com.ashish.practice.concepts;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConceptDispatcherRunner implements CommandLineRunner {
	private final List<ConceptRunner> runners;

	public ConceptDispatcherRunner(List<ConceptRunner> runners) {
		this.runners = runners;
	}

	@Override
	public void run(String... args) {
		String conceptId = null;
		for (int i = 0; i < args.length; i++) {
			String arg = args[i];
			if (arg == null) {
				continue;
			}

			if (arg.startsWith("--concept=")) {
				conceptId = arg.substring("--concept=".length());
				break;
			}

			if ("--concept".equals(arg) && i + 1 < args.length) {
				conceptId = args[i + 1];
				break;
			}
		}

		Map<String, ConceptRunner> byId = new LinkedHashMap<>();
		for (ConceptRunner r : runners) {
			byId.put(r.id(), r);
		}

		if (conceptId == null || conceptId.isBlank()) {
			System.out.println("No concept selected. Run with --concept=<id>");
			printAvailable(byId);
			return;
		}

		ConceptRunner selected = byId.get(conceptId);
		if (selected == null) {
			System.out.println("Unknown concept: " + conceptId);
			printAvailable(byId);
			return;
		}

		System.out.println("Running concept " + selected.id() + ": " + selected.description());
		selected.run();
	}

	private static void printAvailable(Map<String, ConceptRunner> byId) {
		System.out.println("Available concepts:");
		for (ConceptRunner r : byId.values()) {
			System.out.println("- " + r.id() + " : " + r.description());
		}
	}
}
