### H05E02_Boot_Hard — Learn Java with a Tiny PC Simulator

This repository is a small, focused Java 17 project that models a personal computer (PC) assembled from components like CPU, GPU, RAM, PSU, and Motherboard. It’s designed as a learning aid for Java beginners to practice:

- Working with Java records (immutable data carriers)
- Object composition and encapsulation
- Control flow and defensive programming
- Custom exception hierarchies
- Gradle basics (build tool)

The code purposefully keeps the domain simple so you can concentrate on Java fundamentals while still seeing how pieces fit together into a coherent program.


---

### Quick Start (macOS)

Prerequisites:
- Java 17 (Temurin, Zulu, or Oracle JDK are fine). Check: `java -version` should show 17.x
- No need to install Gradle; the project ships with the Gradle Wrapper.

Build the project:

```
./gradlew build
```

Open in IntelliJ IDEA (recommended for learners):
- File → Open… → select the project root (`H05E02_Boot_Hard`)
- IntelliJ will detect Gradle and index sources automatically.

Run code:
- The file `src/de/tum/cit/fop/PC.java` has a `main(String[] args)` entrypoint you can use for experiments. It’s empty by default—add sample code there (see “Try It” below), then right‑click the file and choose “Run PC.main”.


---

### Project Layout

```
H05E02_Boot_Hard/
├─ build.gradle                 # Gradle (Java plugin, Java 17)
├─ settings.gradle
├─ gradlew, gradlew.bat        # Gradle Wrapper scripts
├─ gradle/wrapper/*            # Gradle Wrapper binaries/config
└─ src/de/tum/cit/fop/
   ├─ PC.java                  # Orchestrates boot logic and validation
   ├─ component/
   │  ├─ CPU.java              # record CPU(model, socket, powerConsumption, price)
   │  ├─ GPU.java              # record GPU(…) + composed RAM + price override
   │  ├─ Motherboard.java      # record Motherboard(…)
   │  ├─ PSU.java              # record PSU(model, wattage, connectorTypes, price)
   │  └─ RAM.java              # record RAM(…)
   └─ exception/
      ├─ BootFailedException.java        # base runtime exception
      ├─ MissingCPUException.java        # thrown if CPU is missing
      ├─ MissingGPUException.java        # thrown if GPU is missing
      ├─ MissingRAMException.java        # thrown if RAM is missing
      ├─ MissingConnectorException.java  # PSU lacks required GPU connector
      ├─ NotEnoughPowerException.java    # PSU wattage insufficient
      └─ UnsupportedDeviceException.java # incompatible sockets/interfaces/tech
```


---

### Code Tour (What to Read and Why)

1) `PC` (record) — the “system assembler”
- File: `src/de/tum/cit/fop/PC.java`
- Teaches: records with components, compact constructor validation, control flow, private helper methods, exception handling, and a tiny `main` entrypoint.
- Highlights:
  - Compact constructor enforces required components (CPU/GPU/RAM):
    - Missing ones throw `MissingCPUException`, `MissingGPUException`, or `MissingRAMException`.
  - Compatibility checks:
    - PSU connectors vs GPU connector (`isPSUCompatibleWithGPU`)
    - RAM tech vs motherboard supported tech (`isRAMCompatibleWithMotherboard`)
    - GPU interface vs motherboard interface (`isGPUCompatibleWithMotherboard`)
    - CPU socket vs motherboard socket (`isCPUCompatibleWithMotherboard`)
  - Power budget: `isEnoughPower()` sums component power consumption and compares to PSU wattage.
  - Boot flow: `boot()` performs validations, throwing domain‑specific exceptions on failure; `start()` catches `BootFailedException` and prints user‑friendly messages.

2) Components (records) — immutable data holders
- `CPU`, `RAM`, `Motherboard`, `PSU` are pure records with fields, types, and doc comments.
- `GPU` is a record that composes a `RAM` instance and overrides `price()` to include GPU + RAM price.
- Note for learners: records automatically generate accessors (e.g., `cpu.socket()`), `equals`, `hashCode`, and `toString`, and are ideal for simple, immutable “data carrier” types.

3) Exceptions — readable error handling
- `BootFailedException` (base) extends `RuntimeException` and carries friendly default messages.
- Specific subclasses communicate domain problems clearly: missing parts, incompatible interfaces, insufficient power.
- This structure encourages catching the base class when you care about “boot failed for any reason,” while leaving detailed type information for more advanced handling paths.

4) Gradle basics
- `build.gradle` applies the Java plugin, sets `sourceCompatibility = 17`, and points `main` sources to `src`.
- No tests are present yet; you can add a `test` source set later to practice JUnit.


---

### Learning Topics Mapped to the Code

- Java Records (Java 16+; used here with Java 17)
  - Files: `CPU.java`, `GPU.java`, `RAM.java`, `PSU.java`, `Motherboard.java`, `PC.java`
  - Concepts: immutable state, generated accessors, compact constructors, method overrides in records.

