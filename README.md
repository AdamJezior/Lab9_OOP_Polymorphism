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
