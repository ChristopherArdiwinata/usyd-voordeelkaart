package t50;

import kotlin.jvm.internal.s;
import t50.c;

/* JADX INFO: compiled from: SpecialNames.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f71109a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f71110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f71111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f71112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f71113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f71114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f71115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f71116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f71117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f71118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f71119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f71120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f f71121m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final f f71122n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f71123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f71124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final f f71125q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final f f71126r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final f f71127s;

    static {
        f fVarL = f.l("<no name provided>");
        s.h(fVarL, "special(...)");
        f71110b = fVarL;
        f fVarL2 = f.l("<root package>");
        s.h(fVarL2, "special(...)");
        f71111c = fVarL2;
        f fVarI = f.i("Companion");
        s.h(fVarI, "identifier(...)");
        f71112d = fVarI;
        f fVarI2 = f.i("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        s.h(fVarI2, "identifier(...)");
        f71113e = fVarI2;
        f fVarL3 = f.l("<anonymous>");
        s.h(fVarL3, "special(...)");
        f71114f = fVarL3;
        c.a aVar = c.f71092c;
        f fVarL4 = f.l("<anonymous>");
        s.h(fVarL4, "special(...)");
        f71115g = aVar.a(fVarL4);
        f fVarL5 = f.l("<unary>");
        s.h(fVarL5, "special(...)");
        f71116h = fVarL5;
        f fVarL6 = f.l("<this>");
        s.h(fVarL6, "special(...)");
        f71117i = fVarL6;
        f fVarL7 = f.l("<init>");
        s.h(fVarL7, "special(...)");
        f71118j = fVarL7;
        f fVarL8 = f.l("<when-subject>");
        s.h(fVarL8, "special(...)");
        f71119k = fVarL8;
        f fVarL9 = f.l("<iterator>");
        s.h(fVarL9, "special(...)");
        f71120l = fVarL9;
        f fVarL10 = f.l("<destruct>");
        s.h(fVarL10, "special(...)");
        f71121m = fVarL10;
        f fVarL11 = f.l("<local>");
        s.h(fVarL11, "special(...)");
        f71122n = fVarL11;
        f fVarL12 = f.l("<unused var>");
        s.h(fVarL12, "special(...)");
        f71123o = fVarL12;
        f fVarL13 = f.l("<set-?>");
        s.h(fVarL13, "special(...)");
        f71124p = fVarL13;
        f fVarL14 = f.l("<array>");
        s.h(fVarL14, "special(...)");
        f71125q = fVarL14;
        f fVarL15 = f.l("<receiver>");
        s.h(fVarL15, "special(...)");
        f71126r = fVarL15;
        f fVarL16 = f.l("<get-entries>");
        s.h(fVarL16, "special(...)");
        f71127s = fVarL16;
    }

    private h() {
    }

    public static final f b(f fVar) {
        return (fVar == null || fVar.j()) ? f71113e : fVar;
    }

    public final boolean a(f name) {
        s.i(name, "name");
        String strB = name.b();
        s.h(strB, "asString(...)");
        return strB.length() > 0 && !name.j();
    }
}
