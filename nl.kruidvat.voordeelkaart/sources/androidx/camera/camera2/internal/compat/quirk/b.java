package androidx.camera.camera2.internal.compat.quirk;

import androidx.core.util.Consumer;
import b1.y0;
import i1.a2;
import i1.b2;
import i1.d2;
import i1.z1;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d2 f3819a;

    static {
        b2.b().c(k1.a.a(), new Consumer() { // from class: x0.c
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                androidx.camera.camera2.internal.compat.quirk.b.a((a2) obj);
            }
        });
    }

    public static /* synthetic */ void a(a2 a2Var) {
        f3819a = new d2(c.a(a2Var));
        y0.a("DeviceQuirks", "camera2 DeviceQuirks = " + d2.d(f3819a));
    }

    public static <T extends z1> T b(Class<T> cls) {
        return (T) f3819a.b(cls);
    }

    public static d2 c() {
        return f3819a;
    }
}
