# Secure Note - 資安期末專案

這是一個具備前後端安全設計的筆記本應用程式，展示了常見的資安弱點防禦機制。

## 專案概述
* **功能**：使用者註冊/登入、新增筆記 (防XSS)、讀取筆記、管理員後台 (RBAC)。
* **架構**：Spring Boot 3 + Spring Security + H2 Database + Thymeleaf。
* **部署/運行**：使用 Maven 建置，直接執行 `SecureNoteApplication` 即可啟動。

## 安全設計說明

### 後端安全設計 (5項)
1.  **密碼雜湊**：使用 BCryptPasswordEncoder 加密密碼。
2.  **SQL Injection 防護**：使用 Spring Data JPA (Hibernate) 參數化查詢。
3.  **身份驗證**：實作 Spring Security 登入機制與 Session 管理。
4.  **輸入驗證**：後端使用 `@Valid` 與 `@NotBlank` 防止異常資料寫入，並回傳錯誤訊息。
5.  **權限存取控制 (RBAC)**：區分 `ROLE_USER` 與 `ROLE_ADMIN`，限制 `/admin` 路徑僅供管理員存取。

### 前端安全設計 (3項)
1.  **XSS 防護**：使用 Thymeleaf `th:text` 進行 Output Encoding。
2.  **輸入限制**：HTML 設定 `maxlength="50"` 與 `required`。
3.  **停用自動完成**：表單設定 `autocomplete="off"` 防止瀏覽器快取。

## 測試環境
* **Java 版本**: JDK 24 (OpenJ9 / HotSpot)
* **資料庫**: H2 In-Memory Database
    * Console: `http://localhost:8081/h2-console`
    * JDBC URL: `jdbc:h2:mem:testdb`
* **測試帳號**:
    * 一般使用者: `user` / `123456`
    * 管理員: `admin` / `123456`