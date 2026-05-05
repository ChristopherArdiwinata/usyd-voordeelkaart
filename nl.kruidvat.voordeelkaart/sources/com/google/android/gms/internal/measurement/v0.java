package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class v0 extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f15717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15719d;

    v0() {
    }

    @Override // com.google.android.gms.internal.measurement.b1
    public final b1 a(boolean z11) {
        this.f15717b = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.b1
    public final d1 b() {
        if (this.f15717b == 1 && this.f15716a != null && this.f15718c != 0 && this.f15719d != 0) {
            return new w0(this.f15716a, false, this.f15718c, null, null, this.f15719d, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f15716a == null) {
            sb2.append(" fileOwner");
        }
        if (this.f15717b == 0) {
            sb2.append(" hasDifferentDmaOwner");
        }
        if (this.f15718c == 0) {
            sb2.append(" fileChecks");
        }
        if (this.f15719d == 0) {
            sb2.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.gms.internal.measurement.b1
    final b1 c(int i11) {
        this.f15718c = i11;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.b1
    public final b1 d(int i11) {
        this.f15719d = 1;
        return this;
    }

    public final b1 e(String str) {
        this.f15716a = "";
        return this;
    }
}
