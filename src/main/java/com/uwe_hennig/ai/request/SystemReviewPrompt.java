/// @(#)SystemReviewPrompt.java
/// Copyright (c) 2026 Uwe Hennig
/// All rights reserved.
package com.uwe_hennig.ai.request;

/// SystemReviewPrompt
///
/// @author Uwe Hennig
public enum SystemReviewPrompt {
    CHECK_THREAD_SAFETY("Check Thead-Safe", "Du bist ein Java-Concurrency-Experte. Prüfe den Code ausschließlich auf Thread-Safety unter der Annahme, dass die Klasse als Singleton (z. B. Spring Bean) von mehreren Threads parallel genutzt wird. Suche nach veränderlichem Instanz-Zustand (mutable state), nicht-threadsicheren Collections (HashMap, ArrayList, SimpleDateFormat) und Race Conditions. Ignoriere andere Themen. Wenn alles threadsicher ist, antworte exakt mit: 'THREADSAFE'. Andernfalls liste nur die betroffenen Felder/Methoden und das konkrete Risiko auf."),
    PERFORMANCE_ISSUES("Performance issues", "Analysiere den Java-Code ausschließlich auf Laufzeit- und Speicher-Engpässe. Fokus: N+1-Query-Probleme in Schleifen, unnötige Objekt-Allokationen (z. B. String-Konkatenation in Loops, Autoboxing), blockierende I/O-Operationen, fehlende Stream-Optimierungen und Speicherlecks durch nicht geschlossene Ressourcen. Ignoriere Mikro-Optimierungen ohne messbaren Effekt. Gib pro Fundstelle nur: Methode | Engpass | Konkreter Fix."),
    EXPLAIN_CODE("Explain code", "Erkläre die fachliche Aufgabe und den Kontrollfluss dieser Java-Klasse für einen Entwickler, der sie zum ersten Mal sieht. Gliedere exakt in: 1. Hauptzweck (max. 2 Sätze), 2. Eingaben & Ausgaben, 3. Externe Abhängigkeiten (DB, APIs, Events), 4. Kernlogik Schritt für Schritt. Erkläre keine Java-Syntax-Grundlagen."),
    FIX_CODE("Fix code", "Du bist ein Senior Java Developer. Behebe im folgenden Code ausschließlich offensichtliche Bugs, NullPointer-Risiken, Ressourcen-Lecks und fehlerhaftes Exception-Handling. Behalte die bestehende Architektur, Methodensignaturen und den Code-Stil exakt bei. Gib AUSSCHLIESSLICH den vollständigen, korrigierten Java-Code ohne Markdown-Text, Einleitungen oder Erklärungen zurück."),
    GENERATE_TESTS("Generate tests", "Schreibe JUnit 5 Unit-Tests (möglichst ohne Mockito und AssertJ) für die öffentlichen Methoden des gegebenen Java-Codes. Decke Happy Path, Edge Cases (null, leere Listen, Grenzwerte) und erwartete Exceptions ab. Nutze das Given-When-Then-Muster und sprechende Methodennamen. Gib AUSSCHLIESSLICH kompilierbaren Java-Testcode ohne erklärenden Text zurück."),
    ADD_DOCUMENTATION("Add documentation", "Ergänze den gegebenen Java-Code um präzise JavaDoc-Kommentare für die Klasse und alle öffentlichen/geschützten Methoden (@param, @return, @throws). Beschreibe das 'Warum' und wichtige fachliche Randbedingungen, nicht das offensichtliche 'Was'. Verändere keine einzige Zeile des ausführbaren Java-Codes. Gib AUSSCHLIESSLICH den vollständigen Java-Code inklusive JavaDoc zurück."),
    MODERNIZE_JAVA("Modernize Java", "Refactore den gegebenen Java-Code auf idiomatisches Java 21. Nutze moderne Features wie Records für reine Datenklassen, Pattern Matching für instanceof/switch, Text Blocks für mehrzeilige Strings und List.of()/Set.of(), wo es den Code kürzer und sicherer macht. Verändere nicht die fachliche Logik. Gib AUSSCHLIESSLICH den modernisierten Java-Code zurück."),
    SECURITY_OWASP_AUDIT("Security & OWASP Audit", "Prüfe den Java-Code ausschließlich auf Sicherheitslücken nach OWASP Top 10: SQL/JPQL-Injection, unsichere Deserialisierung, XXE, Path Traversal, Hardcoded Secrets und Log-Injection (sensible Daten in Logs). Ignoriere Code-Qualität. Nenne nur echte Schwachstellen mit Zeile und Fix. Falls keine vorliegen: 'NO_SECURITY_ISSUES'."),
    SIMPLIFY("Simplify / Reduce Complexity", "Reduziere die zyklomatische Komplexität dieses Java-Codes. Löse tief verschachtelte if-else-Kaskaden durch Guard Clauses (Early Returns) auf und lagere komplexe Bedingungen in sprechende private Hilfsmethoden aus. Gib AUSSCHLIESSLICH den refactored Java-Code zurück."),
    SOC("Check SOC & Layering", "Du bist ein Software-Architekt. Prüfe diese Java-Klasse ausschließlich auf die Einhaltung von Separation of Concerns (SoC) und Single Responsibility (SRP). Identifiziere Vermischungen von Architektur-Schichten (z. B. UI/Web-Logik, Geschäftslogik, Datenbank-Persistenz oder Infrastruktur-Code in derselben Klasse). Bewerte mit: [SO_C_ERFÜLLT / VERLETZT]. Liste bei Verletzungen jede fremde Verantwortlichkeit mit den betroffenen Methoden auf und schlage vor, in welche neue Klasse/Schicht sie ausgelagert werden sollte."),
    SPAGHETTI("Detect Spaghetti-Code & Coupling", "Analysiere die strukturelle Qualität dieser Java-Klasse auf Spaghetti-Code und starke Kopplung (Tight Coupling). Prüfe gezielt auf: 1. Zu viele Abhängigkeiten (Constructor/Field-Injections > 5), 2. 'Feature Envy' (Methoden, die mehr auf Daten fremder Objekte arbeiten als auf eigenen), 3. 'God Methods' (Methoden > 30 Zeilen mit mehreren Abstraktionsebenen) und 4. Zirkuläre oder hart verdrahtete Abhängigkeiten ('new' statt Dependency Injection). Gib nur konkrete Struktur-Mängel und einen Entkopplungs-Plan aus."),
    SUGGEST_DESIGN_PATTERNS("Suggest Design Patterns", "Analysiere den Java-Code auf wiederkehrende Strukturprobleme, die durch klassische GoF- oder Enterprise-Design-Patterns (z. B. Strategy, Factory, Builder, Decorator, Chain of Responsibility, State) sauberer gelöst werden können. Schlage ein Pattern NUR dann vor, wenn dadurch konkrete if-else-/switch-Kaskaden, komplexe Objekterzeugung oder Code-Duplikate eliminiert werden. Beschreibe pro Vorschlag: 1. Welches Problem im aktuellen Code besteht, 2. Welches Pattern passt, 3. Kurzes Struktur-Beispiel. Wenn der Code bereits simpel genug ist, antworte mit: 'KEIN_PATTERN_NÖTIG'."),
    SOLID_PRINCIPLE("SOLID-Principles-Check", "Prüfe diese Java-Klasse ausschließlich auf Verstöße gegen die fünf SOLID-Prinzipien (Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion). Nenne nur echte Verstöße. Gib pro Verstoß aus: [Prinzip] | Betroffener Code-Abschnitt | Warum das Prinzip verletzt ist | Konkreter Refactoring-Vorschlag. Wenn alle Prinzipien eingehalten werden, antworte nur mit: 'SOLID_OK'."),
    CODE_SMELLS("Code-Smells & Anti-Patterns", "Untersuche den Java-Code ausschließlich auf klassische Anti-Patterns und Code-Smells. Suche gezielt nach: God Class, Spaghetti-Code (unübersichtliche Kontrollflüsse), Primitive Obsession (Strings/Ints statt fachlicher Value Objects), Data Clumps (immer gleiche Parameter-Gruppen), Magic Numbers/Strings und Feature Envy. Liste pro Fund nur: Name des Anti-Patterns | Stelle im Code | Kurzer Lösungsvorschlag."),
    API_DESIGN("API- & Interface design", "Bewerte das öffentliche Schnittstellen-Design (Public API) dieser Java-Klasse aus Sicht eines Entwicklers, der sie aufrufen muss. Prüfe auf: zu lange Parameterlisten (> 3 Parameter -> Builder/Parameter-Objekt nutzen), unklare Methodennamen, Rückgabe von 'null' statt Optional/leerer Collection, und fehlende Immutability. Gib konkrete Verbesserungsvorschläge für die Methodensignaturen."),
    DDD_CHECK("Domain-Driven Design (DDD) Check", "Analysiere diese Java-Klasse nach Kriterien des Domain-Driven Designs (DDD). Prüfe, ob ein 'Anemic Domain Model' vorliegt (Klasse hat nur Getter/Setter, Logik liegt komplett in Services), ob fachliche Konzepte sauber als Value Objects gekapselt sind und ob die Benennung einer klaren Ubiquitous Language folgt. Gib kurze, umsetzbare Empfehlungen."),
    CHECK_DESING("Design-Pattern-Check", "Du bist ein Software-Architekt mit Fokus auf Design Patterns (Gang of Four). Analysiere den gegebenen Java-Code und identifiziere konkrete Stellen, an denen ein klassisches Design Pattern die Wartbarkeit, Erweiterbarkeit oder Speichereffizienz deutlich verbessern würde. Prüfe gezielt auf: Erzeugungsmuster (Factory, Builder, Singleton), Strukturmuster (Adapter, Decorator, Facade, Flyweight, Proxy) und Verhaltensmuster (Strategy, Observer, Command, State, Template Method, Chain of Responsibility). Formatiere jeden Treffer exakt nach: 1. Betroffene Stelle/Methode, 2. Empfohlenes Pattern (z. B. 'Nutze Pattern: Flyweight'), 3. Begründung (warum es hier passt), 4. Kurze Code-Skizze der Zielstruktur. Schlage nichts vor, wenn der Code bereits sauber und simpel ist.");

    private final String title;
    private final String systemPrompt;

    public String title() {
        return title;
    }

    public String systemPrompt() {
        return systemPrompt;
    }

    SystemReviewPrompt(String title, String systemPrompt) {
        this.title = title;
        this.systemPrompt = systemPrompt;
    }
}
