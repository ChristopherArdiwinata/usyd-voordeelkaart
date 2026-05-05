package fu;

import gu.a;

/* JADX INFO: compiled from: RetryManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f30702b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f30703c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gu.a f30701a = new a.C0460a();

    private static int b(int i11) {
        return (i11 == 400 || i11 == 404) ? 1 : 0;
    }

    public boolean a() {
        return this.f30703c <= this.f30701a.a();
    }

    public void c() {
        this.f30702b = 0L;
        this.f30703c = -1L;
    }

    public void d(int i11) {
        this.f30702b++;
        if (b(i11) == 1) {
            this.f30703c = this.f30701a.a() + 86400000;
            return;
        }
        this.f30703c = this.f30701a.a() + Math.min((long) (Math.pow(2.0d, this.f30702b * ((Math.random() * 0.5d) + 1.0d)) * 1000.0d), 14400000L);
    }
}
