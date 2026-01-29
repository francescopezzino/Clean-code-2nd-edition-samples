

### SOLID Principles

#### Single Responsibility Principle (SRP)

#### Open–Closed Principle (OCP)
The OCP suggests that when we add a new feature, we should add that new feature in one place, not in many places.


What modules ought to be recompiled if we add NotePads to CatalogItem? Answer: CatalogItem.java (of course) and probably5 Statement.java because it depends upon CatalogItem.java. Now ask yourself whether Statement.java should have to be recompiled.

I contend that at least the rent function of Statement.java should not have to be recompiled when we add NotePads, because nothing within that function needs to know anything about NotePads.

This is a violation of the Dependency Inversion Principle (DIP). This principle is violated when high-level policies directly depend on low-level details. The addition of NotePads is a low-level detail that the rent function should not depend upon.