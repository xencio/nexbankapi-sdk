# 🚀 见知银企通 Java SDK

[![Java](https://img.shields.io/badge/Java-8%2B-blue.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6%2B-red.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-Apache%202.0-green.svg)](LICENSE)

**⚡让 ERP / 财务软件 5 分钟内接入 5000+ 银行**

[见知银企通（NexBank）](https://www.xencio.com/cn/products/yqt/) 官方 Java 客户端 SDK，用于对接银企通 OpenAPI。

- ⚡ **极速接入** — 封装 HTTP 通信、认证与国密加解密，开箱即用
- 🏦 **广覆盖** — 统一接口对接全国 5000+ 银行及主流第三方支付平台
- 📦 **接口丰富** — 余额、流水、转账、回单、签约等主流资金场景
- 🔒 **安全合规** — HTTPS 传输 + 国密 SM2/SM4 加密，满足金融级要求

---

## 💡 为什么选择银企通 SDK？

| 优势              | 说明                                                                       |
| ----------------- | -------------------------------------------------------------------------- |
| ✅ 极简开发体验   | 数分钟完成首笔接口调用，无需逐行对接银行前置机                             |
| ✅ 统一 API 标准  | 一次接入、多行通用，告别各行接口碎片化                                     |
| ✅ 完善文档与示例 | [API 文档](https://go.nexbankapi.com/docs/) + 仓库内 `examples` 可直接参考 |
| ✅ 官方持续维护   | SDK 随 OpenAPI 同步更新，接口变更及时跟进                                  |

**传统逐行对接 vs 银企通 SDK：**

| 对比项   | 传统逐行对接 | 银企通 SDK       |
| -------- | ------------ | ---------------- |
| 开发周期 | 数月         | 数分钟 ~ 数天    |
| 接口标准 | 各行各异     | 统一 OpenAPI     |
| 维护成本 | 高           | 低               |
| 兼容性   | 差           | 高               |
| 安全性   | 基础         | HTTPS + 国密加密 |

银企通支持云直联、免前置（Token）、对账单机器人等多种接入方式，可与用友、金蝶、SAP、Oracle、泛微等主流 ERP/OA/CRM 系统对接，同时提供 SaaS 与本地化部署两种模式。

👉 了解更多：[银企通产品页](https://www.xencio.com/cn/products/yqt/) · [企业解决方案](https://www.xencio.com/cn/products/yqt/business/)

---

## 联系我们

如需了解银企通产品、商务合作或生产环境开通，欢迎扫码添加银企通销售顾问的企业微信：

<p align="center">
  <img src="contact-qrcode.png" alt="银企通销售顾问企业微信" width="200">
</p>

---

## ⚡ 5 分钟快速体验

**Step 1：注册账号**

访问 [沙盒环境](https://demo.nexbankapi.com/) 注册并创建应用，获取 `appId` 与 `apiKey`。

**Step 2：引入 SDK**

```xml
<dependency>
    <groupId>com.xencio</groupId>
    <artifactId>nextbankapi-sdk-v2</artifactId>
    <version>1.0.0</version>
</dependency>
```

尚未发布至 Maven Central 时，克隆仓库后本地安装：

```bash
mvn clean install -DskipTests
```

**Step 3：初始化客户端**

```java
NextBankApiConfig config = new NextBankApiConfig.Builder()
        .baseUrl("https://demo.nexbankapi.com")  // 上线改为 https://go.nexbankapi.com
        .appId("your-app-id")
        .apiKey("your-api-key")
        .build();

NextBankApiClient client = new NextBankApiClient(config);
```

**Step 4：调用接口（以查询余额为例）**

```java
NextBankCurrentBalanceSearchRequest request = new NextBankCurrentBalanceSearchRequest();
request.setAccountNo("your-account-no");
request.setCurrency("CNY");

NextBankCurrentBalanceSearchResponse response = client.execute(request);
```

🎉 恭喜！您已完成首笔业务接入。更多示例见各模块 `examples` 目录。

---

## 环境要求

| 项       | 要求                                    |
| -------- | --------------------------------------- |
| JDK      | Java 8+                                 |
| 构建工具 | Maven 3.6+                              |
| IDE      | IntelliJ IDEA / Eclipse 等              |
| 网络     | 可访问银企通 API 网关（建议使用 HTTPS） |

### 模块选择

| 模块     | artifactId                 | 说明               |
| -------- | -------------------------- | ------------------ |
| v2       | `nextbankapi-sdk-v2`       | 推荐，覆盖最新接口 |
| v1       | `nextbankapi-sdk-v1`       | 兼容存量 v1 集成   |
| internal | `nextbankapi-sdk-internal` | 本地化 Proxy 透传  |

每个模块包含 `NextBankApiClient`、Request/Response 模型、`examples` 示例，以及国密工具类 `NextBankSmUtil`（v1/v2）。

---

## 📋 支持业务场景

**资金结算**

- 通用转账、跨行支付、跨境支付、代发工资

**信息查询**

- 实时余额、历史余额、银行流水、月结单

**其他能力**

- 电子回单下载、云签约与账户签约、客户与订单管理

具体接口路径和参数见 [API 文档](https://go.nexbankapi.com/docs/)。

---

## 🧪 环境（强烈建议优先使用沙盒）

| 环境         | baseUrl                                                   | 说明                           |
| ------------ | --------------------------------------------------------- | ------------------------------ |
| **沙盒**     | `https://demo.nexbankapi.com`                             | 免费体验 API，不涉及真实资金   |
| **生产**     | `https://go.nexbankapi.com`                               | 正式业务上线                   |
| **本地化**   | 见知提供                                                  | 内网部署，接口路径与 SaaS 相同 |
| **API 文档** | [go.nexbankapi.com/docs](https://go.nexbankapi.com/docs/) | 接口路径、参数及鉴权说明       |

沙盒与生产 API 路径一致，切换环境只需修改 `baseUrl` 及对应凭证。两个环境需分别注册，凭证不可混用。

---

## 🔒 安全机制

- **应用鉴权** — 基于 `appId` / `apiKey` 的身份验证
- **HTTPS 传输** — 全链路加密通信
- **国密加密** — 支持 SM2 / SM4 加解密（`NextBankSmUtil`）
- **敏感数据保护** — 请求签名与响应验签，保障数据完整性

---

## ❓ 常见问题

**如何获取测试账号？**  
访问 [沙盒环境](https://demo.nexbankapi.com/) 注册并创建应用即可，无需真实资金。

**沙盒和生产可以共用凭证吗？**  
不可以，两个环境需要分别注册和创建应用。

**v1 和 v2 怎么选？**  
新项目直接用 v2。已有 v1 代码可以继续用 v1 模块，逐步迁移。

**internal 模块是做什么的？**  
给银企通本地化部署用的，通过内网 Proxy 转发请求，`baseUrl` 由部署方提供。

**其他语言能用吗？**  
可以。银企通是标准 REST API，可直接对接。本仓库目前只维护 Java 版。

---

## 🔗 快速入口

| 资源         | 链接                                                                         |
| ------------ | ---------------------------------------------------------------------------- |
| API 文档     | [go.nexbankapi.com/docs](https://go.nexbankapi.com/docs/)                    |
| 沙盒环境     | [demo.nexbankapi.com](https://demo.nexbankapi.com/)                          |
| 生产环境     | [go.nexbankapi.com](https://go.nexbankapi.com/)                              |
| 银企通产品页 | [xencio.com/cn/products/yqt](https://www.xencio.com/cn/products/yqt/)        |
| 见知官网     | [xencio.com](https://www.xencio.com)                                         |
| GitHub 仓库  | [github.com/xencio/nexbankapi-sdk](https://github.com/xencio/nexbankapi-sdk) |

---

## 贡献

欢迎提交 Issue 和 Pull Request。新增接口时请同步补充 Request、Response 和 Example，PR 中不要包含任何环境凭证。

协议：[Apache License 2.0](LICENSE)

---

<p align="center">
  <strong>🌟 见知银企通 SDK — 您的 ERP / 财务系统对接 5000+ 银行的最佳伙伴</strong><br><br>
  <a href="https://demo.nexbankapi.com/">沙盒体验</a> ·
  <a href="https://go.nexbankapi.com/docs/">API 文档</a> ·
  <a href="https://go.nexbankapi.com/">生产环境</a>
</p>
