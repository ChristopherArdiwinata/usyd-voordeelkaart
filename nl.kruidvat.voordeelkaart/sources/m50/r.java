package m50;

import i60.t0;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import p40.h1;

/* JADX INFO: compiled from: JvmPackagePartSource.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements i60.s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b60.d f49423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b60.d f49424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b60.d f49425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g60.y<q50.c> f49426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t0 f49427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i60.r f49428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x f49429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f49430i;

    public r(b60.d className, b60.d dVar, b60.d dVar2, o50.m packageProto, q50.d nameResolver, g60.y<q50.c> yVar, t0 preReleaseInfo, i60.r abiStability, x xVar) {
        String string;
        kotlin.jvm.internal.s.i(className, "className");
        kotlin.jvm.internal.s.i(packageProto, "packageProto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(preReleaseInfo, "preReleaseInfo");
        kotlin.jvm.internal.s.i(abiStability, "abiStability");
        this.f49423b = className;
        this.f49424c = dVar;
        this.f49425d = dVar2;
        this.f49426e = yVar;
        this.f49427f = preReleaseInfo;
        this.f49428g = abiStability;
        this.f49429h = xVar;
        h.f<o50.m, Integer> packageModuleName = r50.a.f64514m;
        kotlin.jvm.internal.s.h(packageModuleName, "packageModuleName");
        Integer num = (Integer) q50.f.a(packageProto, packageModuleName);
        this.f49430i = (num == null || (string = nameResolver.getString(num.intValue())) == null) ? "main" : string;
    }

    @Override // i60.s
    public String a() {
        return "Class '" + d().a().a() + '\'';
    }

    @Override // p40.g1
    public h1 b() {
        h1 NO_SOURCE_FILE = h1.f60916a;
        kotlin.jvm.internal.s.h(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public final t50.b d() {
        t50.c cVarG = e().g();
        kotlin.jvm.internal.s.h(cVarG, "getPackageFqName(...)");
        return new t50.b(cVarG, h());
    }

    public b60.d e() {
        return this.f49423b;
    }

    public b60.d f() {
        return this.f49424c;
    }

    public final x g() {
        return this.f49429h;
    }

    public final t50.f h() {
        String strF = e().f();
        kotlin.jvm.internal.s.h(strF, "getInternalName(...)");
        t50.f fVarI = t50.f.i(x60.r.c1(strF, '/', null, 2, null));
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        return fVarI;
    }

    public String toString() {
        return r.class.getSimpleName() + ": " + e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(x kotlinClass, o50.m packageProto, q50.d nameResolver, g60.y<q50.c> yVar, boolean z11, i60.r abiStability) {
        b60.d dVarD;
        kotlin.jvm.internal.s.i(kotlinClass, "kotlinClass");
        kotlin.jvm.internal.s.i(packageProto, "packageProto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(abiStability, "abiStability");
        b60.d dVarB = b60.d.b(kotlinClass.a());
        kotlin.jvm.internal.s.h(dVarB, "byClassId(...)");
        String strE = kotlinClass.e().e();
        if (strE != null) {
            dVarD = strE.length() > 0 ? b60.d.d(strE) : null;
        } else {
            dVarD = null;
        }
        this(dVarB, dVarD, null, packageProto, nameResolver, yVar, new t0(z11, null, 2, null), abiStability, kotlinClass);
    }
}
