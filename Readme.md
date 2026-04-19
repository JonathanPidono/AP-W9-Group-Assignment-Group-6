# Designing an OOO Driver Transformation Simulator

# Group 6 Members:
1. Dayrren Adriel Sujaya
2. Elvina Angelina
3. Jonathan Mathew Pidono
4. Revaline Shirelle Tungerapan

# How to compile and run the program
Compile: ./gradlew compileJava

Run: ./gradlew build

# Key Features Implemented
1. Medal Insertion = Insert a medal from the repository into its correct slot
2. Medal Ejection = Eject a medal from any slot to swap it
3. Transformation Scan = Tilt the Driver and scan medals to detect combos 
4. Full Combo Detection = Detects all 8 official combos with a chant output 
5. Invalid Form Detection = Output when medals don't match any named combo, less than 3 medals have been inserted, or the same type of medals is inserted for example the user inputs Taka, 6. Lion, Tora which counts as 2 HEAD, and 1 ARMS. 
7. Scanning Charge = Detected when the same loadout is scanned twice in a row 
8. Scan History = Keeps a list of all transformation results in the session

# Object Relationship:
Association: Represents a weak relationship between two objects. Both objects can exist independently.
- Main
- OOODriver

Aggregation: Represents a has-a relationship where one object contains another object but both have independent lifecycles.
- OScanner
- TransformationEngine

Composition: Stronger form of aggregation. “part-of” relationship with dependent lifecycles.
- ComboCatalogue
- MedalRepository
