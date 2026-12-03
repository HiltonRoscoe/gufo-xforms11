# gUFO-XForms 1.1

A gUFO specification ontology of XForms 1.1, W3C Recommendation 20 October 2009. Namespace `https://hiltonroscoe.com/ns/gufo/xforms#`. Turtle prefix `xforms`.

The pinned edition is `references/REC-xforms-20091020.html`. The errata document of the same day has an empty correction list. `xforms:errata` amends the recommendation, and that empty list changes no axiom.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. The spine imports gUFO, the markup middle ontology, XPath 1.0, and the XML Base base-uri module. It does not import XML 1.0, Namespaces, XSD, XSLT, or the URI ontology. Those edition differences are citation rows in `ontology/citations.ttl` and, for XML, `markup:alignsWith` in `ontology/alignment.ttl`.

Definitions in the Turtle are original wording. `xforms:specQuote` is declared and unused.

## Gate

```powershell
.\ci\gate.ps1
```

Phase 1 is the spine, which declares no domain class. Phase 2 is `ontology/language.ttl`. A negative competency question is an inconsistency probe or an asserted `owl:disjointWith`. When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

Clause numbers are the ids produced by the harness heading extractor. `docs/clause-map.md` lists each id with the printed section title.
