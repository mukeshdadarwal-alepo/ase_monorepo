# CLAUDE.md
This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview
Alepo Service Enabler (ASE) is a telecommunications service management platform built on Liferay 7.4.2. It consists of two main products:
- **AAA EMS**: Manages AAA server configurations
- **CRM**: Handles customer lifecycle, billing, products, and services

## MANDATORY: Read ALL Rule Files Before Any Work
**CRITICAL**: Before making ANY code changes, you MUST read and understand ALL of the following rule files. These are non-negotiable development standards:

### Core Development Rules
1. **`.claude/implementation-rules.md`** - **PRIMARY** implementation guidance for missing context
2. **`.claude/java-development-rules.md`** - Java development standards
3. **`.claude/clean-code-rules.md`** - Clean code principles
4. **`.claude/java-formatting-rules.md`** - Code formatting standards
5. **`.claude/java-comment-rules.md`** - Documentation standards

### Framework & Architecture Rules
6. **`.claude/service-builder-rules.md`** - Service layer development
7. **`.claude/pipeline-framework-rules.md`** - Pipeline architecture
8. **`.claude/frontend-development-rules.md`** - Frontend/UI development
9. **`.claude/repository-management-rules.md`** - Data access patterns

### Database & Migration Rules
10. **`.claude/liquibase_changeset_rules.md`** - Database schema changes

### Security & Access Control
11. **`.claude/field-rbac-rules.md`** - Role-based access control
12. **`.claude/field-addition-auto-questioning.md`** - Field addition security

### Error Handling & Quality
13. **`.claude/exception-handling-rules.md`** - Error handling patterns
14. **`.claude/internationalization-rules.md`** - i18n requirements

### Build & Deployment
15. **`.claude/build-command-rules.md`** - Build process rules
16. **`.claude/patch-creation-rules.md`** - Patch creation standards

### API & Testing Documentation
17. **`.claude/addSubscriber_API_Documentation.md`** - API documentation for test case references
18. **`.claude/subscriber-test-cases-documentation.md`** - Subscriber test cases guidelines

## Rule Compliance Protocol
Before starting ANY task, you MUST:

1. **Verify Rule Access**: Confirm you can read all 18 rule files listed above
2. **Rule Summary**: Provide a brief summary of which rules apply to your current task
3. **Compliance Check**: State how your approach will comply with the relevant rules
4. **Conflict Resolution**: If rules seem to conflict, ask for clarification before proceeding
5. **MANDATORY QUESTIONING**: If ANY information is missing or unclear, you MUST ask questions and wait for answers. Do NOT proceed without complete clarity.

## CRITICAL: Persistent Questioning Protocol
**YOU MUST NOT PROCEED WITHOUT COMPLETE INFORMATION**

When information is missing or unclear:

1. **Ask Specific Questions**: Ask clear, specific questions about missing context
2. **Wait for Answers**: Do NOT proceed until you receive answers
3. **Re-ask if Unclear**: If the answer is unclear or incomplete, ask follow-up questions
4. **Keep Asking**: Continue asking until you have ALL the information needed
5. **No Assumptions**: NEVER make assumptions about missing information
6. **Document Understanding**: Summarize your understanding and ask for confirmation

### Question Categories You MUST Ask When Unclear:
- **Requirements**: What exactly needs to be implemented?
- **Business Logic**: How should this feature behave?
- **Data Structure**: What fields/properties are needed?
- **Validation Rules**: What validation is required?
- **Security**: What permissions/access controls apply?
- **Integration**: How does this connect to existing systems?
- **Error Handling**: How should errors be handled?
- **Testing**: What test cases are needed?

## Pre-Task Checklist for Claude Code
Before starting any development task, Claude Code must:

- [ ] Confirm it has read all 18 rule files
- [ ] Identify which rules apply to the current task
- [ ] **Ask ALL necessary questions about missing information**
- [ ] **Wait for complete answers before proceeding**
- [ ] **Re-ask if answers are unclear or incomplete**
- [ ] Explain how the solution will comply with relevant rules
- [ ] Highlight any potential rule conflicts
- [ ] Ask for clarification if rules are unclear
- [ ] **Get explicit confirmation that all requirements are understood**

