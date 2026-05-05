package dw;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: classes4.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f24594a;

    private b() {
    }

    public static b b() {
        if (f24594a == null) {
            f24594a = new b();
        }
        return f24594a;
    }

    @Override // dw.a
    public long a() {
        return System.currentTimeMillis();
    }
}
