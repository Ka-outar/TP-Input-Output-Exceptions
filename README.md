# TP-Input-Output-Exceptions
Exercise 1 – Simulating the ls Command

**Problem**
The goal is to simulate the Unix ls command in Java. The program must list all files and directories contained in a given path entered by the user. For each element, the program must display:
The absolute path
The type: <FILE> or <DIR>
Access permissions:
r if readable
w if writable
h if hidden

**Solution**
The solution is implemented using the File class from java.io. The program:
Reads a directory path using Scanner
Verifies that the path exists and is a directory
Iterates over its content using listFiles()
Determines the type and permissions of each element
The executable class is LsSimulator.

**Execution**
![1](https://github.com/user-attachments/assets/6d154df3-9705-4d51-85ab-f8ea663a79e0)

Exercise 2 – Object Serialization (Products)

**Problem**
The objective is to manage a collection of products and persist them using object serialization. The program must allow the user to:
Add products
Display all products
Search a product by ID
Delete a product
Save and reload products from a file (products.dat)

**Solution**
A Product class implementing Serializable is created. A business interface IProduitMetier defines the required operations. The class MetierProduitImpl implements this interface and handles serialization using ObjectOutputStream and ObjectInputStream.
The menu-driven application is implemented in the Application class, which continuously prompts the user for actions.

**Execution**
![21](https://github.com/user-attachments/assets/b9a30865-2538-452b-ac4a-e8ba7b88f96e)
![22](https://github.com/user-attachments/assets/d9197d20-e16c-4028-9345-eeb00cd96a86)
![23](https://github.com/user-attachments/assets/5264387c-1a05-4aba-af72-26fb1dfa152d)
![24](https://github.com/user-attachments/assets/7884be0c-fbb2-4276-99e2-9ecc42861c73)


Exercise 3 – Exception Handling
Part 1: Calculator

**Problem**
The objective is to handle common runtime errors such as:
Division by zero
Invalid numeric conversion
Unsupported arithmetic operations

**Solution**
The Calculator class implements methods that validate inputs and handle errors using conditional checks and try/catch blocks. Error messages are displayed instead of crashing the program.

**Execution**
![3](https://github.com/user-attachments/assets/f441588e-f384-4a71-ac16-0a0c7d9e3a11)

Part 2: Custom Exception – TooFastException

**Problem**
Create a custom exception that is thrown when a vehicle exceeds a speed limit of 90. The program must display the full call stack of the exception.

**Solution**
A custom exception TooFastException extending Exception is created. The Vehicle class tests a given speed and throws the exception when the speed is greater than 90. The exception is caught in the main method, where printStackTrace() is used.

**Execution**
![4](https://github.com/user-attachments/assets/0ee79184-733c-489a-b1e5-497b0c49f02d)




