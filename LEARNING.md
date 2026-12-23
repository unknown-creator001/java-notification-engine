# Beginner extension — interface-based notification design

## Study first
An interface declares a contract; a class implements it. Method dispatch uses the actual implementation at runtime. An abstract base class shares behavior but cannot be directly instantiated. Composition supplies a Consumer sink rather than using a real network. The Strategy pattern lets the engine select a strategy without depending on its type. Generics constrain types; Collection<? extends Sender> accepts collections of compatible subtypes.

## Milestones
1. Draw Notification -> NotificationEngine -> Sender -> simulated strategies. Explain why the engine should not instantiate providers.
2. Build the constructor registry with an EnumMap, reject duplicate channels and expose no mutable map.
3. Implement deliver: look up channel, delegate via interface, return simulated success; translate expected DeliveryException to a safe failure. Do not swallow invalid input.
4. Implement deliverAll with streams. Run the sample and JUnit tests. Add a fake strategy in a test and explain how it demonstrates dependency inversion.
5. Independent extensions: generic MessageTemplate<T>, new channel with no engine change, retry policy for safe simulated delivery, template formatting and notification history.

## Completion gate
- [ ] Explain interface versus abstract class, polymorphism, composition, generics.
- [ ] Add a fourth simulated provider without changing engine business logic.
- [ ] Tests pass; write at least one failure case yourself.
