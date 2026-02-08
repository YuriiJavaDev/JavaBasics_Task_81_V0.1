# Favorite Languages List (JavaBasics_Task_81_V0.1)

## 📖 Description
This project simulates a simple blog entry preparation where a list of favorite programming languages is stored in a fixed-size array. The primary focus is understanding how to retrieve the total capacity of an array using the built-in `length` property.

## 📋 Requirements Compliance
Task 81:
**Create a String array for 3 elements, fill them, and display the array size.**

**Requirements:**
- Declare a `String[] favoriteLanguages`.
- Allocate space for 3 elements.
- Assign the string `"Java"` to all three indices (0, 1, and 2).
- Access and output the `favoriteLanguages.length` property.

## 🚀 Architectural Stack
- **String Arrays**: Managing collections of reference data types.
- **Array Metadata**: Utilizing the `.length` field to programmatically determine the size of the structure.

## 🏗️ Implementation Details
- **Fixed Length**: In Java, once an array is created with `new String[3]`, its `length` property becomes immutable. It represents the capacity (how many items it can hold), not how many items have been "meaningfully" added.
- **Zero-Based Indexing**: Even though the length is 3, the indices used are 0, 1, and 2.



## 📋 Expected result
```text
Number of favorite languages: 3
My Favorite Languages List: [Java, Java, Java]
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── FavoriteLanguages.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class FavoriteLanguages {
    public static void main(String[] args) {
        String[] favoriteLanguages = new String[3];
        favoriteLanguages[0] = "Java";
        favoriteLanguages[1] = "Java";
        favoriteLanguages[2] = "Java";

        System.out.println("Number of favorite languages: " + favoriteLanguages.length);
        System.out.println("My Favorite Languages List: " + Arrays.toString(favoriteLanguages));
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
