While creating objects, when we spot a similar pattern, we end up using Flyweight design pattern, to keep object creation memory under our check

Its a SDP which is used to minimize memory usage or computational cost, by sharing as much data as possible with similar objects

Its basically a data re-use platform, if many objects are similar, store their common data in one place, and share it across instances.

Intrinsic attribute => shared attribute... the attributes are common across.
Extrinsic attributes => they keep changing

For example, we are showing trees in google map, 
each tree will have 5 attributes
x coordinate, y coordinate, name, texture, color
So, the xc and yc will differ for each tree, but rest of the attributes will be similar.
So in such cases, we can share these 3 or whatever common attributes bw the objects.
