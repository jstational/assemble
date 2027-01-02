this language is statically typed with an object oriented with multiple inheritance paradigm meant to compile to a language without arrays, and mutable strings

**classes**
 - can extend multiple classes, inheriting their members
 - when multiple members from different superclasses have the same identifier except generics, it will throw a compile error
 - can be static, which prevents instantiating ths class
 - final classes cannot be extended

**inheritors**
 - inheritors implement abstract methods by overriding them with a implementation

**members**
 - members of the root except classes are automatically static
 - members are public if there is no access modifier

**class members**
 - can be:
    - **protected**, which only allows inheritors and this class to access it  
    - **private**, which only allows this class to access it  

**functions**  
 - refer to callables that are members of the root  
 
**containers**
 - refer to both callables and classes

**methods**
 - refers to callables within a class
 - abstract methods cannot have a body nor be called  
   abstract methods can only be declared in static classes
 - final methods cannot be overriden

**properties**
 - final properties are constant values
 - static properties only have one instance in a class

**callables**
 - callable parameters can be pointers

**primitives**
 - `num`
 - represents a double
 - `bool`
 - `char`
   - a number internally
 - `str`
   - unmodifiable string
 - `pool`
   - handled by creating a variable for each index