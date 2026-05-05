package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15376a;

    public g(Boolean bool) {
        this.f15376a = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final String e() {
        return Boolean.toString(this.f15376a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f15376a == ((g) obj).f15376a;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Boolean f() {
        return Boolean.valueOf(this.f15376a);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Double g() {
        return Double.valueOf(true != this.f15376a ? 0.0d : 1.0d);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f15376a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p l() {
        return new g(Boolean.valueOf(this.f15376a));
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p m(String str, t4 t4Var, List list) {
        if ("toString".equals(str)) {
            return new t(Boolean.toString(this.f15376a));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.f15376a), str));
    }

    public final String toString() {
        return String.valueOf(this.f15376a);
    }
}
