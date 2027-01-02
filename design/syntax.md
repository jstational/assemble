**reserved words**
 - `static` for static
 - `protected` for protected
 - `private` for private
 - `abstract` for abstract
 - `final` for final
 - `class` for declaring a class

statements are seperated by semicolons  
container bodies are contained with curly braces  
parameters can be marked pointers by adding '*' after the class
& is the dereference operator

**identifiers**
 - can only have numbers, letters, and underscores
 - cannot start with a number

**classes**
 - declaration syntax:  
   `[modifiers] class [identifier] (: [superclasses])`  
   omit the parts wrapped in parentheses if this class does not extend anything

**callables**
 - declaration syntax:  
   `[modifiers] [identifier] ([parameters]) {body}`  
   omit the body and replace it with a semicolon if this is an abstract method  
 - shorthand declaration syntax:  
   `[modifiers] [identifier] ([parameters]) -> (expression) ;`
 - if the method does not return anything, it's return type should be `void`