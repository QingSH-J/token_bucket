package com.example.token_bucket.bucket;

public class TokenBucket {
    
    private final long capacity; //令牌桶的容量
    private final long rate;     //令牌的生成速率（每秒生成多少个令牌)
    private long tokens;         //当前令牌桶中的令牌数量
    private long lastRefillTimestamp; //上次补充令牌的时间戳

    /**
     * 构造函数
     * @param capacity
     * @param rate
     */
    public TokenBucket(long capacity, long rate){
        this.capacity = capacity;
        this.rate = rate;
        this.tokens = capacity;
        this.lastRefillTimestamp = System.currentTimeMillis();
    }

    /**
     * 尝试获取一个令牌,使用synchronized保证线程安全
     * @return
     */
    public synchronized boolean tryAcquire(){
        refill();
        if(tokens > 0){
            tokens--;
            return true;
        }
        return false;
    }

    public void refill(){
        long now = System.currentTimeMillis();
        long elapsed = now - lastRefillTimestamp;
        long tokensToAdd = (elapsed * rate) / 1000; //计算在elapsed时间内生成的令牌数量
        if(tokensToAdd > 0){
            tokens = Math.min(capacity, tokens + tokensToAdd); //更新令牌数量,不能超过容量
        }
        lastRefillTimestamp = now;
    }
}
