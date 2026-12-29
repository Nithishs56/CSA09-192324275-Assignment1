# CSA0907 · Programming in Java
Jaana Nithish · 192324275 · SIMATS School of Computing

[CO1 Assignment 1 report](CSA0907_Assignment1.pdf) · [Assignment programs](Assignment1) · [Session 1 labs](Session01)

## Running the examples
Use JDK 21. Each Q folder has a Java entry point in package application and a pair of input.txt and output.txt files. The shared model and service packages are compiled once. From the repository root, in Bash or Git Bash, run:

```bash
bash check.sh
```

This compiles to a temporary directory, runs all 12 examples in separate JVMs and compares each output with the recorded result. To run a single assignment or lab example:

```bash
mkdir -p out
javac -d out Assignment1/model/*.java Assignment1/service/*.java Assignment1/Q*/*.java Session01/Exp*/*.java
java -cp out application.Q10 < Assignment1/Q10/input.txt
java -cp out DigitWords < Session01/Exp01/input.txt
java -cp out DigitalRoot < Session01/Exp02/input.txt
```

Change Q10 in both places to run Q01 through Q09. Use a fresh JVM per example to reset token numbering.

## Results
| Program | Input format | Result |
|---|---|---|
| Q01 | ID, age | W1 receives token 1 |
| Q02 | Two row lengths | Two doctors have 2 and 1 slots |
| Q03 | Three starting indices | Two appointments booked, third refused. E served first |
| Q04 | ID, age | INR 500.00 bill changes from unpaid to paid |
| Q05 | Two IDs | Two schedules share tokens 1 and 2 |
| Q06 | Three ages | Walk-in, booked and emergency priorities 3, 1 and 0 |
| Q07 | Three ages | Dynamic dispatch returns 3, 2 and 0. Both overloads run |
| Q08 | ID, age | E8 is urgent |
| Q09 | Two invalid ages, negative fee, index | Six invalid operations rejected, one booking retained |
| Q10 | Category ID age eligible, repeated until EOF | Six served, INR 2750.00 billed |
| Exp01 | One integer per line | 123 becomes One Two Three. Leading zeros preserved |
| Exp02 | One nonnegative integer per line | 9875 becomes 29, then 11, then 2 |

Q10 accepts W (walk-in), E (emergency), C (clinic appointment) or T (teleconsultation), a single-word ID, an integer age and true/false eligibility. Input fixtures use synthetic data. The example uses one doctor, two slots and an assumed 50% subsidy. A booking includes check-in. See the report for constraints and test cases.
