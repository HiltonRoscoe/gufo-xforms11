# XForms 1.1 clause map

These rows were fixed before the class axioms in `ontology/language.ttl`.
The spine comment in `ontology/foundational.ttl` records the same decisions.

## Edition

XForms 1.1, W3C Recommendation 20 October 2009.
Pinned file: `references/REC-xforms-20091020.html`.
Canonical URI: <https://www.w3.org/TR/xforms11/>.
Dated URI: <https://www.w3.org/TR/2009/REC-xforms-20091020/Overview.html>.

The errata document of 20 October 2009 (<https://www.w3.org/2009/10/REC-xforms-20091020-errata.html>) has an empty correction list. `xforms:errata` amends the recommendation. That empty list changes no axiom. The errata page is not pinned.

Namespace: `https://hiltonroscoe.com/ns/gufo/xforms#`. Prefix: `xforms`.

The harness heading extractor keys a section by the id on the heading, otherwise the last id before the heading. Two headings share `editButton` (printed sections 3.2 and 9.2.2) and several headings share `prototypes`. One clause number has one coverage entry. `editButton` is encoded by `xforms:Case`. The attribute collections are encoded by their own ids (`3.2.1` through `3.2.5`). `prototypes` is recorded: those headings are mutation illustrations and the recalculation algorithm.

## Reference rows


Reference rows, fixed before any class axiom. Queue edges are not imports.
Definitions below are original wording. xforms:specQuote is unused.

Edition. XForms 1.1, W3C Recommendation 20 October 2009.
Pinned file references/REC-xforms-20091020.html, the single-file Overview.html
at https://www.w3.org/TR/2009/REC-xforms-20091020/Overview.html.
The errata document of 20 October 2009 has an empty correction list.
xforms:errata is a markup:Erratum that amends the recommendation.
That empty list changes no axiom. The errata page is not a second pin.

T5. XPath 1.0. Cited "XML Path Language (XPath) Version 1.0, 16 November 1999"
(https://www.w3.org/TR/1999/REC-xpath-19991116). Modeled
"XPath 1.0, W3C Recommendation 16 November 1999" at
https://hiltonroscoe.com/ns/gufo/xpath10#. Same document and the same date.
No OWL axiom of xpath:Expression, xpath:Node, xpath:NodeSet,
xpath:EvaluationContext, xpath:FunctionLibrary, or xpath:SourceDocument
is false of the XForms construct. This spine imports that ontology only,
not its data-model module and not https://hiltonroscoe.com/ns/gufo/xdm#.
BindingExpression subclasses xpath:Expression.
XFormsEvaluationContext subclasses xpath:EvaluationContext.
XFormsFunctionLibrary subclasses xpath:FunctionLibrary.
InstanceData subclasses xpath:SourceDocument.

T5. XML Base (Second Edition). Cited and modeled
"XML Base (Second Edition), 28 January 2009"
(https://www.w3.org/TR/2009/REC-xmlbase-20090128/).
This spine imports https://hiltonroscoe.com/ns/gufo/xmlbase#base-uri.
It does not import https://hiltonroscoe.com/ns/gufo/uri#.
HostDocument and InstanceData subclass xmlbase:XmlDocument.
No axiom of that Kind is false of either document entity:
it is a functional complex, and it is not an element or an external entity.
An XForms syntax element subclasses xmlbase:XmlElement.
No axiom of that Kind is false of such an element: it is a functional
complex, it is disjoint from the document entity, and XML Base assigns
it a base URI. Bind is a relator. BindElement is the element that states it.
The relator is not a subclass of xmlbase:XmlElement.

T2. XML 1.0. Cited "Extensible Markup Language (XML) 1.0 (Fourth Edition),
16 August 2006". Modeled "XML 1.0 (Fifth Edition, 26 November 2008)" at
https://hiltonroscoe.com/ns/gufo/xml#. Not an import. Not a subclass.
HostDocument and InstanceData align with xml1:Document.
Syntax elements align with xml1:Element.

T2. Namespaces in XML. Cited "Namespaces in XML (Second Edition),
16 August 2006". Modeled "Namespaces in XML 1.0 (Third Edition,
8 December 2009)" at https://hiltonroscoe.com/ns/gufo/xmlns#.
Not an import. Not a subclass. This ontology does not declare an expanded name.
xpath:ExpandedName remains the imported class.

T2. XSLT. Cited "XSL Transformations (XSLT) Version 1.0, 16 November 1999".
Modeled "XSL Transformations (XSLT) Version 3.0, W3C Recommendation 8 June 2017"
at https://hiltonroscoe.com/ns/gufo/xslt30#. Citation only.

T2. XML Schema. Cited "XML Schema Part 1: Structures Second Edition,
28 October 2004" and "XML Schema Part 2: Datatypes Second Edition,
28 October 2004". Modeled XSD 1.1 of 5 April 2012 at
https://hiltonroscoe.com/ns/gufo/xsdstr# and
https://hiltonroscoe.com/ns/gufo/xsddt#. Citation only.
This ontology does not declare schema built-in types.
The XForms datatypes are local classes.

T2. RFC 2396 (August 1998) versus RFC 3986 at
https://hiltonroscoe.com/ns/gufo/uri#. Citation only.
No second URI class. A base URI value stays the XML Base quality.

T2. RFC 3023 versus RFC 7303 at https://hiltonroscoe.com/ns/gufo/xmlmedia#.
Citation only. Submission methods are an XForms enumeration.

T4. Exclusive XML Canonicalization Version 1.0, 18 July 2002, is named as a
submission option. https://hiltonroscoe.com/ns/gufo/c14n# models a different
canonicalization bundle. No import. No canonicalization class.

T4. No same construct, or no ontology on main: SOAP 1.1 (NOTE 8 May 2000),
SOAP 1.2 Part 1 (27 April 2007), HMAC (RFC 2104), MD5 (RFC 1321),
SHA-2 (FIPS 180-2, August 2002), the Luhn check, RFC 2119, RFC 2387,
RFC 2388, RFC 2616, RFC 2822, XML Events (14 October 2003),
XHTML 1.0 (1 August 2002), XForms 1.0 (14 March 2006).
Citation only. XForms 1.0 is not amended by this ontology.
The erratum amends the 2009 recommendation.

Wave-10 siblings are not on main. Citation only. No import.
XHTML Modularization 1.1 (8 October 2008): gufo-xhtml-mod.
Unicode Collation Algorithm: gufo-uax10.
DOM Level 2 Events (13 November 2000) is not the edition under gufo-dom.

Processing order, event sequences, id-reference walks, and the
recalculation algorithm are not classes and not further event types.
Notification names are one disjoint union of event classes.
ActionExecution is one event, disjoint from the action element.
SubmissionRun is one event, disjoint from the submission element.
This ontology does not add an Event-B machine.


## Phases

The spine declares no domain class. Every leaf is phase P2.
Processing order, notification sequences, id-reference walks, and the recalculation algorithm are recorded. They are not event classes. This repository has no Event-B machine.

## Leaves

| Extractor id | Title | Phase | Status | Term |
| --- | --- | --- | --- | --- |
| `xforms-1-1` | XForms 1.1 | P2 | encoded | `xforms:recommendation` |
| `w3c-recommendation-20-october-2009` | W3C Recommendation 20 October 2009 | P2 | encoded | `xforms:recommendation` |
| `abstract` | Abstract | P2 | recorded |  |
| `status-of-this-document` | Status of this Document | P2 | recorded |  |
| `table-of-contents` | Table of Contents | P2 | recorded |  |
| `appendices` | Appendices | P2 | recorded |  |
| `1-about-the-xforms-specification` | 1 About the XForms Specification | P2 | recorded |  |
| `1-1-background` | 1.1 Background | P2 | recorded |  |
| `1-2-reading-the-specification` | 1.2 Reading the Specification | P2 | recorded |  |
| `1-3-how-the-specification-is-organized` | 1.3 How the Specification is Organized | P2 | recorded |  |
| `1-4-documentation-conventions` | 1.4 Documentation Conventions | P2 | recorded |  |
| `sample-implementation-issue` | 1.5 Differences between XForms 1.1 and XForms 1.0 | P2 | recorded |  |
| `1-5-1-model-and-instance` | 1.5.1 Model and Instance | P2 | recorded |  |
| `1-5-2-enhanced-submissions` | 1.5.2 Enhanced Submissions | P2 | recorded |  |
| `1-5-3-datatypes-and-model-item-properties` | 1.5.3 Datatypes and Model Item Properties | P2 | recorded |  |
| `1-5-4-functions-and-xpath-expressions` | 1.5.4 Functions and XPath Expressions | P2 | recorded |  |
| `1-5-5-user-interface` | 1.5.5 User Interface | P2 | recorded |  |
| `1-5-6-actions-and-events` | 1.5.6 Actions and Events | P2 | recorded |  |
| `2-introduction-to-xforms` | 2  Introduction to XForms | P2 | recorded |  |
| `2-1-an-example` | 2.1 An Example | P2 | recorded |  |
| `submit` | 2.2 Providing XML Instance Data | P2 | encoded | `xforms:InstanceData` |
| `2-3-constraining-values` | 2.3 Constraining Values | P2 | encoded | `xforms:ConstraintProperty` |
| `2-4-multiple-forms-per-document` | 2.4 Multiple Forms per Document | P2 | encoded | `xforms:HostDocument` |
| `pollsubmit` | 3 Document Structure | P2 | encoded | `xforms:HostDocument` |
| `3-1-namespace-for-xforms` | 3.1 Namespace for XForms | P2 | encoded | `xforms:XFormsLanguage` |
| `editButton` | 3.2 XForms Core Attribute Collections / 9.2.2 The case Element | P2 | encoded | `xforms:Case` |
| `3-2-1-common-attributes` | 3.2.1 Common Attributes | P2 | encoded | `xforms:CommonAttribute` |
| `3-2-2-linking-attributes` | 3.2.2 Linking Attributes | P2 | encoded | `xforms:LinkingAttribute` |
| `3-2-3-single-node-binding-attributes` | 3.2.3 Single-Node Binding Attributes | P2 | encoded | `xforms:SingleNodeBinding` |
| `model-ref` | 3.2.4 Node-Set Binding Attributes | P2 | encoded | `xforms:NodeSetBinding` |
| `model-nodeset` | 3.2.5 Model Item Property Attributes | P2 | encoded | `xforms:MipAttribute` |
| `3-3-the-xforms-core-module` | 3.3 The XForms Core Module | P2 | encoded | `xforms:XFormsModel` |
| `3-3-1-the-model-element` | 3.3.1 The model Element | P2 | encoded | `xforms:XFormsModel` |
| `m2` | 3.3.2 The instance Element | P2 | encoded | `xforms:InstanceElement` |
| `3-3-3-the-submission-element` | 3.3.3 The submission Element | P2 | encoded | `xforms:Submission` |
| `3-3-4-the-bind-element` | 3.3.4 The bind Element | P2 | encoded | `xforms:BindElement` |
| `3-4-the-xforms-extension-module` | 3.4 The XForms Extension Module | P2 | encoded | `xforms:ExtensionElement` |
| `3-4-1-the-extension-element` | 3.4.1 The extension Element | P2 | encoded | `xforms:ExtensionElement` |
| `email-input` | 3.5 The XForms MustUnderstand Module | P2 | encoded | `xforms:MustUnderstand` |
| `4-processing-model` | 4 Processing Model | P2 | recorded |  |
| `4-1-events-overview` | 4.1 Events Overview | P2 | encoded | `xforms:NotificationEvent` |
| `4-2-initialization-events` | 4.2 Initialization Events | P2 | encoded | `xforms:NotificationEvent` |
| `4-2-1-the-xforms-model-construct-event` | 4.2.1 The xforms-model-construct Event | P2 | encoded | `xforms:ModelConstructEvent` |
| `4-2-2-the-xforms-model-construct-done-event` | 4.2.2 The xforms-model-construct-done Event | P2 | encoded | `xforms:ModelConstructDoneEvent` |
| `4-2-3-the-xforms-ready-event` | 4.2.3 The xforms-ready Event | P2 | encoded | `xforms:ReadyEvent` |
| `4-2-4-the-xforms-model-destruct-event` | 4.2.4 The xforms-model-destruct Event | P2 | encoded | `xforms:ModelDestructEvent` |
| `4-3-interaction-events` | 4.3 Interaction Events | P2 | encoded | `xforms:NotificationEvent` |
| `4-3-1-the-xforms-rebuild-event` | 4.3.1 The xforms-rebuild Event | P2 | encoded | `xforms:RebuildEvent` |
| `4-3-2-the-xforms-recalculate-event` | 4.3.2 The xforms-recalculate Event | P2 | encoded | `xforms:RecalculateEvent` |
| `4-3-3-the-xforms-revalidate-event` | 4.3.3 The xforms-revalidate Event | P2 | encoded | `xforms:RevalidateEvent` |
| `def-validity` | 4.3.4 The xforms-refresh Event | P2 | encoded | `xforms:RefreshEvent` |
| `4-3-5-the-xforms-reset-event` | 4.3.5 The xforms-reset Event | P2 | encoded | `xforms:ResetEvent` |
| `4-3-6-the-xforms-next-and-xforms-previous-events` | 4.3.6 The xforms-next and xforms-previous Events | P2 | encoded | `xforms:NextEvent` |
| `4-3-7-the-xforms-focus-event` | 4.3.7 The xforms-focus Event | P2 | encoded | `xforms:FocusEvent` |
| `4-3-8-the-xforms-help-and-xforms-hint-events` | 4.3.8 The xforms-help and xforms-hint Events | P2 | encoded | `xforms:HelpEvent` |
| `4-3-9-the-xforms-submit-event` | 4.3.9 The xforms-submit Event | P2 | encoded | `xforms:SubmitEvent` |
| `4-3-10-the-xforms-submit-serialize-event` | 4.3.10 The xforms-submit-serialize Event | P2 | encoded | `xforms:SubmitSerializeEvent` |
| `4-4-notification-events` | 4.4 Notification Events | P2 | encoded | `xforms:NotificationEvent` |
| `4-4-1-the-xforms-insert-event` | 4.4.1 The xforms-insert Event | P2 | encoded | `xforms:InsertEvent` |
| `4-4-2-the-xforms-delete-event` | 4.4.2 The xforms-delete Event | P2 | encoded | `xforms:DeleteEvent` |
| `4-4-3-the-xforms-value-changed-event` | 4.4.3 The xforms-value-changed Event | P2 | encoded | `xforms:ValueChangedEvent` |
| `4-4-4-the-xforms-valid-event` | 4.4.4 The xforms-valid Event | P2 | encoded | `xforms:ValidEvent` |
| `4-4-5-the-xforms-invalid-event` | 4.4.5 The xforms-invalid Event | P2 | encoded | `xforms:InvalidEvent` |
| `4-4-6-the-xforms-readonly-event` | 4.4.6 The xforms-readonly Event | P2 | encoded | `xforms:ReadonlyEvent` |
| `4-4-7-the-xforms-readwrite-event` | 4.4.7 The xforms-readwrite Event | P2 | encoded | `xforms:ReadwriteEvent` |
| `4-4-8-the-xforms-required-event` | 4.4.8 The xforms-required Event | P2 | encoded | `xforms:RequiredEvent` |
| `4-4-9-the-xforms-optional-event` | 4.4.9 The xforms-optional Event | P2 | encoded | `xforms:OptionalEvent` |
| `4-4-10-the-xforms-enabled-event` | 4.4.10 The xforms-enabled Event | P2 | encoded | `xforms:EnabledEvent` |
| `4-4-11-the-xforms-disabled-event` | 4.4.11 The xforms-disabled Event | P2 | encoded | `xforms:DisabledEvent` |
| `4-4-12-the-domactivate-event` | 4.4.12 The DOMActivate Event | P2 | encoded | `xforms:DomActivateEvent` |
| `4-4-13-the-domfocusin-event` | 4.4.13 The DOMFocusIn Event | P2 | encoded | `xforms:DomFocusInEvent` |
| `4-4-14-the-domfocusout-event` | 4.4.14 The DOMFocusOut Event | P2 | encoded | `xforms:DomFocusOutEvent` |
| `4-4-15-the-xforms-select-and-xforms-deselect-events` | 4.4.15 The xforms-select and xforms-deselect Events | P2 | encoded | `xforms:SelectEvent` |
| `4-4-16-the-xforms-in-range-event` | 4.4.16 The xforms-in-range Event | P2 | encoded | `xforms:InRangeEvent` |
| `4-4-17-the-xforms-out-of-range-event` | 4.4.17 The xforms-out-of-range Event | P2 | encoded | `xforms:OutOfRangeEvent` |
| `4-4-18-the-xforms-scroll-first-and-xforms-scroll-last-events` | 4.4.18 The xforms-scroll-first and xforms-scroll-last Events | P2 | encoded | `xforms:ScrollFirstEvent` |
| `4-4-19-the-xforms-submit-done-event` | 4.4.19 The xforms-submit-done Event | P2 | encoded | `xforms:SubmitDoneEvent` |
| `4-5-error-indications` | 4.5 Error Indications | P2 | encoded | `xforms:NotificationEvent` |
| `4-5-1-the-xforms-binding-exception-event` | 4.5.1 The xforms-binding-exception Event | P2 | encoded | `xforms:BindingExceptionEvent` |
| `4-5-2-the-xforms-compute-exception-event` | 4.5.2 The xforms-compute-exception Event | P2 | encoded | `xforms:ComputeExceptionEvent` |
| `4-5-3-the-xforms-version-exception-event` | 4.5.3 The xforms-version-exception Event | P2 | encoded | `xforms:VersionExceptionEvent` |
| `4-5-4-the-xforms-link-exception-event` | 4.5.4 The xforms-link-exception Event | P2 | encoded | `xforms:LinkExceptionEvent` |
| `4-5-5-the-xforms-output-error-event` | 4.5.5 The xforms-output-error Event | P2 | encoded | `xforms:OutputErrorEvent` |
| `4-5-6-the-xforms-submit-error-event` | 4.5.6 The xforms-submit-error Event | P2 | encoded | `xforms:SubmitErrorEvent` |
| `4-6-event-sequencing` | 4.6 Event Sequencing | P2 | recorded |  |
| `4-6-1-for-input-secret-textarea-range-or-upload-controls` | 4.6.1 For  input ,  secret ,  textarea ,  range , or  upload  Controls | P2 | recorded |  |
| `4-6-2-for-output-controls` | 4.6.2 For  output  Controls | P2 | recorded |  |
| `4-6-3-for-select-or-select1-controls` | 4.6.3 For  select  or  select1  Controls | P2 | recorded |  |
| `4-6-4-for-trigger-controls` | 4.6.4 For  trigger  Controls | P2 | recorded |  |
| `4-6-5-for-submit-controls` | 4.6.5 For  submit  Controls | P2 | recorded |  |
| `4-6-6-sequence-selection-without-value-change` | 4.6.6 Sequence: Selection Without Value Change | P2 | recorded |  |
| `4-6-7-sequence-value-change` | 4.6.7 Sequence: Value Change | P2 | recorded |  |
| `4-6-8-sequence-activating-a-trigger` | 4.6.8 Sequence: Activating a Trigger | P2 | recorded |  |
| `4-6-9-sequence-submission` | 4.6.9 Sequence: Submission | P2 | recorded |  |
| `4-7-resolving-id-references-in-xforms` | 4.7 Resolving ID References in XForms | P2 | recorded |  |
| `4-7-1-references-to-elements-within-a-repeat-element` | 4.7.1 References to Elements within a repeat Element | P2 | recorded |  |
| `4-7-2-references-to-elements-within-a-bind-element` | 4.7.2 References to Elements within a bind Element | P2 | recorded |  |
| `4-8-dom-interface-for-access-to-instance-data` | 4.8 DOM Interface for Access to Instance Data | P2 | recorded |  |
| `4-8-1-the-getinstancedocument-method` | 4.8.1 The getInstanceDocument() Method | P2 | recorded |  |
| `4-8-2-the-rebuild-method` | 4.8.2 The rebuild() Method | P2 | recorded |  |
| `4-8-3-the-recalculate-method` | 4.8.3 The recalculate() Method | P2 | recorded |  |
| `4-8-4-the-revalidate-method` | 4.8.4 The revalidate() Method | P2 | recorded |  |
| `4-8-5-the-refresh-method` | 4.8.5 The refresh() Method | P2 | recorded |  |
| `4-9-feature-string-for-the-hasfeature-method-call` | 4.9 Feature string for the hasFeature method call | P2 | recorded |  |
| `5-datatypes` | 5 Datatypes | P2 | encoded | `xforms:XFormsDatatype` |
| `5-1-xml-schema-built-in-datatypes` | 5.1 XML Schema Built-in Datatypes | P2 | recorded |  |
| `5-2-xforms-datatypes` | 5.2 XForms Datatypes | P2 | encoded | `xforms:XFormsDatatype` |
| `5-2-1-additional-xforms-datatypes-to-allow-empty-content` | 5.2.1 Additional XForms Datatypes to Allow Empty Content | P2 | encoded | `xforms:EmptyContentValue` |
| `5-2-2-xforms-listitem` | 5.2.2 xforms:listItem | P2 | encoded | `xforms:ListItemValue` |
| `5-2-3-xforms-listitems` | 5.2.3 xforms:listItems | P2 | encoded | `xforms:ListItemsValue` |
| `5-2-4-xforms-daytimeduration` | 5.2.4 xforms:dayTimeDuration | P2 | encoded | `xforms:DayTimeDurationValue` |
| `5-2-5-xforms-yearmonthduration` | 5.2.5 xforms:yearMonthDuration | P2 | encoded | `xforms:YearMonthDurationValue` |
| `5-2-6-xforms-email` | 5.2.6 xforms:email | P2 | encoded | `xforms:EmailValue` |
| `5-2-7-xforms-card-number` | 5.2.7 xforms:card-number | P2 | encoded | `xforms:CardNumberValue` |
| `6-model-item-properties` | 6 Model Item Properties | P2 | encoded | `xforms:ModelItemProperty` |
| `6-1-model-item-property-definitions` | 6.1 Model Item Property Definitions | P2 | encoded | `xforms:ModelItemProperty` |
| `6-1-1-the-type-property` | 6.1.1 The type Property | P2 | encoded | `xforms:TypeProperty` |
| `6-1-2-the-readonly-property` | 6.1.2 The readonly Property | P2 | encoded | `xforms:ReadonlyProperty` |
| `6-1-3-the-required-property` | 6.1.3 The required Property | P2 | encoded | `xforms:RequiredProperty` |
| `6-1-4-the-relevant-property` | 6.1.4 The relevant Property | P2 | encoded | `xforms:RelevantProperty` |
| `6-1-5-the-calculate-property` | 6.1.5 The calculate Property | P2 | encoded | `xforms:CalculateProperty` |
| `6-1-6-the-constraint-property` | 6.1.6 The constraint Property | P2 | encoded | `xforms:ConstraintProperty` |
| `6-1-7-the-p3ptype-property` | 6.1.7 The p3ptype Property | P2 | encoded | `xforms:P3PProperty` |
| `6-2-schema-constraints` | 6.2 Schema Constraints | P2 | recorded |  |
| `6-2-1-atomic-datatype` | 6.2.1 Atomic Datatype | P2 | encoded | `xforms:XFormsAtomicValue` |
| `7-xpath-expressions-in-xforms` | 7 XPath Expressions in XForms | P2 | encoded | `xforms:XFormsEvaluationContext` |
| `7-1-xpath-datatypes` | 7.1 XPath Datatypes | P2 | recorded |  |
| `7-2-evaluation-context` | 7.2 Evaluation Context | P2 | encoded | `xforms:XFormsEvaluationContext` |
| `7-3-references-dependencies-and-dynamic-dependencies` | 7.3 References, Dependencies, and Dynamic Dependencies | P2 | recorded |  |
| `defn-dynamic-dependency` | 7.4 Expression Categories | P2 | encoded | `xforms:BindingExpression` |
| `7-4-1-model-binding-expressions-and-computed-expressions` | 7.4.1 Model Binding Expressions and Computed Expressions | P2 | encoded | `xforms:BindingExpression` |
| `7-4-2-expressions-in-actions-and-submissions` | 7.4.2 Expressions in Actions and Submissions | P2 | encoded | `xforms:BindingExpression` |
| `7-4-3-ui-expressions` | 7.4.3 UI Expressions | P2 | encoded | `xforms:BindingExpression` |
| `def-ui-expression` | 7.4.4 UI Binding in other XML vocabularies | P2 | recorded |  |
| `7-4-5-binding-examples` | 7.4.5 Binding Examples | P2 | recorded |  |
| `fn` | 7.5 The XForms Function Library | P2 | encoded | `xforms:XFormsFunctionLibrary` |
| `7-6-boolean-functions` | 7.6 Boolean Functions | P2 | encoded | `xforms:XFormsFunctionLibrary` |
| `7-6-1-the-boolean-from-string-function` | 7.6.1 The boolean-from-string() Function | P2 | encoded | `xforms:fnBooleanFromString` |
| `7-6-2-the-is-card-number-function` | 7.6.2 The is-card-number() Function | P2 | encoded | `xforms:fnIsCardNumber` |
| `7-7-number-functions` | 7.7 Number Functions | P2 | encoded | `xforms:XFormsFunctionLibrary` |
| `7-7-1-the-avg-function` | 7.7.1 The avg() Function | P2 | encoded | `xforms:fnAvg` |
| `7-7-2-the-min-function` | 7.7.2 The min() Function | P2 | encoded | `xforms:fnMin` |
| `7-7-3-the-max-function` | 7.7.3 The max() Function | P2 | encoded | `xforms:fnMax` |
| `7-7-4-the-count-non-empty-function` | 7.7.4 The count-non-empty() Function | P2 | encoded | `xforms:fnCountNonEmpty` |
| `7-7-5-the-index-function` | 7.7.5 The index() Function | P2 | encoded | `xforms:fnIndex` |
| `7-7-6-the-power-function` | 7.7.6 The power() Function | P2 | encoded | `xforms:fnPower` |
| `7-7-7-the-random-function` | 7.7.7 The random() Function | P2 | encoded | `xforms:fnRandom` |
| `7-7-8-the-compare-function` | 7.7.8 The compare() Function | P2 | encoded | `xforms:fnCompare` |
| `7-8-string-functions` | 7.8 String Functions | P2 | encoded | `xforms:XFormsFunctionLibrary` |
| `7-8-1-the-if-function` | 7.8.1 The if() Function | P2 | encoded | `xforms:fnIf` |
| `7-8-2-the-property-function` | 7.8.2 The property() Function | P2 | encoded | `xforms:fnProperty` |
| `7-8-3-the-digest-function` | 7.8.3 The digest() Function | P2 | encoded | `xforms:fnDigest` |
| `7-8-4-the-hmac-function` | 7.8.4 The hmac() Function | P2 | encoded | `xforms:fnHmac` |
| `7-9-date-and-time-functions` | 7.9 Date and Time Functions | P2 | encoded | `xforms:XFormsFunctionLibrary` |
| `7-9-1-the-local-date-function` | 7.9.1 The local-date() Function | P2 | encoded | `xforms:fnLocalDate` |
| `7-9-2-the-local-datetime-function` | 7.9.2 The local-dateTime() Function | P2 | encoded | `xforms:fnLocalDateTime` |
| `7-9-3-the-now-function` | 7.9.3 The now() Function | P2 | encoded | `xforms:fnNow` |
| `7-9-4-the-days-from-date-function` | 7.9.4 The days-from-date() Function | P2 | encoded | `xforms:fnDaysFromDate` |
| `7-9-5-the-days-to-date-function` | 7.9.5 The days-to-date() Function | P2 | encoded | `xforms:fnDaysToDate` |
| `7-9-6-the-seconds-from-datetime-function` | 7.9.6 The seconds-from-dateTime() Function | P2 | encoded | `xforms:fnSecondsFromDateTime` |
| `7-9-7-the-seconds-to-datetime-function` | 7.9.7 The seconds-to-dateTime() Function | P2 | encoded | `xforms:fnSecondsToDateTime` |
| `7-9-8-the-adjust-datetime-to-timezone-function` | 7.9.8 The adjust-dateTime-to-timezone() Function | P2 | encoded | `xforms:fnAdjustDateTimeToTimezone` |
| `7-9-9-the-seconds-function` | 7.9.9 The seconds() Function | P2 | encoded | `xforms:fnSeconds` |
| `7-9-10-the-months-function` | 7.9.10 The months() Function | P2 | encoded | `xforms:fnMonths` |
| `7-10-node-set-functions` | 7.10 Node-set Functions | P2 | encoded | `xforms:XFormsFunctionLibrary` |
| `7-10-1-the-instance-function` | 7.10.1 The instance() Function | P2 | encoded | `xforms:fnInstance` |
| `orderform` | 7.10.2 The current() Function | P2 | encoded | `xforms:fnCurrent` |
| `i2` | 7.10.3 The id() Function | P2 | encoded | `xforms:fnId` |
| `7-10-4-the-context-function` | 7.10.4 The context() Function | P2 | encoded | `xforms:fnContext` |
| `7-11-object-functions` | 7.11 Object Functions | P2 | encoded | `xforms:XFormsFunctionLibrary` |
| `7-11-1-the-choose-function` | 7.11.1 The choose() Function | P2 | encoded | `xforms:fnChoose` |
| `7-11-2-the-event-function` | 7.11.2 The event() Function | P2 | encoded | `xforms:fnEvent` |
| `7-12-extension-functions` | 7.12 Extension Functions | P2 | encoded | `xforms:XFormsFunction` |
| `8-core-form-controls` | 8 Core Form Controls | P2 | encoded | `xforms:FormControl` |
| `8-1-the-xforms-core-form-controls-module` | 8.1 The XForms Core Form Controls Module | P2 | encoded | `xforms:FormControl` |
| `elems-inline` | 8.1.1 Implementation Requirements Common to All Form Controls | P2 | encoded | `xforms:FormControl` |
| `def-non-relevant-form-control-conditions` | 8.1.2 The input Element | P2 | encoded | `xforms:Input` |
| `8-1-3-the-secret-element` | 8.1.3 The secret Element | P2 | encoded | `xforms:Secret` |
| `8-1-4-the-textarea-element` | 8.1.4 The textarea Element | P2 | encoded | `xforms:Textarea` |
| `8-1-5-the-output-element` | 8.1.5 The output Element | P2 | encoded | `xforms:Output` |
| `ui-output-mediatype-attr` | 8.1.5.1 The mediatype Element (for output) | P2 | encoded | `xforms:OutputMediatype` |
| `8-1-6-the-upload-element` | 8.1.6 The upload Element | P2 | encoded | `xforms:Upload` |
| `8-1-6-1-the-filename-element` | 8.1.6.1 The filename Element | P2 | encoded | `xforms:FilenameElement` |
| `8-1-6-2-the-mediatype-element-for-upload` | 8.1.6.2 The mediatype Element (for upload) | P2 | encoded | `xforms:UploadMediatype` |
| `8-1-7-the-range-element` | 8.1.7 The range Element | P2 | encoded | `xforms:Range` |
| `8-1-8-the-trigger-element` | 8.1.8 The trigger Element | P2 | encoded | `xforms:Trigger` |
| `8-1-9-the-submit-element` | 8.1.9 The submit Element | P2 | encoded | `xforms:SubmitControl` |
| `8-1-10-the-select-element` | 8.1.10 The select Element | P2 | encoded | `xforms:SelectControl` |
| `8-1-11-the-select1-element` | 8.1.11 The select1 Element | P2 | encoded | `xforms:Select1` |
| `8-2-common-support-elements` | 8.2 Common Support Elements | P2 | encoded | `xforms:UiSupport` |
| `8-2-1-the-label-element` | 8.2.1 The label Element | P2 | encoded | `xforms:Label` |
| `8-2-2-the-help-element` | 8.2.2 The help Element | P2 | encoded | `xforms:Help` |
| `8-2-3-the-hint-element` | 8.2.3 The hint Element | P2 | encoded | `xforms:Hint` |
| `8-2-4-the-alert-element` | 8.2.4 The alert Element | P2 | encoded | `xforms:Alert` |
| `8-3-common-markup-for-selection-controls` | 8.3 Common Markup for Selection Controls | P2 | encoded | `xforms:SelectionMarkup` |
| `8-3-1-the-choices-element` | 8.3.1 The choices Element | P2 | encoded | `xforms:Choices` |
| `8-3-2-the-item-element` | 8.3.2 The item Element | P2 | encoded | `xforms:Item` |
| `8-3-3-the-value-element` | 8.3.3 The value Element | P2 | encoded | `xforms:SelectionValue` |
| `9-container-form-controls` | 9 Container Form Controls | P2 | encoded | `xforms:ContainerFormControl` |
| `def-container-form-control` | 9.1 The XForms Group Module | P2 | encoded | `xforms:Group` |
| `9-1-1-the-group-element` | 9.1.1 The group Element | P2 | encoded | `xforms:Group` |
| `9-2-the-xforms-switch-module` | 9.2 The XForms Switch Module | P2 | encoded | `xforms:Switch` |
| `9-2-1-the-switch-element` | 9.2.1 The switch Element | P2 | encoded | `xforms:Switch` |
| `9-3-the-xforms-repeat-module` | 9.3 The XForms Repeat Module | P2 | encoded | `xforms:Repeat` |
| `9-3-1-the-repeat-element` | 9.3.1 The repeat Element | P2 | encoded | `xforms:Repeat` |
| `lineset` | 9.3.2 Nested Repeats | P2 | recorded |  |
| `9-3-3-repeat-processing` | 9.3.3 Repeat Processing | P2 | recorded |  |
| `X` | 9.3.4 User Interface Interaction | P2 | recorded |  |
| `9-3-5-creating-repeating-structures-via-attributes` | 9.3.5 Creating Repeating Structures Via Attributes | P2 | recorded |  |
| `9-3-6-the-itemset-element` | 9.3.6 The itemset Element | P2 | encoded | `xforms:Itemset` |
| `flavors` | 9.3.7 The copy Element | P2 | encoded | `xforms:Copy` |
| `10-xforms-actions` | 10 XForms Actions | P2 | encoded | `xforms:XFormsAction` |
| `action-deferred-update-behavior` | 10.1 The action Element | P2 | encoded | `xforms:GroupingAction` |
| `10-2-the-setvalue-element` | 10.2 The setvalue Element | P2 | encoded | `xforms:SetvalueAction` |
| `put-here` | 10.3 The  insert  Element | P2 | encoded | `xforms:InsertAction` |
| `I2` | 10.4 The  delete  Element | P2 | encoded | `xforms:DeleteAction` |
| `D3` | 10.5 The setindex Element | P2 | encoded | `xforms:SetindexAction` |
| `10-6-the-toggle-element` | 10.6 The toggle Element | P2 | encoded | `xforms:ToggleAction` |
| `10-6-1-the-case-element-child-of-the-toggle-element` | 10.6.1 The case Element Child of the toggle Element | P2 | encoded | `xforms:ToggleCase` |
| `10-7-the-setfocus-element` | 10.7 The setfocus Element | P2 | encoded | `xforms:SetfocusAction` |
| `10-7-1-the-control-element-child-of-the-setfocus-element` | 10.7.1 The control Element Child of the setfocus Element | P2 | encoded | `xforms:SetfocusControl` |
| `10-8-the-dispatch-element` | 10.8 The dispatch Element | P2 | encoded | `xforms:DispatchAction` |
| `10-8-1-the-name-child-element` | 10.8.1 The name Child Element | P2 | encoded | `xforms:DispatchName` |
| `10-8-2-the-targetid-child-element` | 10.8.2 The targetid Child Element | P2 | encoded | `xforms:DispatchTarget` |
| `10-8-3-the-delay-child-element` | 10.8.3 The delay Child Element | P2 | encoded | `xforms:DispatchDelay` |
| `10-9-the-rebuild-element` | 10.9 The rebuild Element | P2 | encoded | `xforms:RebuildAction` |
| `10-10-the-recalculate-element` | 10.10 The recalculate Element | P2 | encoded | `xforms:RecalculateAction` |
| `10-11-the-revalidate-element` | 10.11 The revalidate Element | P2 | encoded | `xforms:RevalidateAction` |
| `10-12-the-refresh-element` | 10.12 The refresh Element | P2 | encoded | `xforms:RefreshAction` |
| `10-13-the-reset-element` | 10.13 The reset Element | P2 | encoded | `xforms:ResetAction` |
| `10-14-the-load-element` | 10.14 The load Element | P2 | encoded | `xforms:LoadAction` |
| `10-14-1-the-resource-element-child-of-load` | 10.14.1 The resource Element child of load | P2 | encoded | `xforms:LoadResource` |
| `10-15-the-send-element` | 10.15 The send Element | P2 | encoded | `xforms:SendAction` |
| `10-16-the-message-element` | 10.16 The message Element | P2 | encoded | `xforms:MessageAction` |
| `10-17-conditional-execution-of-xforms-actions` | 10.17 Conditional Execution of XForms Actions | P2 | encoded | `xforms:ConditionalAction` |
| `PurchaseOrderRepeat` | 10.18 Iteration of XForms Actions | P2 | encoded | `xforms:IteratedAction` |
| `10-19-actions-from-other-modules` | 10.19 Actions from Other Modules | P2 | encoded | `xforms:ExtensionAction` |
| `11-the-xforms-submission-module` | 11 The XForms Submission Module | P2 | encoded | `xforms:Submission` |
| `11-1-the-submission-element` | 11.1 The submission Element | P2 | encoded | `xforms:Submission` |
| `11-2-the-xforms-submit-event` | 11.2 The xforms-submit Event | P2 | encoded | `xforms:SubmitEvent` |
| `11-3-the-xforms-submit-serialize-event` | 11.3 The xforms-submit-serialize Event | P2 | encoded | `xforms:SubmitSerializeEvent` |
| `11-4-the-xforms-submit-done-event` | 11.4 The xforms-submit-done Event | P2 | encoded | `xforms:SubmitDoneEvent` |
| `chargeForRecord` | 11.5 The xforms-submit-error Event | P2 | encoded | `xforms:SubmitErrorEvent` |
| `11-6-the-submission-resource` | 11.6 The Submission Resource | P2 | encoded | `xforms:SubmissionResource` |
| `11-6-1-the-resource-element` | 11.6.1 The resource Element | P2 | encoded | `xforms:SubmissionResource` |
| `11-7-the-submission-method` | 11.7 The Submission Method | P2 | encoded | `xforms:SubmissionMethod` |
| `11-7-1-the-method-element` | 11.7.1 The method Element | P2 | encoded | `xforms:MethodElement` |
| `11-8-the-header-element` | 11.8 The header Element | P2 | encoded | `xforms:Header` |
| `loadConcepts` | 11.8.1 The name Element | P2 | encoded | `xforms:HeaderName` |
| `11-8-2-the-value-element` | 11.8.2 The value Element | P2 | encoded | `xforms:HeaderValue` |
| `11-9-submission-options` | 11.9 Submission Options | P2 | encoded | `xforms:Submission` |
| `11-9-1-the-get-submission-method` | 11.9.1 The get Submission Method | P2 | encoded | `xforms:GetSubmission` |
| `11-9-2-the-post-multipart-post-form-data-post-and-urlencoded-post-submission-methods` | 11.9.2 The post, multipart-post, form-data-post, and urlencoded-post Submission Methods | P2 | encoded | `xforms:PostSubmission` |
| `11-9-3-the-put-submission-method` | 11.9.3 The put Submission Method | P2 | encoded | `xforms:PutSubmission` |
| `11-9-4-the-delete-submission-method` | 11.9.4 The delete Submission Method | P2 | encoded | `xforms:DeleteSubmission` |
| `11-9-5-serialization-as-application-xml` | 11.9.5 Serialization as application/xml | P2 | recorded |  |
| `11-9-6-serialization-as-multipart-related` | 11.9.6 Serialization as multipart/related | P2 | recorded |  |
| `11-9-7-serialization-as-multipart-form-data` | 11.9.7 Serialization as multipart/form-data | P2 | recorded |  |
| `11-9-8-serialization-as-application-x-www-form-urlencoded` | 11.9.8 Serialization as application/x-www-form-urlencoded | P2 | recorded |  |
| `11-10-replacing-data-with-the-submission-response` | 11.10 Replacing Data with the Submission Response | P2 | recorded |  |
| `S4` | 11.11 Integration with SOAP | P2 | recorded |  |
| `11-11-1-representation-of-soap-envelope` | 11.11.1 Representation of SOAP Envelope | P2 | recorded |  |
| `11-11-2-indicating-a-soap-submission` | 11.11.2 Indicating a SOAP submission | P2 | recorded |  |
| `11-11-3-soap-http-binding` | 11.11.3 SOAP HTTP Binding | P2 | recorded |  |
| `GetWeather` | 11.11.4 Handling the SOAP Response | P2 | recorded |  |
| `12-conformance` | 12 Conformance | P2 | encoded | `xforms:XFormsProcessor` |
| `12-1-conforming-xforms-documents` | 12.1 Conforming XForms Documents | P2 | encoded | `xforms:HostDocument` |
| `12-2-conforming-xforms-generators` | 12.2 Conforming XForms Generators | P2 | encoded | `xforms:XFormsGenerator` |
| `12-3-base-technologies-for-xforms-processors` | 12.3 Base Technologies for XForms Processors | P2 | encoded | `xforms:XFormsProcessor` |
| `12-4-conformance-levels` | 12.4 Conformance Levels | P2 | encoded | `xforms:ConformanceLevel` |
| `12-4-1-xforms-model` | 12.4.1 XForms Model | P2 | encoded | `xforms:ModelConformance` |
| `conform-model-processor` | 12.4.2 XForms Full | P2 | encoded | `xforms:FullConformance` |
| `13-glossary-of-terms` | 13 Glossary Of Terms | P2 | recorded |  |
| `def-XForms-Processor` | A References | P2 | recorded |  |
| `a-1-normative-references` | A.1 Normative References | P2 | recorded |  |
| `ref-xslt` | A.2 Informative References | P2 | recorded |  |
| `ref-xschema-0` | B Patterns for Data Mutations | P2 | recorded |  |
| `b-1-prepend-element-copy` | B.1 Prepend Element Copy | P2 | recorded |  |
| `prototypes` | B.2 Append Element Copy / B.3 Duplicate Element / B.9 Copy Attribute List / B.11 Replace Attribute / B.13 Move Element / C Recalculation Sequence Algorithm | P2 | recorded |  |
| `b-4-set-attribute` | B.4 Set Attribute | P2 | recorded |  |
| `b-5-remove-element` | B.5 Remove Element | P2 | recorded |  |
| `b-6-remove-attribute` | B.6 Remove Attribute | P2 | recorded |  |
| `b-7-remove-nodeset` | B.7 Remove Nodeset | P2 | recorded |  |
| `629` | B.8 Copy Nodeset | P2 | recorded |  |
| `b-10-replace-element` | B.10 Replace Element | P2 | recorded |  |
| `b-12-replace-instance-with-insert` | B.12 Replace Instance with Insert | P2 | recorded |  |
| `461` | B.14 Move Attribute | P2 | recorded |  |
| `b-15-insert-element-into-non-contiguous-heterogeneous-nodeset` | B.15 Insert Element into Non-Contiguous, Heterogeneous Nodeset | P2 | recorded |  |
| `c-1-details-on-creating-the-master-dependency-directed-graph` | C.1 Details on Creating the Master Dependency Directed Graph | P2 | recorded |  |
| `c-2-details-on-creating-the-pertinent-dependency-subgraph` | C.2 Details on Creating the Pertinent Dependency Subgraph | P2 | recorded |  |
| `c-3-details-on-computing-individual-vertices` | C.3 Details on Computing Individual Vertices | P2 | recorded |  |
| `c-4-example-of-calculation-processing` | C.4 Example of Calculation Processing | P2 | recorded |  |
| `d-privacy-considerations` | D Privacy Considerations | P2 | encoded | `xforms:P3PProperty` |
| `d-1-using-p3p-with-xforms` | D.1 Using P3P with XForms | P2 | encoded | `xforms:P3PProperty` |
| `e-input-modes-non-normative` | E Input Modes (Non-Normative) | P2 | recorded |  |
| `e-1-inputmode-attribute-value-syntax` | E.1  inputmode  Attribute Value Syntax | P2 | recorded |  |
| `e-2-user-agent-behavior` | E.2 User Agent Behavior | P2 | recorded |  |
| `e-3-list-of-tokens` | E.3 List of Tokens | P2 | recorded |  |
| `e-3-1-script-tokens` | E.3.1 Script Tokens | P2 | recorded |  |
| `e-3-2-modifier-tokens` | E.3.2 Modifier Tokens | P2 | recorded |  |
| `e-4-relationship-to-xml-schema-pattern-facets` | E.4 Relationship to XML Schema pattern facets | P2 | recorded |  |
| `e-5-examples` | E.5 Examples | P2 | recorded |  |
| `f-schema-for-xforms-non-normative` | F Schema for XForms (Non-Normative) | P2 | recorded |  |
| `f-1-schema-for-xml-events` | F.1 Schema for XML Events | P2 | recorded |  |
| `g-xforms-and-styling-non-normative` | G XForms and Styling (Non-Normative) | P2 | recorded |  |
| `g-1-pseudo-classes` | G.1 Pseudo-classes | P2 | recorded |  |
| `g-2-pseudo-elements` | G.2 Pseudo-elements | P2 | recorded |  |
| `g-3-examples` | G.3 Examples | P2 | recorded |  |
| `h-complete-xforms-examples-non-normative` | H Complete XForms Examples (Non-Normative) | P2 | recorded |  |
| `h-1-xforms-in-xhtml` | H.1 XForms in XHTML | P2 | recorded |  |
| `h-2-editing-hierarchical-bookmarks-using-xforms` | H.2 Editing Hierarchical Bookmarks Using XForms | P2 | recorded |  |
| `h-3-survey-using-xforms-and-svg` | H.3 Survey Using XForms and SVG | P2 | recorded |  |
| `i-acknowledgements-non-normative` | I Acknowledgements (Non-Normative) | P2 | recorded |  |
| `j-production-notes-non-normative` | J Production Notes (Non-Normative) | P2 | recorded |  |
