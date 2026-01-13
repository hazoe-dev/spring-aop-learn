# AOP concepts

## 1️⃣ Concern

**Concern = một trách nhiệm trong hệ thống**

* Business concern
  → xử lý nghiệp vụ
* Cross-cutting concern
  → logging, transaction, security

> ❗ AOP chỉ dành cho **cross-cutting concerns**

---

## 2️⃣ Aspect

**Aspect = module hoá một cross-cutting concern**

Bao gồm:

* Pointcut
* Advice

👉 Aspect ≠ class nghiệp vụ

---

## 3️⃣ Join Point

**Join point = điểm trong luồng thực thi**

Trong Spring AOP:

* Method execution (chủ yếu)

Ví dụ:

* Gọi `UserService.create()`

---

## 4️⃣ Pointcut

**Pointcut = điều kiện chọn join point**

* Không chứa code
* Chỉ nói *ở đâu*

Ví dụ:

```java
execution(* com.app.service.*.*(..))
```

---

## 5️⃣ Advice

**Advice = code chạy tại join point**

### Các loại advice:

| Loại              | Khi nào chạy   |
| ----------------- | -------------- |
| `@Before`         | Trước method   |
| `@After`          | Sau method     |
| `@AfterReturning` | Sau khi return |
| `@AfterThrowing`  | Khi exception  |
| `@Around`         | Bao quanh      |

---

## 6️⃣ Weaving

**Weaving = gắn advice vào join point**

### 3 kiểu:

* Compile-time
* Load-time
* Runtime (Spring dùng)

---

## 7️⃣ Proxy (Spring-specific, rất quan trọng)

Spring AOP hoạt động bằng:

* JDK Dynamic Proxy
* CGLIB Proxy

👉 Không phải bytecode weaving kiểu AspectJ full

---

## 8️⃣ Advice Execution Order

Thứ tự chạy:

* Multiple aspects
* Multiple advices

Dùng:

```java
@Order(1)
```

---

## 9️⃣ Pointcut Designators (Spring hay dùng)

| Designator        | Ý nghĩa             |
| ----------------- | ------------------- |
| `execution`       | Method execution    |
| `within`          | Trong class/package |
| `@annotation`     | Có annotation       |
| `args`            | Kiểu tham số        |
| `this` / `target` | Kiểu proxy / target |

---

## 🔟 AOP Context Objects

Trong `@Around`:

* `ProceedingJoinPoint`
* `Signature`
* `MethodSignature`

---

## 1️⃣1️⃣ Self-invocation (CỰC KỲ QUAN TRỌNG ❗)

```java
this.methodA(); // ❌ AOP không chạy
proxy.methodA(); // ✅
```

👉 Vì proxy bị bypass

---

## 1️⃣2️⃣ AOP vs OOP

* OOP: vertical (class-based)
* AOP: horizontal (cross-cutting)

---

## 1️⃣3️⃣ AOP vs Filter vs Interceptor

|          | Filter     | Interceptor | AOP       |
| -------- | ---------- | ----------- | --------- |
| Level    | Servlet    | Spring MVC  | Method    |
| Scope    | Request    | Controller  | Any bean  |
| Use case | Auth, CORS | MVC         | Tx, Cache |

---

## 1️⃣4️⃣ Typical Use Cases (CHUẨN)

| Concern           | AOP phù hợp |
| ----------------- | ----------- |
| Transaction       | ✅           |
| Logging           | ✅           |
| Security (method) | ✅           |
| Validation        | ⚠️          |
| Business logic    | ❌           |

---

## 1️⃣5️⃣ Anti-patterns (PHẢI TRÁNH)

❌ Aspect chứa business logic  
❌ Aspect query DB  
❌ Aspect quyết định flow  
❌ Aspect quá phức tạp  

---

## 1️⃣6️⃣ Spring AOP vs AspectJ

|            | Spring AOP | AspectJ            |
| ---------- | ---------- | ------------------ |
| Join point | Method     | Field, constructor |
| Weaving    | Runtime    | Compile-time       |
| Complexity | Thấp       | Cao                |

---

## 1️⃣7️⃣ AOP & Middleware (liên hệ)

* AOP = middleware **in-process**
* Middleware = AOP **out-of-process**

---

## 1️⃣8️⃣ Mental Model (rất nên nhớ)

> **Join point = WHEN**  
> **Pointcut = WHERE**  
> **Advice = WHAT**  
> **Aspect = PACKAGE**

---

## 1️⃣9️⃣ Summary

> *AOP modularizes cross-cutting concerns by intercepting method executions and applying reusable logic via aspects, pointcuts, and advices, allowing business code to remain clean and focused.*

---

## 2️⃣0️⃣ Checklist trước khi dùng AOP

✔ Logic có cross-cutting không?
✔ Không phải business?
✔ Không cần state phức tạp?
✔ Không query DB?

Nếu **4 yes** → dùng AOP

---


References:
- https://docs.spring.io/spring-framework/reference/core/aop/introduction-defn.html