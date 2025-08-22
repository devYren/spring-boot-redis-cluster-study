# Spring Boot Redis 集群学习项目

## 项目简介

这是一个基于 Spring Boot 2.7.11 的 Redis 集群集成学习项目，演示了如何在 Spring Boot 应用中配置和使用 Redis 集群，支持 Jedis 和 Lettuce 两种客户端。

## 技术栈

- **Spring Boot**: 2.7.11
- **Java**: 1.8
- **Redis 客户端**: 
  - Jedis 4.3.1
  - Lettuce 6.2.1.RELEASE
- **连接池**: Apache Commons Pool2
- **API 文档**: Swagger2 2.9.2
- **其他**: Lombok, JUnit, Log4j

## 项目结构

```
src/main/java/com/redisCluster/yren/
├── RedisClusterDemoApplication.java    # 应用启动类
├── config/
│   ├── RedisConfig.java               # Redis 配置类
│   └── SwaggerConfig.java             # Swagger 配置类
├── controller/
│   └── OrderController.java           # 订单控制器
├── service/
│   └── OrderService.java              # 订单服务类
└── demo/
    ├── JedisDemo.java                 # Jedis 客户端演示
    └── LettuceDemo.java               # Lettuce 客户端演示
```

## 功能特性

### 1. Redis 集群配置
- 支持 Redis 集群模式
- 配置了连接池参数优化
- 支持集群拓扑动态感应刷新
- 自定义序列化配置（String + JSON）

### 2. 双客户端支持
- **Lettuce**: 异步非阻塞客户端（默认）
- **Jedis**: 同步阻塞客户端

### 3. RESTful API
- 订单创建接口
- 订单查询接口
- 集成 Swagger2 API 文档

## 配置说明

### Redis 集群配置

```yaml
spring:
  redis:
    password: 111111
    lettuce:
      pool:
        max-active: 8
        max-wait: -1ms
        max-idle: 8
        min-idle: 0
      cluster:
        refresh:
          adaptive: true    # 支持集群拓扑动态感应刷新
          period: 2000     # 定时刷新间隔
    cluster:
      nodes: 192.16.1.101:6381,192.16.1.101:6382,192.16.1.101:6383,192.16.1.101:6384,192.16.1.101:6385,192.16.1.101:6386
      max-redirects: 3    # 获取失败最大重定向次数
```

### 应用配置

```yaml
server:
  port: 7777

spring:
  application:
    name: 192.16.1.101
  swagger2:
    enabled: true
```

## 快速开始

### 1. 环境准备

- JDK 1.8+
- Maven 3.6+
- Redis 集群环境（6个节点）

### 2. Redis 集群搭建

确保 Redis 集群已正确配置并运行在以下节点：
- 192.16.1.101:6381
- 192.16.1.101:6382
- 192.16.1.101:6383
- 192.16.1.101:6384
- 192.16.1.101:6385
- 192.16.1.101:6386

### 3. 启动应用

```bash
# 克隆项目
git clone <repository-url>
cd spring-boot-redis-cluster-study

# 编译打包
mvn clean package

# 运行应用
java -jar target/spring-boot-redis-cluster-study-1.0-SNAPSHOT.jar

# 或者直接运行
mvn spring-boot:run
```

### 4. 访问应用

- 应用地址: http://localhost:7777
- Swagger API 文档: http://localhost:7777/swagger-ui.html

## API 接口

### 订单接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | `/order/add` | 创建新订单 |
| GET | `/order/{id}` | 根据ID查询订单 |

### 使用示例

```bash
# 创建订单
curl -X POST http://localhost:7777/order/add

# 查询订单（假设ID为123）
curl -X GET http://localhost:7777/order/123
```

## 核心代码说明

### Redis 配置类

`RedisConfig.java` 配置了 RedisTemplate 的序列化方式：
- Key 使用 String 序列化
- Value 使用 JSON 序列化
- 避免了默认的 JDK 序列化产生的乱码问题

### 订单服务

`OrderService.java` 演示了基本的 Redis 操作：
- 使用 `redisTemplate.opsForValue().set()` 存储数据
- 使用 `redisTemplate.opsForValue().get()` 获取数据
- 订单号使用 UUID 生成，键使用随机数生成

### 客户端演示

- `JedisDemo.java`: 演示 Jedis 客户端的基本用法
- `LettuceDemo.java`: 演示 Lettuce 客户端的基本用法

## 学习要点

1. **Redis 集群配置**: 了解如何在 Spring Boot 中配置 Redis 集群
2. **连接池优化**: 学习 Lettuce 连接池的参数调优
3. **序列化配置**: 掌握 Redis 数据序列化的最佳实践
4. **客户端选择**: 理解 Jedis 和 Lettuce 的区别和适用场景
5. **集群容错**: 了解 Redis 集群的故障转移和重定向机制

## 注意事项

1. 确保 Redis 集群密码配置正确
2. 检查网络连接和防火墙设置
3. 根据实际环境调整连接池参数
4. 生产环境建议使用配置中心管理 Redis 连接信息

## 作者

- **作者**: ChenYu ren
- **创建日期**: 2024/1/7

## 许可证

本项目仅用于学习目的。