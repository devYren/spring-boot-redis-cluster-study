package com.redisCluster.yren.demo;

import lombok.extern.slf4j.Slf4j;
import redis.clients.jedis.Jedis;

/**
 * @author ChenYu ren
 * @date 2024/1/7
 */

@Slf4j
public class JedisDemo {
    public static void main(String[] args)
    {
        Jedis jedis = new Jedis("192.16.1.101",6381);

        jedis.auth("111111");

        log.info("redis conn status:{}","连接成功");
        log.info("redis ping retvalue:{}",jedis.ping());

        jedis.set("k1","jedis");
        log.info("k1 value:{}",jedis.get("k1"));
    }
}
