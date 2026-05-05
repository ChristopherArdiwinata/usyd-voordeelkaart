package com.google.android.gms.internal.measurement;

import com.adyen.checkout.components.core.Address;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class w0 extends d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15739e;

    /* synthetic */ w0(String str, boolean z11, int i11, t0 t0Var, u0 u0Var, int i12, byte[] bArr) {
        this.f15737c = str;
        this.f15738d = i11;
        this.f15739e = i12;
    }

    @Override // com.google.android.gms.internal.measurement.d1
    public final String a() {
        return this.f15737c;
    }

    @Override // com.google.android.gms.internal.measurement.d1
    public final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.d1
    public final t0 c() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.d1
    public final u0 d() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.d1
    public final int e() {
        return this.f15738d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d1) {
            d1 d1Var = (d1) obj;
            if (this.f15737c.equals(d1Var.a())) {
                d1Var.b();
                int i11 = this.f15738d;
                int iE = d1Var.e();
                if (i11 == 0) {
                    throw null;
                }
                if (i11 == iE) {
                    d1Var.c();
                    d1Var.d();
                    int i12 = this.f15739e;
                    int iF = d1Var.f();
                    if (i12 == 0) {
                        throw null;
                    }
                    if (iF == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.d1
    public final int f() {
        return this.f15739e;
    }

    public final int hashCode() {
        int iHashCode = this.f15737c.hashCode() ^ 1000003;
        int i11 = this.f15738d;
        if (i11 == 0) {
            throw null;
        }
        int i12 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i11;
        if (this.f15739e != 0) {
            return (i12 * 583896283) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        int i11 = this.f15738d;
        String str = Address.ADDRESS_NULL_PLACEHOLDER;
        String str2 = i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? Address.ADDRESS_NULL_PLACEHOLDER : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS";
        if (this.f15739e == 1) {
            str = "READ_AND_WRITE";
        }
        String str3 = this.f15737c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 73 + str2.length() + 91 + str.length() + 1);
        sb2.append("FileComplianceOptions{fileOwner=");
        sb2.append(str3);
        sb2.append(", hasDifferentDmaOwner=false, fileChecks=");
        sb2.append(str2);
        sb2.append(", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=");
        sb2.append(str);
        sb2.append("}");
        return sb2.toString();
    }
}
