package a;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionEvent f230a;

    /* JADX INFO: Incorrect field signature: Lint; */
    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f231b;

    /* JADX INFO: Incorrect field signature: LImv/SbB; */
    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f232c;

    l0(MotionEvent motionEvent, int i11, int i12) {
        this.f230a = motionEvent;
        this.f231b = i12;
        this.f232c = i11;
    }

    public MotionEvent a() {
        return this.f230a;
    }

    public int b() {
        return this.f231b;
    }

    public int c() {
        return this.f232c;
    }
}
