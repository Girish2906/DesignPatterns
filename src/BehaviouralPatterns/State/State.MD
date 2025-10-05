lets say we place an order, on the order page, it says preparing your order, then it changes to delivery person assigned, now out for delivery, now delivered.
It clearly states the purpose.
Its a behavioural design pattern that lets an object changes its behaviour when its internal state changes
It helps to encapsulate state-specific logic into separate classes
It also follows OCP, states can be added without altering the existing code

Whenever the object's behaviour depends on internal state, we use statePattern
when we want each state to have its own behaviour and rules
when we want state transition to be explicit(according to the client)

see state pattern is completely different from strategy, because strategies are completely independent of each other, while states move in a fixed pattern, and one state change does have some relation to other states.
state pattern is doing different things based on the state, hence the results may vary.
in strategy pattern the result will be same, at the end for example, the ride will be booked