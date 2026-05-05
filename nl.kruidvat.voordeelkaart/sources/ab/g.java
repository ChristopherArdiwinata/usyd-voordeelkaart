package ab;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import sa.e1;

/* JADX INFO: compiled from: EnqueueRunnable.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1343a = ra.w.i("EnqueueRunnable");

    public static boolean a(sa.e0 e0Var) {
        e1 e1VarH = e0Var.h();
        WorkDatabase workDatabaseU = e1VarH.u();
        workDatabaseU.h();
        try {
            h.a(workDatabaseU, e1VarH.n(), e0Var);
            boolean zE = e(e0Var);
            workDatabaseU.P();
            return zE;
        } finally {
            workDatabaseU.p();
        }
    }

    public static void b(sa.e0 e0Var) {
        if (!e0Var.i()) {
            if (a(e0Var)) {
                f(e0Var);
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + e0Var + ")");
        }
    }

    private static boolean c(sa.e0 e0Var) {
        boolean zD = d(e0Var.h(), e0Var.g(), (String[]) sa.e0.m(e0Var).toArray(new String[0]), e0Var.e(), e0Var.c());
        e0Var.l();
        return zD;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean d(sa.e1 r18, java.util.List<? extends ra.q0> r19, java.lang.String[] r20, java.lang.String r21, ra.j r22) {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.g.d(sa.e1, java.util.List, java.lang.String[], java.lang.String, ra.j):boolean");
    }

    private static boolean e(sa.e0 e0Var) {
        List<sa.e0> listF = e0Var.f();
        boolean zE = false;
        if (listF != null) {
            for (sa.e0 e0Var2 : listF) {
                if (e0Var2.k()) {
                    ra.w.e().k(f1343a, "Already enqueued work ids (" + TextUtils.join(", ", e0Var2.d()) + ")");
                } else {
                    zE |= e(e0Var2);
                }
            }
        }
        return c(e0Var) | zE;
    }

    public static void f(sa.e0 e0Var) {
        e1 e1VarH = e0Var.h();
        androidx.work.impl.a.f(e1VarH.n(), e1VarH.u(), e1VarH.s());
    }
}
