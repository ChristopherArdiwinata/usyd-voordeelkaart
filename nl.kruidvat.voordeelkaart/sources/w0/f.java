package w0;

import android.hardware.camera2.params.DynamicRangeProfiles;
import b1.f0;
import b1.y0;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import w0.e;

/* JADX INFO: compiled from: DynamicRangesCompatApi33Impl.java */
/* JADX INFO: loaded from: classes.dex */
class f implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DynamicRangeProfiles f82138a;

    f(Object obj) {
        this.f82138a = (DynamicRangeProfiles) obj;
    }

    private Long d(f0 f0Var) {
        return c.a(f0Var, this.f82138a);
    }

    private static Set<f0> e(Set<Long> set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator<Long> it = set.iterator();
        while (it.hasNext()) {
            f0 f0VarF = f(it.next().longValue());
            if (f0VarF != null) {
                hashSet.add(f0VarF);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static f0 f(long j11) {
        f0 f0VarB = c.b(j11);
        if (f0VarB == null) {
            y0.l("DynamicRangesCompatApi33Impl", "Dynamic range profile cannot be converted to a DynamicRange object: " + j11);
        }
        return f0VarB;
    }

    @Override // w0.e.a
    public DynamicRangeProfiles a() {
        return this.f82138a;
    }

    @Override // w0.e.a
    public Set<f0> b() {
        return e(this.f82138a.getSupportedProfiles());
    }

    @Override // w0.e.a
    public Set<f0> c(f0 f0Var) {
        Long lD = d(f0Var);
        n7.g.b(lD != null, "DynamicRange is not supported: " + f0Var);
        return e(this.f82138a.getProfileCaptureRequestConstraints(lD.longValue()));
    }
}
