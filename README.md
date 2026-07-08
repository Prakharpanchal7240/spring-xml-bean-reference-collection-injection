# Spring XML Bean Reference Collection Injection

This project demonstrates **Collection Injection with Bean References** in the Spring Framework using **XML configuration**.

Unlike simple collection injection (Strings, Integers, etc.), this example injects **existing Spring beans** into collections using:

- `<ref bean="..."/>`
- `key-ref`
- `value-ref`

No annotations (`@Component`, `@Autowired`) are used. Everything is configured using the classic `application-context.xml`.

---

## Technologies Used

- Java
- Spring Framework
- Spring Core
- XML Configuration
- Maven
- Eclipse IDE

---

## Project Structure

```
src
├── main
│   ├── java
│   │   └── com
│   │       └── prakhar
│   │           └── springcore
│   │               └── beanreference
│   │                   ├── App.java
│   │                   ├── Student.java
│   │                   ├── Course.java
│   │                   ├── Duration.java
│   │                   └── CourseDetails.java
│   │
│   └── resources
│       └── application-context.xml
```

---

## Concepts Covered

- Spring IoC Container
- Dependency Injection
- XML Bean Configuration
- Collection Injection
- List Injection
- Map Injection
- Bean References
- `<ref bean="">`
- `key-ref`
- `value-ref`

---

## Bean Relationships

```
CourseDetails
│
├── List<Duration>
│      └── Duration Bean
│
└── Map<Student, Course>
       ├── Student Bean (Key)
       └── Course Bean (Value)
```

---

## XML Configuration Example

### Injecting Bean Reference into List

```xml
<property name="duration">
    <list>
        <ref bean="duration"/>
    </list>
</property>
```

### Injecting Bean References into Map

```xml
<property name="details">
    <map>
        <entry key-ref="student" value-ref="course"/>
    </map>
</property>
```

---

## Output

```text
CourseDetails [
 duration=[
   Duration [value={java=1, python=3, GenAI=4}]
 ],
 details={
   Student [data=[Prakhar, Nirmal, Raj, Mohit]]
   =
   Course [courseName=[JAVA, PYTHON, CSS]]
 }
]
```

---

## Key Learning

This project demonstrates how Spring can inject **existing beans into collections** instead of primitive values.

- Use `<ref bean="">` for List or Set bean references.
- Use `key-ref` to reference an existing bean as a Map key.
- Use `value-ref` to reference an existing bean as a Map value.
- Configure everything using XML without annotations.

---

## Author

**Prakhar Panchal**

Learning Spring Framework one concept at a time.