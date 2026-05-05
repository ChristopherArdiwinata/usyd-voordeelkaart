package j$.time.format;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f40605d;

    public a(z zVar) {
        this.f40605d = zVar;
    }

    @Override // j$.time.format.a0
    public final String b(j$.time.chrono.j jVar, j$.time.temporal.o oVar, long j11, e0 e0Var, Locale locale) {
        return this.f40605d.a(j11, e0Var);
    }

    @Override // j$.time.format.a0
    public final String c(j$.time.temporal.o oVar, long j11, e0 e0Var, Locale locale) {
        return this.f40605d.a(j11, e0Var);
    }

    @Override // j$.time.format.a0
    public final Iterator d(j$.time.chrono.j jVar, j$.time.temporal.o oVar, e0 e0Var, Locale locale) {
        List list = (List) ((HashMap) this.f40605d.f40691b).get(e0Var);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }

    @Override // j$.time.format.a0
    public final Iterator e(j$.time.temporal.o oVar, e0 e0Var, Locale locale) {
        List list = (List) ((HashMap) this.f40605d.f40691b).get(e0Var);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }
}
