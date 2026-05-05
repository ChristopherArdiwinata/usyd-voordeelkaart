package q40;

import k60.e1;
import k60.p2;
import k60.t0;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.z;
import m40.p;
import p40.h0;
import y50.y;

/* JADX INFO: compiled from: annotationUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t50.f f62441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t50.f f62442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t50.f f62443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t50.f f62444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final t50.f f62445e;

    static {
        t50.f fVarI = t50.f.i("message");
        s.h(fVarI, "identifier(...)");
        f62441a = fVarI;
        t50.f fVarI2 = t50.f.i("replaceWith");
        s.h(fVarI2, "identifier(...)");
        f62442b = fVarI2;
        t50.f fVarI3 = t50.f.i("level");
        s.h(fVarI3, "identifier(...)");
        f62443c = fVarI3;
        t50.f fVarI4 = t50.f.i("expression");
        s.h(fVarI4, "identifier(...)");
        f62444d = fVarI4;
        t50.f fVarI5 = t50.f.i("imports");
        s.h(fVarI5, "identifier(...)");
        f62445e = fVarI5;
    }

    public static final c b(m40.j jVar, String message, String replaceWith, String level, boolean z11) {
        s.i(jVar, "<this>");
        s.i(message, "message");
        s.i(replaceWith, "replaceWith");
        s.i(level, "level");
        l lVar = new l(jVar, p.a.B, r0.l(z.a(f62444d, new y(replaceWith)), z.a(f62445e, new y50.b(u.n(), new f(jVar)))), false, 8, null);
        t50.c cVar = p.a.f49307y;
        l30.s sVarA = z.a(f62441a, new y(message));
        l30.s sVarA2 = z.a(f62442b, new y50.a(lVar));
        t50.f fVar = f62443c;
        t50.b bVarC = t50.b.f71088d.c(p.a.A);
        t50.f fVarI = t50.f.i(level);
        s.h(fVarI, "identifier(...)");
        return new l(jVar, cVar, r0.l(sVarA, sVarA2, z.a(fVar, new y50.k(bVarC, fVarI))), z11);
    }

    public static /* synthetic */ c c(m40.j jVar, String str, String str2, String str3, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        if ((i11 & 4) != 0) {
            str3 = "WARNING";
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        return b(jVar, str, str2, str3, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 d(m40.j jVar, h0 module) {
        s.i(module, "module");
        e1 e1VarM = module.f().m(p2.INVARIANT, jVar.X());
        s.h(e1VarM, "getArrayType(...)");
        return e1VarM;
    }
}
