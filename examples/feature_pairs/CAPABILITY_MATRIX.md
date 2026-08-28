# Model2Blockly capability matrix

## Scope

This matrix assigns every implemented capability that can be expressed through
both authoring routes to one primary paired example. A paired example always
contains descriptively named `.ecore` and `.m2b` files with the same basename
and semantically equivalent content.

The word *complete* in this document means complete with respect to the
capabilities currently implemented by Model2Blockly. It does not mean complete
coverage of the Blockly API. Differences with existing Blockly editors are
measured separately by the external evaluation corpus.

The symbols used in the summary matrix are:

- **P**: primary demonstration; the example is responsible for explaining and
  verifying the capability;
- **S**: supporting use; the capability is present only because the example
  needs it to demonstrate another feature;
- **--**: the capability is not needed by the example.

## Target example suite

| Example | Role | Source of the implementation |
|---|---|---|
| `01_basic_structure` | Domain structure and inferred Blockly organization | Compact App Maker baseline |
| `02_enhanced_app` | Interactive App Maker actions, model identifiers, recursive containment, and model references | Progressive App Maker extension |
| `03_links_and_flags` | Bidirectional `eOpposite`, multi-valued `unique`, deliberate skip of derived/transient; thin value-input/code boundary | Progressive App Maker extension |
| `04_constraint_subset` | Cross-feature domain constraints from a small OCL-like subset | Progressive App Maker extension based on `01_basic_structure` |

## Summary allocation

| Capability family | 01 | 02 | 03 | 04 |
|---|:---:|:---:|:---:|:---:|
| Domain and class structure | P | S | S | S |
| Inheritance and inferred connections | P | S | S | S |
| Automatic categories | P | -- | -- | -- |
| Explicit categories and class presentation | -- | S | S | -- |
| Field types, defaults, limits, and widgets | P | S | S | S |
| Containment and statement inputs | S | P | S | S |
| Model id and non-containment reference | -- | P | S | -- |
| Bidirectional opposite references | -- | -- | P | -- |
| Multi-valued unique features | -- | -- | P | -- |
| Derived/transient/non-changeable skip | -- | -- | P | -- |
| Value inputs and shadow blocks (boundary) | -- | -- | S | -- |
| Code templates (boundary / OE5) | -- | -- | S | -- |
| Basic constraint subset (OCL-like) | -- | -- | -- | P |

## Detailed shared capability catalogue

Each row below has exactly one primary example. The evidence column states what
must be visible in `EditorSpec`, in a generated artifact, or in the running
editor.

### 01 -- Basic structure

| Capability | Primary evidence |
|---|---|
| Domain identity | `domainName` and normalized namespace identity are preserved in `EditorSpec`. |
| Concrete class | A concrete `BlockTypeSpec` and an instantiable Blockly block are generated. |
| Abstract class | The abstract type remains in the type system but is omitted from instantiable toolbox entries. |
| Single inheritance | `superTypeName` is preserved and compatible typed connections are inferred. |
| Root/container inference | The root container receives connection type `NONE`. |
| Contained-block inference | Containment targets receive statement connections compatible with the declared supertype. |
| Free-block inference | An independent concrete class receives connection type `FREE`. |
| Automatic categories | With no explicit category metadata, the generator builds an inheritance-based toolbox tree. |
| Common field families | Text, enum, boolean, numeric, colour, and angle fields reach the generated blocks. |

### 02 -- Enhanced interactive App Maker

| Capability | Primary evidence |
|---|---|
| Explicit category | A named category and block membership are preserved. |
| Class presentation | Label, colour, message, tooltip, help URL, and inline layout reach the block definition. |
| Statement-input actions | Multi-valued containment of actions produces stackable statement inputs. |
| Model identifier | `idFieldName` is preserved and used for model identity. |
| Recursive containment | A container may again contain instances of the same container type. |
| Non-containment reference | A normal reference produces a dynamic `ReferenceFieldSpec`. |

### 03 -- Links, uniqueness, and ignored EMF flags

| Capability | Primary evidence |
|---|---|
| Opposite references | Non-containment references record `oppositeName`; the generated editor synchronizes both ends. |
| Multi-valued unique attribute | Duplicate values in one multi-valued field produce a `UNIQUE` validation warning. |
| Derived/transient skip | Features marked derived, transient, volatile, or non-changeable are absent from editable block fields. |
| Value input boundary | An annotated containment may become `input_value` with an optional shadow block. |
| Code template boundary | Domain-level code metadata and per-block templates reach the Code tab when configured. |

### 04 -- Constraint subset

| Capability | Primary evidence |
|---|---|
| Required-value validation | A lower bound or explicit `required` declaration produces a required rule. |
| Cardinality validation | Structural bounds produce a cardinality rule and a visual validation expression. |
| Cross-feature constraint subset | Supported OCL-like expressions are translated into executable browser rules. |
| Visual validation editing | Generated validation blocks can be loaded, edited, and synchronized with the runtime rules. |

## Cross-cutting acceptance criteria

These are not assigned to an additional example. Every paired example must pass
them so that the suite verifies the complete generation chain rather than only
adapter data structures.

| Criterion | Required evidence |
|---|---|
| Input validity | Ecore loads as an `EPackage`; `.m2b` parses, links, and validates without errors. |
| Intermediate validity | Both routes produce valid EMF `EditorSpec` instances. |
| Route equivalence | Canonical `EditorSpec` content matches for every capability assigned to the pair. |
| XMI persistence | Both intermediate models serialize and reload successfully. |
| Artifact equivalence | The Ecore and `.m2b` routes generate byte-identical HTML, JavaScript, and JSON artifacts. |
| Standalone loading | The generated standalone editor opens in a browser without JavaScript errors. |
| Sample loading | `Load Sample` creates a non-empty domain model. |
| Reactive validation | The issues view is updated from the current workspace model. |
| JSON representation | The workspace model is serialized to valid JSON. |
| Domain XMI export | The model is exported as parseable EMF-style XMI without leaking runtime block identifiers. |
| Code generation | When templates are configured, the expected textual code is generated. |
| Validation-block synchronization | Visual validation rules synchronize back to the active runtime. |

## Completion rule

The suite is complete only when every shared catalogue row has one passing
primary pair, all cross-cutting criteria pass, persistent generated outputs
exist beside the sources, and one browser screenshot has been captured for
each generated editor that is cited in the thesis.
