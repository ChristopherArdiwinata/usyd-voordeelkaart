package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f15607b;

    public q(String str, List list) {
        this.f15606a = str;
        ArrayList arrayList = new ArrayList();
        this.f15607b = arrayList;
        arrayList.addAll(list);
    }

    public final String a() {
        return this.f15606a;
    }

    public final ArrayList b() {
        return this.f15607b;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final String e() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        String str = this.f15606a;
        if (str == null ? qVar.f15606a == null : str.equals(qVar.f15606a)) {
            return this.f15607b.equals(qVar.f15607b);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Boolean f() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Double g() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        String str = this.f15606a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f15607b.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p m(String str, t4 t4Var, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p l() {
        return this;
    }
}
