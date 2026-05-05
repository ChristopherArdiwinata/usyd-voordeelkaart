package rw;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: GlobalLibraryVersionRegistrar.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f66350b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<f> f66351a = new HashSet();

    d() {
    }

    public static d a() {
        d dVar;
        d dVar2 = f66350b;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (d.class) {
            try {
                dVar = f66350b;
                if (dVar == null) {
                    dVar = new d();
                    f66350b = dVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVar;
    }

    Set<f> b() {
        Set<f> setUnmodifiableSet;
        synchronized (this.f66351a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f66351a);
        }
        return setUnmodifiableSet;
    }
}
