package com.cyberfend.cyfsecurity;

/* JADX INFO: loaded from: classes3.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CircleProgressBar f14772a;

    d(CircleProgressBar circleProgressBar) {
        this.f14772a = circleProgressBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f14772a.f14725j < 9) {
            CircleProgressBar.b(this.f14772a);
            CircleProgressBar.c(this.f14772a);
            this.f14772a.postInvalidate();
            this.f14772a.f14726k.postDelayed(this.f14772a.f14727l, 100L);
        }
    }
}
