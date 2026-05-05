package i1;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: compiled from: ConvergenceUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<r> f35991a = Collections.unmodifiableSet(EnumSet.of(r.PASSIVE_FOCUSED, r.PASSIVE_NOT_FOCUSED, r.LOCKED_FOCUSED, r.LOCKED_NOT_FOCUSED));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<t> f35992b = Collections.unmodifiableSet(EnumSet.of(t.CONVERGED, t.UNKNOWN));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<p> f35993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<p> f35994d;

    static {
        p pVar = p.CONVERGED;
        p pVar2 = p.FLASH_REQUIRED;
        p pVar3 = p.UNKNOWN;
        Set<p> setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(pVar, pVar2, pVar3));
        f35993c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(pVar2);
        enumSetCopyOf.remove(pVar3);
        f35994d = Collections.unmodifiableSet(enumSetCopyOf);
    }

    public static boolean a(v vVar, boolean z11) {
        boolean z12 = vVar.j() == q.OFF || f35991a.contains(vVar.h());
        boolean z13 = vVar.g() == o.OFF;
        boolean z14 = !z11 ? !(z13 || f35993c.contains(vVar.k())) : !(z13 || f35994d.contains(vVar.k()));
        boolean z15 = vVar.e() == s.OFF || f35992b.contains(vVar.i());
        b1.y0.a("ConvergenceUtils", "checkCaptureResult, AE=" + vVar.k() + " AF =" + vVar.h() + " AWB=" + vVar.i());
        return z12 && z14 && z15;
    }
}
