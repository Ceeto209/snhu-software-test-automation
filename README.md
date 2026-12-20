# CS-320: Software Test, Automation, and Quality Assurance

**Israel Vasquez | Southern New Hampshire University**

This repository contains selected artifacts from my CS-320 projects. These assignments demonstrate how I translate software requirements into functional Java code, create automated unit tests using JUnit 5, and evaluate software quality through testing and reflection.

## Portfolio artifacts

| Artifact | Description |
| --- | --- |
| [Contact.java](Contact.java) | Contact object with validated fields and an immutable identifier. |
| [ContactService.java](ContactService.java) | In-memory service that adds, updates, retrieves, and deletes contacts. |
| [ContactTest.java](ContactTest.java) | Unit tests for contact validation, boundary conditions, and field updates. |
| [ContactServiceTest.java](ContactServiceTest.java) | Unit tests for service operations, duplicate IDs, missing contacts, and invalid updates. |
| [Project Two: Summary and Reflections Report](CS320_ProjectTwo_Vasquez.docx) | Report explaining my testing approach, results, testing techniques, and professional reflections. |

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I can ensure my software is functional by testing it against its requirements throughout development rather than waiting until the end. In Project One, I used JUnit 5 to test valid inputs, invalid inputs, boundary conditions, and expected exceptions. For example, I verified that the contact service rejects duplicate IDs and invalid phone numbers without modifying existing contact information. In the complete Project One submission, my automated tests achieved 100% line and branch coverage across the six production classes. However, I learned that high coverage alone does not guarantee that software is correct or secure. I would also incorporate code reviews, static analysis, dependency checks, and integration testing to identify security and reliability issues before release.

### How do I interpret user needs and incorporate them into a program?

I begin by identifying what the user needs the software to accomplish and translating those needs into specific, measurable requirements. For the contact service, the customer required unique contact IDs, limits on field lengths, and the ability to add, update, and delete contacts. I incorporated those requirements into the Java classes and developed tests to verify that each requirement was met. When requirements are unclear, I would communicate with the user or stakeholder to clarify expectations before implementing a solution. This helps ensure that the finished program addresses the actual problem rather than simply functioning from a technical perspective.

### How do I approach designing software?

I approach software design by breaking a larger problem into smaller, manageable components with clear responsibilities. In Project One, I separated the contact object's data validation from the contact service's record management. This structure made the code easier to understand, maintain, and test independently. I also designed tests alongside the implementation so that I could identify defects early and verify that changes did not introduce new problems. Moving forward, I plan to continue applying modular design, automated testing, and continuous integration to develop reliable and maintainable software that meets user requirements.

## Technologies and skills

- Java and JUnit 5
- Unit testing and automated regression testing
- Boundary value analysis and equivalence partitioning
- JaCoCo code coverage analysis in the complete Project One project
- Input validation, exception handling, and separation of responsibilities

The four Java files are the original contact-service portfolio artifacts from Project One. The full project also included task and appointment services; those are discussed in the Project Two report but are not part of the required portfolio submission. Running the contact tests requires a Java project configured with JUnit 5.
