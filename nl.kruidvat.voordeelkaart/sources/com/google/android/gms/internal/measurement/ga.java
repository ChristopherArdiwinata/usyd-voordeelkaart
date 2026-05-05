package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ga extends ha {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15385d;

    /* synthetic */ ga(byte[] bArr, int i11, int i12, boolean z11, byte[] bArr2) {
        super(null);
        this.f15385d = Integer.MAX_VALUE;
        this.f15383b = 0;
    }

    public final int c(int i11) throws zzmr {
        int i12 = this.f15385d;
        this.f15385d = 0;
        int i13 = this.f15383b + this.f15384c;
        this.f15383b = i13;
        if (i13 <= 0) {
            this.f15384c = 0;
            return i12;
        }
        this.f15384c = i13;
        this.f15383b = 0;
        return i12;
    }
}
