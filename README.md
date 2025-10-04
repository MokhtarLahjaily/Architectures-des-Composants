# SpringXML — IoC and Annotations Demos

A minimal Spring project demonstrating inversion of control via:
- XML configuration (SpringConfig.xml)
- Annotation-based component scanning and injection

## Prerequisites
- Java 21
- Maven (use the provided wrapper: mvnw / mvnw.cmd)

## Build
```bash
# Windows PowerShell
./mvnw -q -DskipTests package

# (Optional) Run tests
./mvnw -q test
```

## Run the demos (from your IDE)
All classes below have a main method.

- XML-based IoC demo:
  - Main class: ma.lahjaily.springxml.presentation.SpringXmlApplication
  - Uses src/main/resources/SpringConfig.xml
  - Example output: XML: gestion.calcul() = 1000.0

- Annotation-based IoC demo:
  - Main class: ma.lahjaily.springxml.presentation.SpringAnnotation
  - Uses component scanning over ma.lahjaily.springxml
  - Example output: Annotation: gestion.calcul() = 1000.0

- Instantiation (manual, without Spring) — static wiring:
  - Main class: ma.lahjaily.springxml.presentation.InstanciationStatique
  - Creates objects directly and wires them manually
  - Example output: Statique: gestion.calcul() = 1000.0

- Instantiation (manual, without Spring) — dynamic wiring via reflection:
  - Main class: ma.lahjaily.springxml.presentation.InstanciationDynamique
  - Pass the implementation class name as the first argument (optional):
    - No args: uses ma.lahjaily.springxml.dao.CalculV1 by default
    - Example arg for CalculV2: ma.lahjaily.springxml.dao.CalculV2
  - Example output: Dynamique(ma.lahjaily.springxml.dao.CalculV1): gestion.calcul() = 1000.0

Note: Running from the command line without additional setup is not shown here because it requires building a custom executable jar or adding the Maven Exec Plugin. Using your IDE is simplest for this classroom project.

## Switching implementations (cal1 ↔ cal2)
- Annotation-based injection:
  - Edit ma.lahjaily.springxml.metier.Gestion and change the qualifier on the ICalcul injection point:
    ```java
    @Qualifier("cal2")
    private ICalcul cal;
    ```
- XML-based injection:
  - Edit src/main/resources/SpringConfig.xml and change the gestion bean property ref from cal1 to cal2:
    ```xml
    <property name="cal" ref="cal2"/>
    ```

## Project layout (key files)
```
src/
  main/
    java/ma/lahjaily/springxml/
      dao/ICalcul.java, CalculV1.java, CalculV2.java
      metier/IGestion.java, Gestion.java
      presentation/SpringXmlApplication.java, SpringAnnotation.java
    resources/
      SpringConfig.xml
```

## Notes
If you want to switch to cal2 for annotation-based injection, change the qualifier in Gestion to @Qualifier("cal2").
For XML-based injection, change the ref in SpringConfig.xml for gestion from cal1 to cal2.

## Annotations used and how to experiment

- @Component (on dao and metier classes): marks a class as a candidate for component scanning.
  - Try: remove @Component from `CalculV1` and run `SpringAnnotation` → injection will fail because the bean is not discovered.

- @Primary (on `CalculV1`): makes it the default `ICalcul` when multiple candidates (`CalculV1`, `CalculV2`) exist.
  - Try: comment out `@Qualifier` in `Gestion` and run `SpringAnnotation` → Spring will pick `CalculV1` due to `@Primary`.

- @Autowired (in `Gestion`): injects `ICalcul` implementation.
  - Try: remove `@Autowired` and only leave the setter `setCal(...)` → field will be null unless Spring uses the setter. Add `@Autowired` on the setter to wire via setter injection.

- @Qualifier("cal1") (in `Gestion`): selects which bean to inject when there are multiple implementations.
  - Try: change to `@Qualifier("cal2")` and run `SpringAnnotation` → `Gestion` will use `CalculV2`.

- @Lazy (on `Gestion` and Java-configured `gestionJava`): defers bean initialization until first use.
  - Try: add a log statement in `Gestion` constructor; run `SpringAnnotation` and observe initialization happens when the bean is first retrieved/used.

- @Configuration and @Bean (in `config.AppConfig`): defines beans using Java configuration (alternative to XML and component scanning).
  - Try: create a small main that boots `new AnnotationConfigApplicationContext(AppConfig.class)` and fetches `gestionJava` to see Java-config-driven wiring.

- XML beans (`SpringConfig.xml`): demonstrates classic XML-based wiring alongside annotations.
  - Try: run `SpringXmlApplication` and flip the `gestion` property `ref` between `cal1` and `cal2`.

Optional experiments
- Bean scopes: add `@Scope("prototype")` to `Gestion`, fetch multiple instances from context, and compare references.
- Lifecycle hooks: add `@PostConstruct` and `@PreDestroy` methods to `Gestion` to observe init/destroy.
- Profiles: annotate `CalculV1` with `@Profile("dev")` and `CalculV2` with `@Profile("prod")`, then run with `spring.profiles.active=dev|prod`.
