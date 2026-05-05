package io.grpc.internal;

import c30.d;
import c30.y;
import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: compiled from: ChannelLoggerImpl.java */
/* JADX INFO: loaded from: classes5.dex */
final class o extends c30.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f39362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r2 f39363b;

    /* JADX INFO: compiled from: ChannelLoggerImpl.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39364a;

        static {
            int[] iArr = new int[d.a.values().length];
            f39364a = iArr;
            try {
                iArr[d.a.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39364a[d.a.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39364a[d.a.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    o(p pVar, r2 r2Var) {
        this.f39362a = (p) ct.o.o(pVar, "tracer");
        this.f39363b = (r2) ct.o.o(r2Var, "time");
    }

    private boolean c(d.a aVar) {
        return aVar != d.a.DEBUG && this.f39362a.c();
    }

    static void d(c30.c0 c0Var, d.a aVar, String str) {
        Level levelF = f(aVar);
        if (p.f39370f.isLoggable(levelF)) {
            p.d(c0Var, levelF, str);
        }
    }

    static void e(c30.c0 c0Var, d.a aVar, String str, Object... objArr) {
        Level levelF = f(aVar);
        if (p.f39370f.isLoggable(levelF)) {
            p.d(c0Var, levelF, MessageFormat.format(str, objArr));
        }
    }

    private static Level f(d.a aVar) {
        int i11 = a.f39364a[aVar.ordinal()];
        return (i11 == 1 || i11 == 2) ? Level.FINE : i11 != 3 ? Level.FINEST : Level.FINER;
    }

    private static y.b g(d.a aVar) {
        int i11 = a.f39364a[aVar.ordinal()];
        return i11 != 1 ? i11 != 2 ? y.b.CT_INFO : y.b.CT_WARNING : y.b.CT_ERROR;
    }

    private void h(d.a aVar, String str) {
        if (aVar == d.a.DEBUG) {
            return;
        }
        this.f39362a.f(new y.a().b(str).c(g(aVar)).e(this.f39363b.a()).a());
    }

    @Override // c30.d
    public void a(d.a aVar, String str) {
        d(this.f39362a.b(), aVar, str);
        if (c(aVar)) {
            h(aVar, str);
        }
    }

    @Override // c30.d
    public void b(d.a aVar, String str, Object... objArr) {
        a(aVar, (c(aVar) || p.f39370f.isLoggable(f(aVar))) ? MessageFormat.format(str, objArr) : null);
    }
}
