# 🔐 LoginRegistrationCLI
Prosta aplikacja w Javie pokazująca różne sposoby przechowywania haseł użytkowników:
* bez hashowania ❌
* hash MD5
* hash MD5 + salt
* hash MD5 + salt + pepper 🔒

## 🧠 Cel projektu
Projekt pokazuje, jak różne techniki zabezpieczania haseł wpływają na bezpieczeństwo aplikacji.
Możesz łatwo porównać:
* jak wygląda zapisane hasło
* czy logowanie działa poprawnie dla każdej strategii
---

## ⚙️ Jak działa aplikacja
1. Użytkownik podaje:
    * nazwę użytkownika
    * hasło
2. Dane są zapisywane **równolegle w 4 wariantach**:
    * bez zabezpieczeń
    * MD5
    * MD5 + salt
    * MD5 + salt + pepper
3. Program wyświetla zapisanych użytkowników
4. Następnie użytkownik próbuje się zalogować
5. Wynik logowania jest pokazany dla każdej metody
---

## 🧩 Architektura
Projekt jest podzielony na kilka warstw:

### 🔑 `services`
* `UserService` — logika rejestracji i logowania
* używa wzorca **Builder**

### 🗄️ `repositories`
* `UserRepository` — przechowywanie użytkowników (in-memory)

### 👤 `user`
* `User` — model użytkownika

Jasne — można to trochę uporządkować i lepiej oddać strukturę + sens projektu. Twoja wersja jest OK, ale jest trochę „płaska”. Poniżej masz czytelniejszą i bardziej „repozytoryjną” wersję 👇

---

### 🔐 `password` — obsługa haszowania

Moduł odpowiedzialny za generowanie i zabezpieczanie haseł użytkowników.
Został zaprojektowany w oparciu o wzorzec **Strategy**, co pozwala łatwo podmieniać algorytmy.

#### 🧩 `hash` — strategie haszowania
Interfejs:
* `HashStrategy` — definiuje sposób haszowania hasła
Implementacje:
* `NoHash` — brak haszowania
* `MD5Hash` — podstawowy hash MD5
* `MD5SaltHash` — MD5 z użyciem *salt*
* `MD5SaltPepperHash` — MD5 z *salt* i *pepper* (najbezpieczniejsza opcja w projekcie)
---

#### 🧂 `salt` — generowanie soli
Interfejs:
* `SaltGenerator` — odpowiada za generowanie wartości *salt*
Implementacje:
* `NoSaltGenerator` — brak soli
* `RandomSaltGenerator` — losowa sól dla każdego użytkownika
---

#### `pepper`
Interfejs:
* `PepperProvider` — dostarcza wartość *pepper*
Implementacje:
* `NoPepperProvider` — brak pieprzu
* `StaticPepperProvider` — stała wartość pieprzu dla aplikacji
---

### 💻 `cli`
* `UserConsoleInput` — pobieranie danych z konsoli
---

## 🧱 Wzorce projektowe
W projekcie wykorzystano:
* **Strategy Pattern** — różne algorytmy hashowania
* **Builder Pattern** — konfiguracja `UserService`
* **Separation of Concerns** — podział na warstwy
---

## ⚠️ Ważne informacje
* MD5 jest **niebezpieczny w realnych aplikacjach**
* projekt ma charakter **edukacyjny**
---