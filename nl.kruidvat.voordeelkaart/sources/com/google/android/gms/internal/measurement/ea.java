package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
class ea extends da {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final byte[] f15343c;

    ea(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f15343c = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.fa
    public byte a(int i11) {
        return this.f15343c[i11];
    }

    @Override // com.google.android.gms.internal.measurement.fa
    byte b(int i11) {
        return this.f15343c[i11];
    }

    @Override // com.google.android.gms.internal.measurement.fa
    public int c() {
        return this.f15343c.length;
    }

    @Override // com.google.android.gms.internal.measurement.fa
    public final fa d(int i11, int i12) {
        int iJ = fa.j(0, i12, c());
        return iJ == 0 ? fa.f15368b : new aa(this.f15343c, 0, iJ);
    }

    @Override // com.google.android.gms.internal.measurement.fa
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fa) || c() != ((fa) obj).c()) {
            return false;
        }
        if (c() == 0) {
            return true;
        }
        if (!(obj instanceof ea)) {
            return obj.equals(this);
        }
        ea eaVar = (ea) obj;
        int i11 = i();
        int i12 = eaVar.i();
        if (i11 != 0 && i12 != 0 && i11 != i12) {
            return false;
        }
        int iC = c();
        if (iC > eaVar.c()) {
            int iC2 = c();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iC).length() + 18 + String.valueOf(iC2).length());
            sb2.append("Length too large: ");
            sb2.append(iC);
            sb2.append(iC2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (iC > eaVar.c()) {
            int iC3 = eaVar.c();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iC).length() + 27 + String.valueOf(iC3).length());
            sb3.append("Ran off end of other: 0, ");
            sb3.append(iC);
            sb3.append(", ");
            sb3.append(iC3);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.f15343c;
        byte[] bArr2 = eaVar.f15343c;
        eaVar.l();
        int i13 = 0;
        int i14 = 0;
        while (i13 < iC) {
            if (bArr[i13] != bArr2[i14]) {
                return false;
            }
            i13++;
            i14++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.fa
    final void f(w9 w9Var) throws IOException {
        ((ia) w9Var).H(this.f15343c, 0, c());
    }

    @Override // com.google.android.gms.internal.measurement.fa
    protected final int g(int i11, int i12, int i13) {
        return nb.c(i11, this.f15343c, 0, i13);
    }

    protected int l() {
        return 0;
    }
}
