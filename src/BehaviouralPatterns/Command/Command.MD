Its a BDP that turns a request into a seperate object, allowing us to decouple the code that issues the request from the code that performs it

This lets you add features like undo, redo, logging and dynmic command execution without changing the business logic  

you need to de-couple the sender and the receiver 
you need undo/redo request
you want batch operations
you want plugin architecture
you want to create macro or composite commands