- Composition vs Inheritance
  - Example: `GPU` composes a `RAM` instance and factors it into pricing.

- Defensive Programming
  - `PC` compact constructor ensures required parts are present up front.
  - `boot()` performs domain checks before declaring success.

- Control Flow and Predicates
  - Helper methods like `isEnoughPower()` and `isGPUCompatibleWithMotherboard()` keep logic readable.

- Custom Exception Hierarchies
  - Clear, focused exceptions communicate why boot failed.

- Gradle Wrapper Usage
  - Reproducible builds without installing Gradle globally.


---

### Try It: Build a PC and Start It

Paste the following into `PC.main(String[] args)` to experiment. Then run `PC.main` from your IDE.

```java
// Inside PC.main(String[] args)
var ram = new de.tum.cit.fop.component.RAM(
        "Kingston Fury 16GB", "DDR5", 16, /*W*/6, /*$*/49.99);
var gpuRam = new de.tum.cit.fop.component.RAM(
        "GDDR6 8GB", "GDDR6", 8, /*W*/10, /*$*/39.99);
var gpu = new de.tum.cit.fop.component.GPU(
        "NVIDIA 4060", "PCIe 4.0 x16", gpuRam, "8-pin", /*W*/115, /*$*/299.99);
var cpu = new de.tum.cit.fop.component.CPU(
        "Ryzen 5 7600", "AM5", /*W*/65, /*$*/199.99);
var motherboard = new de.tum.cit.fop.component.Motherboard(
        "MSI Pro B650M", "AM5", "DDR5", "PCIe 4.0 x16", /*W*/35, /*$*/129.99);
var psu = new de.tum.cit.fop.component.PSU(
        "Corsair 550W", 550, java.util.List.of("8-pin", "6+2-pin"), /*$*/69.99);

var pc = new de.tum.cit.fop.PC(motherboard, cpu, gpu, psu, ram);
System.out.printf("Total price: $%.2f%n", pc.calculateTotalPrice());
pc.start();
```

Try breaking compatibility (e.g., change the motherboard CPU socket or RAM technology) and see which exception fires and what message is printed.


---

### Exercises (Self‑Study)

1) Clean up boolean helpers
- In `PC`, methods like `isPSUCompatibleWithGPU()` can be simplified to a single return expression. Refactor for clarity.

2) Strengthen validations
- Add null checks for `motherboard` and `psu` in the `PC` compact constructor, throwing appropriate exceptions (you can introduce `MissingMotherboardException`/`MissingPSUException` for practice).

3) Extend the domain
- Add a `Storage` component (e.g., `SSD`) with interface constraints (SATA vs NVMe) and include it in power and price.

4) Write tests
- Add JUnit 5 to `build.gradle` and create tests for success and each failure mode. Verify that messages are helpful.

5) Make power checks more realistic
- Include headroom (e.g., require 20% margin over the sum of power consumption) and see how this impacts passing/failing builds.

6) Improve user feedback
- Localize error messages or format them as a single report listing all detected incompatibilities.


---

### Troubleshooting

- Build fails with Java version error
  - Ensure `java -version` reports 17.x. On macOS, you can switch JDKs with `sdkman` or by setting `JAVA_HOME`.

- `gradlew` permission denied on macOS
  - Run `chmod +x gradlew` once to make the wrapper script executable.

- Nothing happens when I run `PC.main`
  - Ensure you actually construct a `PC` and call `start()` (see the “Try It” snippet). Without that, `main` does nothing.


---

### Design Notes and Tips for Learners

- Why records here?
  - Records reduce boilerplate for immutable data classes. They are perfect for modeling hardware parts where fields should not change after construction.

- Where does behavior live?
  - We keep domain rules (compatibility, power budget) in `PC`. Components stay small and focused.

- Exceptions as documentation
  - Clear, specific exception types make debugging and user messages more meaningful than returning `boolean` or `null`.

- Stepwise refinement
  - `boot()` delegates to small predicate methods. This pattern keeps complex conditions readable and testable.


---

### FAQ

- Can I run this with `./gradlew run`?
  - Not by default. The project uses the Java plugin, not the Application plugin. Either add the Application plugin and point `mainClass` to `de.tum.cit.fop.PC`, or run from your IDE.

- Why does `GPU` include a `RAM` field?
  - Many GPUs include onboard memory. This also demonstrates composition and how `price()` can aggregate the cost of composed parts.


---

### Glossary

- Record: A Java type for immutable data carriers that automatically supplies constructor, accessors, `equals`, `hashCode`, and `toString`.
- Compact constructor: A constructor body in a record (`public RecordName { ... }`) used for validation.
- PSU: Power Supply Unit; provides power and connectors to components.
- Socket / Interface / Technology: Compatibility constraints (e.g., AM5 CPU socket, PCIe GPU interface, DDR5 RAM tech).


---

### License

Educational use. If you reuse the code, add attribution to the original project name.
