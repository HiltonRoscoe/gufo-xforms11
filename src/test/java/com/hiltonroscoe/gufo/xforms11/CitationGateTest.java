package com.hiltonroscoe.gufo.xforms11;

import com.hiltonroscoe.gufo.harness.Bundled;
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
 * Citation records stay out of the reasoned gate.
 * A cited edition that differs from the modeled edition is not imported from this module.
 */
class CitationGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xforms/citations#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String CITATION = "https://hiltonroscoe.com/ns/gufo/citation#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void citationsStayOutsideTheReasonedSpine() throws Exception {
        Path file = ROOT.resolve("ontology/citations.ttl");
        String text = Files.readString(file, StandardCharsets.UTF_8);
        for (String iri : List.of(
                "https://hiltonroscoe.com/ns/gufo/xpath10#",
                "https://hiltonroscoe.com/ns/gufo/xmlbase#",
                "https://hiltonroscoe.com/ns/gufo/xmlbase#base-uri",
                "https://hiltonroscoe.com/ns/gufo/xml#",
                "https://hiltonroscoe.com/ns/gufo/xmlns#",
                "https://hiltonroscoe.com/ns/gufo/uri#",
                "https://hiltonroscoe.com/ns/gufo/xdm#",
                "https://hiltonroscoe.com/ns/gufo/xslt30#",
                "https://hiltonroscoe.com/ns/gufo/xsddt#",
                "https://hiltonroscoe.com/ns/gufo/xsdstr#",
                "https://hiltonroscoe.com/ns/gufo/c14n#",
                "https://hiltonroscoe.com/ns/gufo/xmlmedia#")) {
            assertFalse(text.contains("owl:imports <" + iri + ">"), iri);
        }
        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology/foundational.ttl").normalize();
        Path citation = ROOT.resolve("..").resolve("gufo-citation").resolve("ontology/gufo-citation.ttl").normalize();
        assertTrue(Files.isRegularFile(markup), markup.toString());
        assertTrue(Files.isRegularFile(citation), citation.toString());

        var gate = new Gate(NS, List.of(file), List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(CITATION, citation)),
                List.of(Bundled.gufoShapes()), List.of(), null);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
