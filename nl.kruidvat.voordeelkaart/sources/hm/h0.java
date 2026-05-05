package hm;

import java.util.Arrays;

/* JADX INFO: compiled from: LottieResult.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h0<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f35466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f35467b;

    public h0(V v11) {
        this.f35466a = v11;
        this.f35467b = null;
    }

    public Throwable a() {
        return this.f35467b;
    }

    public V b() {
        return this.f35466a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (b() != null && b().equals(h0Var.b())) {
            return true;
        }
        if (a() == null || h0Var.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public h0(Throwable th2) {
        this.f35467b = th2;
        this.f35466a = null;
    }
}
