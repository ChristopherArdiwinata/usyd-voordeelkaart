package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends v<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static m f19892a;

    private m() {
    }

    public static synchronized m e() {
        try {
            if (f19892a == null) {
                f19892a = new m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19892a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
    }

    @Override // com.google.firebase.perf.config.v
    protected String b() {
        return "sessions_cpu_capture_frequency_bg_ms";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_session_gauge_cpu_capture_frequency_bg_ms";
    }

    protected Long d() {
        return 0L;
    }
}
