# Operadores Lógicos

Os operadores lógicos representam o recurso que nos permite criar expressões lógicas maiores a partir da junção de duas ou mais expressões. Para isso, aplicamos as operações lógicas **E** (representado por **“&&”**), **OU** (representado por **“||”**) e **NÃO** (represenado por **"!"**).

---

| Operator |      Nome    | Exemplo             |
|----------|--------------|---------------------|
|   `&&`   | Lógico e     |  x < 5 &&  x < 10   |
|   `||`   | Lógico ou    |  x < 5 || x < 4     |
|   `!`    | Lógico não   |  !(x < 5 && x < 10) |

### ✅ **"&&" (E lógico):** retorna verdadeiro se ambas as expressões forem verdadeiras. 

**Exemplos:**
```java
boolean isLoggedIn = true;
boolean isAdmin = false;

System.out.println("Usuário comum: " (isLoggedIn && !isAdmin));
```

### ✅ **"||" (OU lógico):** retorna verdadeiro se pelo menos uma das expressões for verdadeira. 

**Exemplos:**
```java
boolean isLoggedIn = true;
boolean isAdmin = false;

System.out.println("Tem accesso: " + (isLoggedIn || isAdmin));
```

### ✅ **"!" (Não lógico):** inverte o valor lógico da expressão. 

**Exemplos:**
```java
boolean isLoggedIn = true;
boolean isAdmin = false;

System.out.println("Not logged in: " + (!isLoggedIn));
```