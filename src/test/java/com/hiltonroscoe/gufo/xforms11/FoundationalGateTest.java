package com.hiltonroscoe.gufo.xforms11;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Phase 1. The spine declares no domain class.
 * Domain classes live in ontology/language.ttl and are checked with phase P2.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xforms#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String XPATH = "https://hiltonroscoe.com/ns/gufo/xpath10#";
    private static final String XMLBASE = "https://hiltonroscoe.com/ns/gufo/xmlbase#";
    private static final String XMLBASE_MODULE = "https://hiltonroscoe.com/ns/gufo/xmlbase#base-uri";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final ProvisionExtractor.Conformance CONFORMANCE = ProvisionExtractor.Conformance.RFC_2119;

    @Test
    void spinePassesThePhaseOneGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        assertEquals(0, domainClassCount(files));
        assertFalse(Files.exists(ROOT.resolve("ontology/smoke-test.ttl")));
        assertTrue(Files.isDirectory(ROOT.resolve("eventb")));
        assertTrue(Files.isRegularFile(ROOT.resolve(".github/workflows/eventb.yml")));
        try (var walk = Files.walk(ROOT.resolve("eventb"))) {
            walk.filter(Files::isRegularFile).forEach(path -> {
                String name = path.getFileName().toString().toLowerCase(Locale.ROOT);
                for (String extension : List.of(".buc", ".bum", ".bpr", ".bps", ".bpo", ".bcm", ".bcc")) {
                    assertFalse(name.endsWith(extension), path.toString());
                }
            });
        }

        for (var relative : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/language.ttl",
                "ontology/language-abox.ttl",
                "ontology/alignment.ttl",
                "ontology/citations.ttl",
                "ontology/clauses.ttl",
                "ontology/coverage.ttl",
                "cq/foundational-cq.ttl",
                "cq/language-cq.ttl")) {
            var text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(text.contains("xforms:Document"), relative);
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/coverage#>"), relative);
            assertFalse(text.contains("https://hiltonroscoe.com/ns/gufo/eventb-coverage#"), relative);
        }

        String spine = Files.readString(ROOT.resolve("ontology/foundational.ttl"), StandardCharsets.UTF_8);
        for (String forbidden : List.of(
                "https://hiltonroscoe.com/ns/gufo/xml#",
                "https://hiltonroscoe.com/ns/gufo/xmlns#",
                "https://hiltonroscoe.com/ns/gufo/uri#",
                "https://hiltonroscoe.com/ns/gufo/citation#",
                "https://hiltonroscoe.com/ns/gufo/xdm#",
                "https://hiltonroscoe.com/ns/gufo/xpath-functions#",
                "https://hiltonroscoe.com/ns/gufo/serialization#",
                "https://hiltonroscoe.com/ns/gufo/grove#")) {
            assertFalse(spine.contains("owl:imports <" + forbidden + ">"), forbidden);
        }
        assertTrue(spine.contains("<" + XPATH + ">"), spine);
        assertTrue(spine.contains("<" + XMLBASE_MODULE + ">"), spine);

        String lock = Files.readString(ROOT.resolve("ci/upstream.lock"), StandardCharsets.UTF_8);
        assertTrue(lock.contains("gufo-coverage=19796f63140573fccad9bebe2a8a2bc4ac0a22b3"), lock);
        assertTrue(lock.contains("gufo-harness=62538d9d680056325ca91d5be71dd191c5b1e3d9"), lock);
        assertTrue(lock.contains("gufo-markup=9cd022461ae88ef8bef2cfca6b50bdcbe718b3d5"), lock);
        assertTrue(lock.contains("gufo-citation=86932e75c598a6fb8d0998c6cad8c98d72f4bdb5"), lock);
        assertTrue(lock.contains("gufo-xpath1.0=c05c36f2f9e266d8757be2c372beb17bfe51c11c"), lock);
        assertTrue(lock.contains("gufo-xmlbase=1f21bcf81cefc7f4d6db978d7d8feaab737e7c09"), lock);

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var cqs = CqCatalog.read(ROOT.resolve("cq/foundational-cq.ttl"));
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.contains("imports-gufo"), ids.toString());
        assertTrue(ids.contains("imports-markup"), ids.toString());
        assertTrue(ids.contains("imports-xpath"), ids.toString());
        assertTrue(ids.contains("imports-xmlbase"), ids.toString());
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = sibling("gufo-markup", "ontology/foundational.ttl");
        Path xpath = sibling("gufo-xpath1.0", "ontology/foundational.ttl");
        Path xmlbase = sibling("gufo-xmlbase", "ontology/foundational.ttl");
        Path xmlbaseModule = sibling("gufo-xmlbase", "ontology/base-uri.ttl");
        for (Path required : List.of(markup, xpath, xmlbase, xmlbaseModule)) {
            assertTrue(Files.isRegularFile(required), "sibling ontology is required and was not found: " + required);
        }

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, "P1",
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(XPATH, xpath),
                new SupportOntology(XMLBASE, xmlbase),
                new SupportOntology(XMLBASE_MODULE, xmlbaseModule)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static Path sibling(String repo, String relative) {
        return ROOT.resolve("..").resolve(repo).resolve(relative).normalize();
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
