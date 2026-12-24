1. Reference type p is useful to use it when we need to dispaly a certain method in that class but the object type when we need an override behaviour to be used.
2. p.getAuthor() fails when there is no method called getAuthor() in class.
3. calculatePrice() return different price for each products because each object override the main method from class and then apply their own discount.
4. @override behaviour use methods from the superclass and implement it in the subclasses so each subclass can reuse it, it helps to detect mistakes by checking in the super class for the same method and the user select which method to use.
5. Electronics class extends the parent class and inherit the methods and override the behaviors and ProductService is creating a list in parent class so it is treated a part of the parent class.  

Lab10 Interfaces:
1. Extends used to inherit methods from a parent class while implements is used for implementing interface method and can implement more than one interface.
2. Invoice is not a subclass of a product because when create the class did not add (extend product) and also did not inherit any method from product class.
3. when first.calculatePrice() declared as Printable is rejected because this interface does not have this method.
4. when getDisplayText() method removed from Invoice the error said the class does not override this method.
5. Customer could be added because it implements the interface Printable which is used to create the array list in DisplayService.