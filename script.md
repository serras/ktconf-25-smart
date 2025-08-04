* Start with [title](title.md)
* Introduce the [domain](src/main/kotlin/ktconf/00-domain.kt)
  * Important: the way we detect whether we have one kind of character is by the methods we can call on them
  * For now we assume the check for kind of spell is done in `cast`
* First example: [cut down a tree](src/main/kotlin/ktconf/01-cut-tree.kt)
  * By the code that we can call, we see that the compiler knows about the types
  * In IntelliJ, smart casting is shown with green
  * Smart casting applies right after `is`, as can be seen by the guard
  * By the way, we can remove the duplication of `else` using only guards
* Go back and compare with [Java](src/main/java/ktconf/CutTree.java)
  * Main differences, the name
* Go back to [cut down a tree](src/main/kotlin/ktconf/01-cut-tree.kt)
  * Stress that none of this is linked to the way we write the code
  * Show the case with guards, show the case with ifs
* Introduce the interactive time
* First, defeat a dragon
  * What is going to happen when I write the code?
  * What we learn: smart casting only tracks TYPES
* Second, open a magical door
  * Ask the question of why this even compiles
  * Rewrite the code in a more explicit form
  * And then rewrite in the more realistic form
  * What we learn: smart casting tracks control flow
* Go to [first summary](basics.md) 
* Now we're going to talk about nullability, and how it fits the framework
  * Note the smart casts in `mainElement`
  * Why does it work?
  * Go to the simplified version, and rewrite it noticing the equivalences
  * Introduce the intersections, and go to [slide](intersections.md)
  * Then describe how the [combination](type-system-coolness.md) is very powerful
* Now we move to conditional contracts
  * Describe the implication with light a fire
  * Then move to describe the problems with abstraction
  * And how [contracts](facts-implications.md) solve those problems
* Let's [practice](src/main/kotlin/ktconf/08-contracts.kt) with writing a few more contracts
* In fact, the compiler creates intermediate values all the time
  * Let's look at it in the melt door examples
  * We can see how we expand things into ANF to clarify what's going on
* Let's change topics to stability, one of the most surprising parts of the framework
  * Use the example of the weird boss
  * Look at the source doe
  * And then try to [summarize](stability.md)
  * Then go back and change the line to `when (val finalBoss = finalBoss)`
  * We stabilize by essentially "capturing" the value once