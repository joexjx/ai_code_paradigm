package com.example.app.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.python")
public class PythonBridgeProperties {
    private String executable = "python";
    private String bridgeRunner = "python/bridge_daemon.py";
    private String scriptsDir = "python/scripts";
    private long timeoutSeconds = 30;

    public String getExecutable() {
        return executable;
    }

    public void setExecutable(String executable) {
        this.executable = executable;
    }

    public String getBridgeRunner() {
        return bridgeRunner;
    }

    public void setBridgeRunner(String bridgeRunner) {
        this.bridgeRunner = bridgeRunner;
    }

    public String getScriptsDir() {
        return scriptsDir;
    }

    public void setScriptsDir(String scriptsDir) {
        this.scriptsDir = scriptsDir;
    }

    public long getTimeoutSeconds() {
        return timeoutSeconds;
    }

    public void setTimeoutSeconds(long timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
    }
}
