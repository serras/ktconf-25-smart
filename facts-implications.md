## Facts and implications

The compiler keeps track of two forms of knowledge

* **Facts** about the types of a variable
  * And a little bit about Boolean values
* **Implications** describing _conditional_ knowledge

Whenever a new fact enters the knowledge base, <br />
a **solver** figures out the new facts

This knowledge never crosses function barriers **implicitly** <br />
you must opt in using **contracts**

* Only available for functions at this moment
* Soon available for property accessors too

<br />

[Time for some practice!](src/main/kotlin/ktconf/08-contracts.kt)