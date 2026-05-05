package c30;

import java.util.List;

/* JADX INFO: compiled from: GlobalInterceptors.java */
/* JADX INFO: loaded from: classes5.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static List<f> f12237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f12238b;

    static synchronized List<f> a() {
        f12238b = true;
        return f12237a;
    }
}
