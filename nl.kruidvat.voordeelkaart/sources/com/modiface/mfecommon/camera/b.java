package com.modiface.mfecommon.camera;

/* JADX INFO: loaded from: classes4.dex */
public enum b {
    ROTATE0_NOFLIP(0, false, 0),
    ROTATE0_FLIP(1, false, 0),
    ROTATE90_NOFLIP(2, true, 90),
    ROTATE90_FLIP(3, true, 90),
    ROTATE180_NOFLIP(4, false, 180),
    ROTATE180_FLIP(5, false, 180),
    ROTATE270_NOFLIP(6, true, 270),
    ROTATE270_FLIP(7, true, 270);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f20633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20634c;

    b(int i11, boolean z11, int i12) {
        this.f20632a = i11;
        this.f20633b = z11;
        this.f20634c = i12;
    }

    public int b() {
        return this.f20632a;
    }

    public int c() {
        return this.f20634c;
    }

    public boolean d() {
        return this.f20633b;
    }
}
