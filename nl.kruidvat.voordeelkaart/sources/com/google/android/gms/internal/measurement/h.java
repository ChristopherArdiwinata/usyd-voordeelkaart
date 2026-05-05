package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f15394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15395b;

    public h(String str) {
        this.f15394a = p.f15590w;
        this.f15395b = str;
    }

    public final p a() {
        return this.f15394a;
    }

    public final String b() {
        return this.f15395b;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final String e() {
        throw new IllegalStateException("Control is not a String");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f15395b.equals(hVar.f15395b) && this.f15394a.equals(hVar.f15394a);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Boolean f() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Double g() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return (this.f15395b.hashCode() * 31) + this.f15394a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p l() {
        return new h(this.f15395b, this.f15394a.l());
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p m(String str, t4 t4Var, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public h(String str, p pVar) {
        this.f15394a = pVar;
        this.f15395b = str;
    }
}
