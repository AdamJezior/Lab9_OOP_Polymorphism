What is the difference between the reference type and the object type in Product p = new Book(...)?
the reference for p is Product while p is an object type of Book

Why does p.getAuthor() fail to compile when p refers to a Book?
  it fails to compile due to the objects being in an array list with private fields

Why does product.calculatePrice() return different results for different products in the same loop?
  the loop goes through the array list

What is the purpose of @Override and how does it help detect mistakes?
  the purpose of @Override is to catch a function trying to run and running a different function instead

Why did ProductService not need to change when Electronics was introduced?
  ProductService is an array list of product which electronics is a part of

  final output:
name='Java Programming', price=45.0 | Author: John Smith
Final price: 40.50
name='Video Editor', price=80.0 | Licence: Annual
Final price: 64.00
name='Notebook', price=10.0
Final price: 10.00
name='Headphones', price=100.0 | warrentyMonths=24
Final price: 95.00
name='tablet', price=120.0 | warrentyMonths=12
Final price: 114.00
Total: 323.50


Lab 9:
1,
extends allows a class to call methods and use variables from its parent class,
implement forces a class to create override methods for the implements methods,
2,
invoice is not a subclass of product because it uses printable to get the data it needs,
both Book and Invoice can implement Printable because they both use override for the function,
3,
this is because printable dosent declare calculate price.
4,
this is caused by the objects in the list having implemented the getDisplayText() method,
5,
method does not override or implement a method from a supertype, this is because invoice dosent declare a  getDisplayText() method,
6,
this is due to displayservice using the interface printable for getting object methods for the getDisplayText() method,