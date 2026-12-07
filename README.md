# Foodie
A food ordering desktop app built with Java Swing. Owners register a restaurant and menu; customers search, order, use vouchers and check out.

## Run (JDK 8 or newer, from this folder)
    javac -d out *.java
    cp *.png out/foodie/
    java -cp out foodie.HomeD
On Windows (Command Prompt), replace the second line with:

    copy *.png out\foodie\

## Try it
1. Create an owner account, save the restaurant details and add food.
2. Create a customer account, log in and choose Order Food.

## Limitations
- Data is stored in plain text files, including passwords.
- Payment and chat are simulations only.
- Spaces in names are stored as underscores.
