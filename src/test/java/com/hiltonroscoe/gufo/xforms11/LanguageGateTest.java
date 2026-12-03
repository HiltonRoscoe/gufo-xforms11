package com.hiltonroscoe.gufo.xforms11;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Phase 2. Coverage is global because this file list includes the language module.
 * The citation module is not in this file list.
 */
class LanguageGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xforms#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String XPATH = "https://hiltonroscoe.com/ns/gufo/xpath10#";
    private static final String XMLBASE = "https://hiltonroscoe.com/ns/gufo/xmlbase#";
    private static final String XMLBASE_MODULE = "https://hiltonroscoe.com/ns/gufo/xmlbase#base-uri";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void languagePassesTheGlobalGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/language.ttl"),
                ROOT.resolve("ontology/language-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        for (Path file : files) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains("xforms:Document"), file.toString());
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/coverage#>"), file.toString());
            for (String iri : List.of(
                    "https://hiltonroscoe.com/ns/gufo/xml#",
                    "https://hiltonroscoe.com/ns/gufo/xmlns#",
                    "https://hiltonroscoe.com/ns/gufo/uri#",
                    "https://hiltonroscoe.com/ns/gufo/citation#",
                    "https://hiltonroscoe.com/ns/gufo/xdm#",
                    "https://hiltonroscoe.com/ns/gufo/xpath-functions#",
                    "https://hiltonroscoe.com/ns/gufo/serialization#",
                    "https://hiltonroscoe.com/ns/gufo/grove#",
                    "https://hiltonroscoe.com/ns/gufo/xslt30#",
                    "https://hiltonroscoe.com/ns/gufo/xsddt#",
                    "https://hiltonroscoe.com/ns/gufo/xsdstr#")) {
                assertFalse(text.contains("owl:imports <" + iri + ">"), file + " " + iri);
            }
            assertFalse(text.contains("owl:ObjectProperty ;\n    rdfs:label \"aligns with\""), file.toString());
        }

        var cqs = CqCatalog.read(ROOT.resolve("cq/language-cq.ttl"));
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.contains("sample-input-is-form-control"), ids.toString());
        assertTrue(ids.contains("host-and-instance-inconsistent"), ids.toString());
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
                null, null, null,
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
}
