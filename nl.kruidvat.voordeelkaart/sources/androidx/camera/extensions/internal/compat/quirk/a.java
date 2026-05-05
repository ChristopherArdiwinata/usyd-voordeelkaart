package androidx.camera.extensions.internal.compat.quirk;

import androidx.core.util.Consumer;
import b1.y0;
import i1.a2;
import i1.b2;
import i1.d2;
import i1.z1;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d2 f4148a;

    static {
        b2.b().c(k1.a.a(), new Consumer() { // from class: x1.a
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                androidx.camera.extensions.internal.compat.quirk.a.a((a2) obj);
            }
        });
    }

    public static /* synthetic */ void a(a2 a2Var) {
        f4148a = new d2(b.a(a2Var));
        y0.a("DeviceQuirks", "extensions DeviceQuirks = " + d2.d(f4148a));
    }

    public static <T extends z1> T b(Class<T> cls) {
        return (T) f4148a.b(cls);
    }
}
