# Tracehelm Coverage — demo: `Acme Token Server`

> **Trace every fix. Prove every release.**

A small, **synthetic** Java/Spring-style token service used to demonstrate the one question Tracehelm
Coverage answers:

> A security fix landed in the latest line. **Which older, still-supported releases are actually fixed —
> and what is the evidence?**

> ⚠️ **Synthetic demo. Do NOT deploy, publish, or reuse this code.** It is fictional — no real product,
> customer, or CVE — and some branches are **deliberately vulnerable** so the demo has something to find.

## The case

- **Case:** `TH-COV-2026-0001` — authentication bypass via missing/incorrect token-audience (`aud`)
  validation. First-party, **no public CVE on purpose** (a scanner-blind, first-party bug).
- **Vulnerable unit:** `com.acme.auth.TokenValidator#validateAudience(...)`
- **Security invariant `INV-AUD-001`:** *a token is rejected when its `aud` claim does not include the
  configured audience.*
- **Canonical fix:** an audience guard plus the regression test
  `AudienceValidationTest#rejectsWrongAudience` (fails before the fix, passes after).

## The six release lines (what a Coverage run should conclude)

Each branch is a real, checkout-able state of the service:

| Branch | Expected status | Why |
|---|---|---|
| `6.x` | **FIXED** | The canonical fix is an ancestor of this branch; the regression test passes. |
| `5.4.x` | **FIXED** | The guard was re-implemented under a different name (`JwtVerifier#checkClaims`) and refactored — **same invariant**. A commit/patch-hash comparison would miss this. |
| `4.9.x` | **AFFECTED** | The vulnerable path is present with no equivalent guard; the invariant test fails. |
| `4.4.x` | **NOT_AFFECTED** | The audience-validated endpoint was introduced *after* this branch point — the vulnerable path does not exist here (positive scope evidence, not just "no match"). |
| `3.x` | **UNSUPPORTED** | Outside the support window. *Not* a statement that it is safe. |
| `5.4-oem` | **INCONCLUSIVE** | An alternative mitigation *might* exclude the exploit path, a symbol is renamed, and a test is missing — conflicting and insufficient evidence, so it fails closed to human review. |

Two of these require a human decision (`4.9.x` artefact mapping, `5.4-oem` mitigation validation).
Abstention (`INCONCLUSIVE`) is a feature, not a bug.

## Inspect it yourself

```bash
git clone https://github.com/Tracehelm/tracehelm-demo-tokenserver.git
cd tracehelm-demo-tokenserver

git checkout 4.9.x      # vulnerable: the audience guard is missing
mvn -o test             #   -> the invariant test FAILS (a wrong-audience token is accepted)

git checkout 5.4.x      # fixed by re-implementation under a different name
mvn -o test             #   -> passes

git log --oneline --all --decorate   # the fix is an ancestor of 6.x only
```

(Building needs JDK 17 + Maven; the first `mvn test` downloads JUnit from Maven Central.)

## What this is — and is not

This repository is the **demonstration substrate**: the realistic, multi-branch problem. Tracehelm
Coverage is the tool that reads a repository like this and produces a **coverage matrix + an evidence
bundle + a human review queue** — locally, with your source code never leaving your environment. The
Coverage engine itself is **not** in this public repo.

Tracehelm produces **technical evidence**; it is not a guarantee of security or compliance, and it makes
no legal determination.

## Security

See [`SECURITY.md`](SECURITY.md). Please do **not** post real, unfixed, or embargoed vulnerabilities, or
any real source or credentials, in public issues — this is a synthetic teaching repository.

<!-- coverage webhook trigger test 2026-07-01T18:09:34Z — safe to remove -->
