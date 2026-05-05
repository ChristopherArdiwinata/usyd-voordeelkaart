package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends v<Double> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f19888a;

    private i() {
    }

    protected static synchronized i f() {
        try {
            if (f19888a == null) {
                f19888a = new i();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19888a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.NetworkRequestSamplingRate";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_vc_network_request_sampling_rate";
    }

    protected Double d() {
        return Double.valueOf(1.0d);
    }

    protected Double e() {
        return Double.valueOf(d().doubleValue() / 1000.0d);
    }
}
