package om;

import f2.c0;

/* JADX INFO: compiled from: LottieCompositionCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f58283b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0<String, hm.f> f58284a = new c0<>(20);

    g() {
    }

    public static g b() {
        return f58283b;
    }

    public hm.f a(String str) {
        if (str == null) {
            return null;
        }
        return this.f58284a.d(str);
    }

    public void c(String str, hm.f fVar) {
        if (str == null) {
            return;
        }
        this.f58284a.e(str, fVar);
    }
}
