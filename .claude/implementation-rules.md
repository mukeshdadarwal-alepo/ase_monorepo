# Field Addition Auto-Questioning Rules

When user requests to "add a field" or "add field called [name]" or "add fields", ALWAYS ask these questions before generating any code:

## Required Questions for Field Addition:

### 1. **Location Context** 
**Question**: Where should I add the "[field_name]" field?

**Smart Suggestions Based on Current Context:**
- **Add Customer Wizard** (if on customer creation flow):
  - Customer Information section (Default - most common)
  - Contact Information section  
  - Personal Information section
  - Other Information section
- **360 Customer View** (if viewing existing customer):
  - Account Information panel
  - Billing Information panel
  - Customer Info tab
- **Trouble Ticket Management** (if on ticket page):
  - Ticket Information section (Default)
  - Ticket Action section
  - Additional Details section
- **Other location?** (please specify)

**Follow-up**: After which existing field should it appear? (provide list of current fields in selected section)

### 2. **Field Type with Smart Defaults**
**Question**: What type should "[field_name]" be?

**Contextual Suggestions:**
- **dropdown** (select from predefined options) - *Recommended for categorical data*
- **text input** (free text entry) - *For names, descriptions*
- **multiselect** (multiple choices) - *For tags, multiple categories*
- **radio buttons** (single choice, visible options) - *For 2-4 simple options*
- **checkbox** (yes/no or enable/disable) - *For boolean values*
- **date picker** - *For dates*
- **number input** - *For numeric values*
- **Other?** (please specify)

### 3. **Field Configuration** (Conditional based on type)
**If dropdown/multiselect/radio**:
- What are the available options? 
  - *Example: Email, Phone, SMS, In-Person, Letter*
- Any default selection?
- Should options be editable by admin?

**If text input**:
- Any character limits?
- Input validation (email format, phone format, etc.)?

### 4. **Business Rules**
**Question**: What are the validation and behavior rules?

**Smart Defaults:**
- Is this field **required**? (Yes/No)
- Should it be **visible to all user roles**?
- Any conditional logic? (show/hide based on other fields)
- Any integration with existing workflows?

### 5. **Technical Integration**
**Question**: How should this integrate with the system?

**Context-Aware Suggestions:**
- **API Integration**: 
  - Include in existing customer/ticket APIs? (Recommended)
  - Create new endpoint?
- **Database Storage**:
  - Add to existing table (customer/ticket) - *Default*
  - Create new table/relationship
- **Search/Filter**: Should this field be searchable/filterable?

### 6. **User Experience**
**Question**: Any special UX considerations?

**Smart Suggestions:**
- Field label text: "[field_name]" (editable)
- Help text/tooltip needed?
- Should it appear in summary views?
- Mobile responsiveness requirements?

## Enhanced Response Format:

**Instead of just asking questions, provide context-aware suggestions:**

```
I'll help you add the '[field_name]' field! Based on the current page context, here are my suggestions with questions:

**SUGGESTED PLACEMENT**: Customer Information section (most logical for this type of field)
- Is this correct, or would you prefer a different location?

**SUGGESTED TYPE**: Dropdown with options like [contextual examples]
- Does this match your requirements?

**REMAINING QUESTIONS**:
1. [Specific questions based on context]
2. [Additional clarifications needed]

Would you like me to proceed with these suggestions, or would you prefer to customize any of these settings?
```

## Context Detection Rules:

1. **Analyze current page/component** from conversation or screenshots
2. **Suggest most logical placement** based on similar existing fields
3. **Provide relevant examples** from the current domain (telecom/customer management)
4. **Offer progressive enhancement** - start with basics, add complexity as needed
5. **Learn from corrections** - if user changes suggestions, remember for future similar requests

## Implementation Notes:

- **Default to most common scenarios** but always confirm
- **Provide examples** from the current business domain
- **Use progressive disclosure** - core questions first, advanced options later
- **Enable iterative refinement** - allow users to confirm and adjust suggestions
- **Maintain conversation flow** - don't overwhelm with all questions at once