package TinyAccount

/*
    Steps
    1. Define the interface named Identifiable
    2. Define the abstract class named AccountBase
        a. AccountBase has two properties that each have setters,
           displayName and xP.
        b. This abstract class has a property named level that
           is computed via a custom getter.
    3. Define the data class ProfileUpdate.
       a. Three properties: updateId, newDisplayName, and deltaXP
       b. Override equals() so that two updates are considered equal if
          and only if updateId matches.
       c. Override hashCode().
    4. Define the main method enough to test ProfileUpdate.
       a. Instantiate two ProfileUpdate objects with
          the same updateId but different other files.
          Then print whether they are equal.
       b. Create a ProfileUpdate object that has a different updateId value,
          and print whether it equals the first ProfileUpdate object.
    5. Define a concrete class named UserAccount which
       implements the interface and abstract class.
        a. This class has three regular properties, complying with the requirements
           of the interface and the abstract class.
        b. This class has a function named summary that prints the display name
           and the level.
        c. The class also has an apply method, which updates values using
           corresponding values from a ProfileUpdate object.
    6. Finish the main method.
       a. Create an instance of UserAccount.
       b. Print level.
       c. Try setting the displayName property to an empty string,
           then set it to a valid value.
       d. Try setting xp to -50, then later to a valid value.
 */

fun main() {
    println("Tiny Account")
    val update1 = ProfileUpdate(updateId = 1, newDisplayName = "Chi Terrier", 100)
    val update2 = ProfileUpdate(1, "", deltaXP = -100)
    println("update1 'equals' update2? ${update1 == update2}")
    val update3 = ProfileUpdate(3, "Austrian Armadillo", 100)
    println("update1 'equals' update3? ${update1 == update3}")
    val account = UserAccount(1)
    account.summarize()
    println("Attempting to apply an update with invalid values.")
    account.apply(update2)
    account.summarize()
    println("Attempting to apply an update whose values are all valid.")
    account.apply(update1)
    account.summarize()
}