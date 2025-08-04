## Intersection types, like `Wizard? & Any`

A value with such a type is an instance of **both** types

### Rules to remember

1. If `Child : Parent`, then `Child & Parent` equals `Child`
2. For nullable types, `Moo? & Any` equals `Moo`

### Quiz time!

What are the results of these intersections, <br />
where `T` may or may not be nullable?

1. `T & Any?`
2. `T & Nothing`

<br />

[Let's keep going](type-system-coolness.md)