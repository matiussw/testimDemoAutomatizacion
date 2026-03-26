# language: en
@booking
Feature: Book a travel destination on Testim Demo
  As a PO I want to book a trip online using the price filter
  so that my clients have independence when choosing their destination.

  Background:
    Given the user is on the Testim booking homepage

  @critical @smoke
  Scenario Outline: Successful booking with price filter and promo code
    When  the user sets departure date "<departure>", return date "<return>", "<adults>" adults and "<children>" children
    And   the user clicks SELECT DESTINATION
    And   the user clicks LOAD MORE to display all destinations
    And   the user filters price up to "<maxPrice>"
    And   the user selects the destination "<destination>"
    And   the user fills in name "<name>", email "<email>", SSN "<ssn>", phone "<phone>" and uploads a file
    And   the user applies promo code "<promoCode>"
    And   the user checks I agree to the terms and conditions
    And   the user clicks PAY NOW
    Then  the confirmation message "Booked" should be displayed

    Examples:
      | departure  | return     | adults | children | maxPrice | destination | name         | email                    | ssn         | phone          | promoCode  |
      | 04/01/2026 | 04/15/2026 | 2      | 1        | 300      | Tongli      | John Doe     | john.doe@example.com     | 123-45-6789 | +17871234567   | PROMO10    |
      | 05/10/2026 | 05/20/2026 | 1      | 0        | 400      | Flagstaff   | Jane Smith   | jane.smith@example.com   | 987-65-4321 | +17879876543   | SUMMER20   |
      | 06/05/2026 | 06/12/2026 | 2      | 1        | 1200     | Shenji      | Alice Brown  | alice.brown@example.com  | 456-78-9012 | +17874567890   | WINTER15   |

  # ─────────────────────────────────────────────────────────────────────────
  # CASOS NO RUTA CRÍTICA — escritos, no automatizados
  # ─────────────────────────────────────────────────────────────────────────

  @manual @negative
  Scenario: Booking attempt without selecting a destination
    # Precondition: User is on the booking page
    # Steps:
    #   1. Fill in travel dates and passenger count
    #   2. Click SELECT DESTINATION
    #   3. Do NOT select any destination card
    #   4. Attempt to proceed to personal data form
    # Expected: System shows a validation message "Please select a destination"
    # Status: NOT AUTOMATED — low risk, covered by smoke test implicitly

  @manual @negative
  Scenario: Booking with an invalid promo code
    # Precondition: User has filled all data up to the promo code step
    # Steps:
    #   1. Enter an invalid/expired promo code (e.g. "INVALID99")
    #   2. Click Apply
    # Expected: System shows "Invalid promo code" or similar error
    # Status: NOT AUTOMATED — UI feedback unclear in demo app

  @manual @negative
  Scenario: Booking with invalid SSN format
    # Precondition: User is on the personal data form
    # Steps:
    #   1. Enter SSN without dashes (e.g. "123456789")
    #   2. Attempt to proceed
    # Expected: Validation error "SSN must follow format xxx-xx-xxxx"
    # Status: NOT AUTOMATED — field does not enforce format in current demo

  @manual @negative
  Scenario: Booking with invalid phone number format
    # Precondition: User is on the personal data form
    # Steps:
    #   1. Enter phone without +1787 prefix (e.g. "5551234567")
    #   2. Attempt to proceed
    # Expected: Validation error "Phone must start with +1787 and contain 11 digits"
    # Status: NOT AUTOMATED — field does not enforce format in current demo

  @manual @negative
  Scenario: Proceed without accepting terms and conditions
    # Precondition: All form data is filled correctly
    # Steps:
    #   1. Leave the "I agree to terms and conditions" checkbox unchecked
    #   2. Click PAY NOW
    # Expected: System blocks the action and shows "You must accept the terms"
    # Status: NOT AUTOMATED — button behaviour unclear without T&C checked

  @manual @boundary
  Scenario: Filter price to zero — no destinations shown
    # Precondition: Destinations list is loaded
    # Steps:
    #   1. Drag price slider completely to the left (0)
    # Expected: No destination cards are shown, empty state message displayed
    # Status: NOT AUTOMATED — slider interaction unreliable in demo

  @manual @boundary
  Scenario: Maximum passenger count (boundary value)
    # Precondition: User is on the home page
    # Steps:
    #   1. Set adults to maximum allowed value
    #   2. Set children to maximum allowed value
    # Expected: System accepts the values and continues the flow
    # Status: NOT AUTOMATED — max value not documented in demo spec

  @manual @upload
  Scenario: Upload unsupported file type
    # Precondition: User is on the personal data form
    # Steps:
    #   1. Attempt to upload a .exe or .pdf file (unsupported format)
    # Expected: Validation error "Invalid file type"
    # Status: NOT AUTOMATED — file type restriction not enforced in demo