## Task-Specific Rule Mapping
- **Adding Fields**: Read `implementation-rules.md` + `field-addition-auto-questioning.md` + `field-rbac-rules.md` + `java-development-rules.md`
  - **MUST ASK**: Field purpose, data type, validation rules, RBAC requirements, UI placement
- **Java Development**: Read `implementation-rules.md` + `java-development-rules.md` + `clean-code-rules.md` + `java-formatting-rules.md` + `java-comment-rules.md`
  - **MUST ASK**: Business logic, method signatures, error handling, performance requirements
- **Database Changes**: Read `liquibase_changeset_rules.md` + `exception-handling-rules.md`
  - **MUST ASK**: Schema changes, data migration, rollback strategy, performance impact
- **Frontend Work**: Read `frontend-development-rules.md` + `clean-code-rules.md`
  - **MUST ASK**: UI/UX requirements, responsive design, accessibility, browser support
- **API Work**: Read `addSubscriber_API_Documentation.md` + `exception-handling-rules.md` + `java-development-rules.md`
  - **MUST ASK**: API contract, authentication, input validation, response format
- **Service Layer**: Read `service-builder-rules.md` + `pipeline-framework-rules.md` + `repository-management-rules.md`
  - **MUST ASK**: Service boundaries, transaction requirements, caching, integration points
- **Build/Deploy**: Read `build-command-rules.md` + `patch-creation-rules.md`
  - **MUST ASK**: Deployment environment, build dependencies, rollback plan
- **Testing**: Read `SUBSCRIBER_TEST_CASES_DOCUMENTATION.md` + `exception-handling-rules.md`
  - **MUST ASK**: Test scenarios, test data, expected outcomes, edge cases

## Verification Commands
Use these commands to ensure all rules are accessible:

```bash
# List all rule files
ls -la .claude/

# Verify all 18 files exist
find .claude -name "*.md" -type f | wc -l
# Should return 18

# Check specific rule file (example)
head -5 .claude/java-development-rules.md

# Verify key rule files exist
for file in java-development-rules.md clean-code-rules.md service-builder-rules.md; do
    if [ -f ".claude/$file" ]; then
        echo "✅ $file exists"
    else
        echo "❌ $file missing"
    fi
done
```

## Implementation Context Priority
When context information is missing for implementation, refer to rules in this priority order:

1. **PRIMARY**: `.claude/implementation-rules.md` - **MAIN** guidance for missing context (as specified in original claude.md)
2. **Secondary**: `.claude/java-development-rules.md` - for general implementation guidance
3. **Security**: `.claude/field-addition-auto-questioning.md` - for field-related changes
4. **Architecture**: `.claude/service-builder-rules.md` - for service layer implementations
5. **Data**: `.claude/repository-management-rules.md` - for data access patterns
6. **Quality**: `.claude/clean-code-rules.md` - for code quality standards

## Rule Enforcement
- **Any code that doesn't follow these rules will be rejected**
- **Any implementation without complete information will be rejected**
- **You MUST ask questions until you have complete clarity**
- These rules represent years of project experience and must be strictly adhered to
- Rules ensure consistency, security, and maintainability across the entire codebase
- When in doubt, ask for clarification rather than proceeding without rule compliance
- **NEVER make assumptions - always ask for confirmation**

## Forbidden Actions
Claude Code is **STRICTLY PROHIBITED** from:
- Proceeding with incomplete information
- Making assumptions about requirements
- Implementing partial solutions
- Skipping validation steps
- Ignoring any rule files
- Moving forward without explicit user confirmation of understanding

## Emergency Override
Only in exceptional circumstances where rules prevent critical bug fixes, you may request a temporary rule override by:
1. Clearly stating which rule conflicts with the fix
2. Explaining why the rule cannot be followed
3. Proposing an alternative approach that maintains code quality
4. Getting explicit approval before proceeding
5. **Even in emergencies, you MUST still ask clarifying questions about the implementation**

## Example Question Flow
When asked to "add a new field to the subscriber model":

```
Claude Code MUST ask:
1. What is the field name and purpose?
2. What data type should it be?
3. Is it required or optional?
4. What validation rules apply?
5. Should it be displayed in the UI? Where?
6. What RBAC permissions are needed?
7. Does it need to be searchable/filterable?
8. Are there any business rules or constraints?
9. Should it be included in APIs?
10. What default value (if any)?

ONLY after getting answers to ALL relevant questions should implementation begin.
```
