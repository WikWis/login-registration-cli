# 🔐 Login & Registration CLI

A simple command-line application built with Java to demonstrate different approaches to password storage. It allows users to register, log in, and compare four password storage strategies.

## ✨ Technologies

- `Java 21`
- `Password4j`

## 🚀 Features

- Interactive user registration and login
- Four password storage strategies:
  - Plaintext
  - MD5
  - MD5 with salt
  - MD5 with salt and pepper
- Random salt generation
- Comparison of stored password representations
- Authentication result for each strategy
- Implementation of the Strategy and Builder design patterns

## 📍 The Process

I created this game as part of a university laboratory assignment. The main goal of the assignment was to create an application to understand different approaches to password storage, mainly the role of hashing, salt, and pepper in user authentication.

I chose to accomplish this task using two design patterns: **Strategy** and **Builder**.

I created a `HashStrategy` interface that defines how passwords hashed. Each approach is implemented as a separate class: `NoHash`, `MD5Hash`, `MD5SaltHash` and `MD5SaltPepperHash`.

I separated salt generation and pepper management into two additional interfaces, `SaltGenerator` and `PepperProvider`. This allows different implementations to be used independently of the password hashing strategy.

The `UserService` is responsible for registration and authentication. The `UserService` objects are initalized using the **Builder design pattern**. It simplifies configuration of different instances using different `UserRepository`, `HashStrategy`, `SaltGenerator` and `PepperProvider`

This approach allowed me to separate responsibilities, easily compare different password storage methods and introduce new implementations without modifying the existing authentication logic.

### 🔑 Password Storage Strategies

| Strategy | Hashing Algorithm | Salt | Pepper |
| --- | --- | --- | --- |
| `NoHash` | None | ❌ | ❌ |
| `MD5Hash` | MD5 | ❌ | ❌ |
| `MD5SaltHash` | MD5 | ✅ | ❌ |
| `MD5SaltPepperHash` | MD5 | ✅ | ✅ |

## 🚦 Running the Project

```bash
# Clone project (alternatively you can download ZIP)
git clone https://github.com/WikWis/login-registration-cli.git
cd login-registration-cli

# Build project
mvn clean package

# Run project
java -jar target/registration-0.0.1.jar
```

## 🎞️ Preview

![](./img/preview.png)