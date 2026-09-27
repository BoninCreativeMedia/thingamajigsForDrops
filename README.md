
Thingamajigs For MC 26.x
=======

This edition of Thingamajigs is the real 2.0.0 version.

Features are different but any feature that is not the same should convert to a new version, thus allowing old worlds to update easily.

Most features will still be in the mod, especially things like specific electronics, lights and special furniture.

Features that were left in the mod for no reason (as they did not fit the theme) are removed.

Traffic related features, railroad related and other are completely gone.



You can build this mod from the source. Here are some tips:

- Remember to refresh your gradle status when you open the repository in an IDE for the first time, and when you've used other repositories which have separate dependencies from this mod.
- When using `runClient` or `runServer`, use the Java version recommended for the update branch selected (e.g. Java 25 for 26.2)
- Use hotswapping (if possible in a version) to test quick edits in methods (for bug fixing and feature improvement)

Missing dependencies/libraries?
run `gradlew --refresh-dependencies` to refresh the local cache and `gradlew clean` to reset everything.