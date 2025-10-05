Its a behavioural design pattern that extracts the traversal bhv of a collection into a seperate design pattern. It traverses the elements without exposing the underlying operation.
It encapsulates all of the traversal details. Several Iterators can go through the same collection at the same time.

when to use it:
when we don't want the client to know of how are we iterating in the list
we need multiple ways to traverse a collection
you want to decouple iteration logic from collection logic
when we want a unified way to traverse different types of collection.

