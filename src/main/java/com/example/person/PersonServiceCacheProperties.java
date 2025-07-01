package com.example.person;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "person-service.cache")
public class PersonServiceCacheProperties {

    private long writeBackRate;

    private String writeBackKey;

    public long getWriteBackRate() {
        return writeBackRate;
    }

    public void setWriteBackRate(long writeBackRate) {
        this.writeBackRate = writeBackRate;
    }

    public String getWriteBackKey() {
        return writeBackKey;
    }

    public void setWriteBackKey(String writeBackKey) {
        this.writeBackKey = writeBackKey;
    }

    @Override
    public String toString() {
        return "PersonServiceCacheProperties{" +
                "writeBackRate=" + writeBackRate +
                ", writeBackKey='" + writeBackKey + '\'' +
                '}';
    }
}
