package com.anter.anter.config.audit;
public class AuditContextHolder {
    private static final ThreadLocal<String> reasonHolder = new InheritableThreadLocal<>();
    private static final ThreadLocal<Long> idHolder = new InheritableThreadLocal<>();
    private static final ThreadLocal<String> ipHolder = new InheritableThreadLocal<>();
    private static final ThreadLocal<String> deviceHolder = new InheritableThreadLocal<>();
    private static final ThreadLocal<String> correlationIdHolder = new InheritableThreadLocal<>();

    public static void setIpAddress(String ip) { ipHolder.set(ip); }
    public static void setDeviceInfo(String device) { deviceHolder.set(device); }
    public static void setCorrelationId(String id) { correlationIdHolder.set(id); }

    public static void setId(Long id) { idHolder.set(id); }
    public static Long getid() { return idHolder.get(); }
    public static String getIpAddress() { return ipHolder.get(); }
    public static String getDeviceInfo() { return deviceHolder.get(); }
    public static String getCorrelationId() { return correlationIdHolder.get(); }

    public static void clear() {
        reasonHolder.remove();
        ipHolder.remove();
        deviceHolder.remove();
        correlationIdHolder.remove();
    }
}