# Middleware

> 👉 *Sau khi đọc xong, bạn phải trả lời được 3 câu:*  
> **(1) Có nên dùng middleware không?**  
> **(2) Nếu dùng, dùng loại nào?**  
> **(3) Dùng tới mức nào là đủ, không over-engineer?**  


# I. Middleware 

> **Middleware tồn tại để giải quyết chi phí phối hợp (coordination cost) giữa nhiều thành phần, không phải để giải quyết business logic.**

👉 Nếu **coordination cost thấp** → **KHÔNG cần middleware**  
👉 Nếu **coordination cost cao** → middleware rẻ hơn

---

# II. 5 dấu hiệu BẮT BUỘC phải nghĩ tới middleware

Nếu **≥ 2 dấu hiệu**, hãy dừng lại và cân nhắc middleware.

---

## 1️⃣ Cross-cutting concern bị lặp

Bạn thấy:

* Auth
* Logging
* Retry
* Rate limit
* Validation

👉 Lặp **ở nhiều service / module**

❌ Copy library sang từng service  
✅ Đưa ra middleware (Gateway, Filter, Mesh)

**Rule:**

> *Concern càng “ngang”, càng nên là middleware.*

---

## 2️⃣ Deploy không còn đồng bộ

Bạn bắt đầu:

* Service A release hôm nay
* Service B release tuần sau
* Không thể upgrade cùng lúc

👉 Library gây **version hell**

❌ Rebuild toàn hệ thống  
✅ Middleware upgrade độc lập

---

## 3️⃣ Nhiều consumer / nhiều team

* Web
* Mobile
* Partner
* Internal service

👉 Không thể tin consumer

❌ Validate trong từng service  
✅ Gateway / Middleware enforce rule

---

## 4️⃣ Failure propagation bắt đầu nguy hiểm

Bạn thấy:

* 1 service chậm → cả hệ thống chậm
* Timeout dây chuyền

👉 In-process library không chặn được

❌ Try-catch vô hạn  
✅ Middleware: circuit breaker, async buffer

---

## 5️⃣ Governance trở thành yêu cầu

Ví dụ:

* Audit
* Security policy
* Quota
* Compliance

👉 Business service **không nên biết mấy thứ này**

---

# III. Middleware KHÔNG phải là gì 

❌ Không phải:

* Business logic
* CRUD service
* Domain rule

❌ Không dùng để:

* “Cho giống microservice”
* “Cho ngầu”

> **Middleware càng ít business knowledge càng tốt**

---

# IV. Bản đồ Middleware – bạn bắt buộc phải biết

## 1️⃣ Request path (Sync)

```
Client
  ↓
API Gateway  ← middleware
  ↓
Business Service
```

Giải quyết:

* Auth
* Rate limit
* Routing
* Versioning

---

## 2️⃣ Message path (Async)

```
Service A
  ↓
Message Broker ← middleware
  ↓
Service B
```

Giải quyết:

* Decouple
* Retry
* Buffer
* Scale async

---

## 3️⃣ Service-to-service

```
Service A → Sidecar → Network → Sidecar → Service B
```

(Service Mesh)

Giải quyết:

* Retry
* Circuit breaker
* Tracing
* mTLS

---

# V. Middleware vs Library – quyết định trong 30 giây

Hỏi đúng **3 câu này**:

### ❓ 1. Có cần deploy độc lập không?

* Có → middleware
* Không → library

---

### ❓ 2. Có nhiều service phải tuân theo cùng rule không?

* Có → middleware
* Không → library

---

### ❓ 3. Failure có lan rộng không?

* Có → middleware
* Không → library

---

# VI. Dùng middleware ĐÚNG CÁCH 

## ❌ Sai lầm 1: Middleware quá thông minh

* Validate nghiệp vụ
* Query DB
* Điều hướng logic

👉 Middleware chỉ nên **ngu + cứng**

---

## ❌ Sai lầm 2: Tách middleware quá sớm

* 2 service
* 1 team
* 1 environment

👉 Library rẻ hơn

---

## ❌ Sai lầm 3: Dùng quá nhiều middleware

* Gateway + Mesh + ESB + Kafka

👉 Debug = ác mộng

---

# VII. Mức độ middleware theo độ lớn hệ thống

### 🟢 Small system

* Filter / Interceptor
* Logging lib
* Auth lib

---

### 🟡 Medium system

* API Gateway
* Central Auth
* Message broker (nếu async)

---

### 🔴 Large system

* Gateway
* Broker
* Service Mesh
* Observability stack

---

# VIII. Áp dụng (Java backend / project cá nhân)

### Audio Streaming Backend:

✅ NÊN:

* Auth filter
* Logging
* Rate limit (optional)

❌ CHƯA NÊN:

* Kafka
* Service Mesh
* ESB

👉 Mục tiêu: **thể hiện tư duy đúng, không phải số lượng tool**

---

# IX. Câu chốt bắt buộc phải nhớ

> **Middleware là quyết định kiến trúc, không phải quyết định kỹ thuật.
> Nếu bạn chưa thấy đau, đừng uống thuốc.**

---


