## 1. Creating Mock Objects with the Mockito API
* **Code Example:** [UserServiceBasicBehaviorTest.java](./src/test/java/com/april/junit5/hello_mockito/service/UserServiceBasicBehaviorTest.java)

## 2. Common Use Cases for Mockito

### 2.1. Testing Services with External Dependencies
* **Context:** Mocking external dependencies such as databases, third-party APIs, file systems, or email services.
* **Purpose:** To isolate the component under test and focus strictly on verifying the core business logic without relying on actual external infrastructure.
* **Code Example:** [PaymentServiceTest.java](./src/test/java/com/april/junit5/hello_mockito/service/PaymentServiceTest.java)

### 2.2. Argument Verification and Capturing
* **Context:** Ensuring that a specific method is invoked correctly and passed the exact expected data.
* **Purpose:** * Validate objects before they are persisted (e.g., before calling a repository `save` method).
    * Verify correct data mapping (e.g., converting a `DTO` to an `Entity`).
    * Enforce and verify specific business rules during execution.
* **Code Example:** [ArgumentVerificationTest.java](./src/test/java/com/april/junit5/hello_mockito/service/ArgumentVerificationTest.java)

### 2.3. Testing Exception Scenarios
* **Context:** Simulating dependency failures, such as database downtime, API connection failures, or network timeouts.
* **Purpose:** To verify how the service handles exceptions, ensuring that error states are caught and managed gracefully.
* **Code Example:** [UserServiceExceptionScenariosTest.java](./src/test/java/com/april/junit5/hello_mockito/service/UserServiceExceptionScenariosTest.java)

### 2.4. Testing Asynchronous Operations
* **Context:** Handling code that executes asynchronously, such as callbacks, multi-threading, async APIs, or event-driven logic.
* **Purpose:** To simulate asynchronous operations as synchronous ones within the test environment, making the logic more predictable and easier to assert.
* **Code Example:** [UserServiceAsynchronousOperationsTest.java](./src/test/java/com/april/junit5/hello_mockito/service/UserServiceAsynchronousOperationsTest.java)

### 2.5. Partial Mocking with Spies (`@Spy`)
* **Context:** Using the `@Spy` annotation to wrap a real object, preserving its actual behavior while allowing specific methods to be overridden (stubbed).
* **Purpose:** Highly useful when certain internal methods of a class are difficult to test, or when you only want to mock a fraction of the object's behavior while keeping the rest intact.
* **Code Example:** [UserServiceOverrideSpecificMethodsTest.java](./src/test/java/com/april/junit5/hello_mockito/service/UserServiceOverrideSpecificMethodsTest.java)

### 2.6. Testing Multiple Mock Interactions
* **Context:** Managing complex workflows such as retry logic, caching mechanisms (e.g., simulating a cache miss on the first call and a cache hit on the second), multi-step processes, or state changes after consecutive calls.
* **Purpose:** To assert and verify scenarios that require multiple, distinct interactions with the same mock object within a single test execution.
* * **Code Example:** [UserServiceMultipleMockInteractionTest.java](./src/test/java/com/april/junit5/hello_mockito/service/UserServiceMultipleMockInteractionTest.java)
