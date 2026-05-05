package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class j8 extends e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ct.u f15451b;

    j8(Context context, ct.u uVar) {
        this.f15450a = context;
        this.f15451b = uVar;
    }

    @Override // com.google.android.gms.internal.measurement.e9
    final Context a() {
        return this.f15450a;
    }

    @Override // com.google.android.gms.internal.measurement.e9
    final ct.u b() {
        return this.f15451b;
    }

    public final boolean equals(Object obj) {
        ct.u uVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof e9) {
            e9 e9Var = (e9) obj;
            if (this.f15450a.equals(e9Var.a()) && ((uVar = this.f15451b) != null ? uVar.equals(e9Var.b()) : e9Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f15450a.hashCode() ^ 1000003;
        ct.u uVar = this.f15451b;
        return (iHashCode * 1000003) ^ (uVar == null ? 0 : uVar.hashCode());
    }

    public final String toString() {
        String string = this.f15450a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f15451b);
        StringBuilder sb2 = new StringBuilder(length + 45 + strValueOf.length() + 1);
        sb2.append("FlagsContext{context=");
        sb2.append(string);
        sb2.append(", hermeticFileOverrides=");
        sb2.append(strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}
