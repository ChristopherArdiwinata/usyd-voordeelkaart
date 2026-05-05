package y0;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import i1.d2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import u0.z4;

/* JADX INFO: compiled from: ForceCloseCaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CaptureSessionOnClosedNotCalledQuirk f88522a;

    /* JADX INFO: compiled from: ForceCloseCaptureSession.java */
    @FunctionalInterface
    public interface a {
        void a(z4 z4Var);
    }

    public h(d2 d2Var) {
        this.f88522a = (CaptureSessionOnClosedNotCalledQuirk) d2Var.b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    private void a(Set<z4> set) {
        for (z4 z4Var : set) {
            z4Var.d().s(z4Var);
        }
    }

    private void b(Set<z4> set) {
        for (z4 z4Var : set) {
            z4Var.d().t(z4Var);
        }
    }

    public void c(z4 z4Var, List<z4> list, List<z4> list2, a aVar) {
        z4 next;
        z4 next2;
        if (d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<z4> it = list.iterator();
            while (it.hasNext() && (next2 = it.next()) != z4Var) {
                linkedHashSet.add(next2);
            }
            b(linkedHashSet);
        }
        aVar.a(z4Var);
        if (d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<z4> it2 = list2.iterator();
            while (it2.hasNext() && (next = it2.next()) != z4Var) {
                linkedHashSet2.add(next);
            }
            a(linkedHashSet2);
        }
    }

    public boolean d() {
        return this.f88522a != null;
    }
}
