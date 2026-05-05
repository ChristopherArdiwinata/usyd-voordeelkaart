package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class na {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15559b;

    na(Object obj, int i11) {
        this.f15558a = obj;
        this.f15559b = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof na)) {
            return false;
        }
        na naVar = (na) obj;
        return this.f15558a == naVar.f15558a && this.f15559b == naVar.f15559b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f15558a) * 65535) + this.f15559b;
    }
}
