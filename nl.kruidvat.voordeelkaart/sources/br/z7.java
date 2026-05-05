package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class z7 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final z7 f11365a = new z7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f11366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f11367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f11368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.b f11369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gv.b f11370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gv.b f11371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final gv.b f11372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final gv.b f11373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final gv.b f11374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final gv.b f11375k;

    static {
        b.C0461b c0461bA = gv.b.a("durationMs");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11366b = c0461bA.b(l2Var.b()).a();
        b.C0461b c0461bA2 = gv.b.a("errorCode");
        l2 l2Var2 = new l2();
        l2Var2.a(2);
        f11367c = c0461bA2.b(l2Var2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("isColdCall");
        l2 l2Var3 = new l2();
        l2Var3.a(3);
        f11368d = c0461bA3.b(l2Var3.b()).a();
        b.C0461b c0461bA4 = gv.b.a("autoManageModelOnBackground");
        l2 l2Var4 = new l2();
        l2Var4.a(4);
        f11369e = c0461bA4.b(l2Var4.b()).a();
        b.C0461b c0461bA5 = gv.b.a("autoManageModelOnLowMemory");
        l2 l2Var5 = new l2();
        l2Var5.a(5);
        f11370f = c0461bA5.b(l2Var5.b()).a();
        b.C0461b c0461bA6 = gv.b.a("isNnApiEnabled");
        l2 l2Var6 = new l2();
        l2Var6.a(6);
        f11371g = c0461bA6.b(l2Var6.b()).a();
        b.C0461b c0461bA7 = gv.b.a("eventsCount");
        l2 l2Var7 = new l2();
        l2Var7.a(7);
        f11372h = c0461bA7.b(l2Var7.b()).a();
        b.C0461b c0461bA8 = gv.b.a("otherErrors");
        l2 l2Var8 = new l2();
        l2Var8.a(8);
        f11373i = c0461bA8.b(l2Var8.b()).a();
        b.C0461b c0461bA9 = gv.b.a("remoteConfigValueForAcceleration");
        l2 l2Var9 = new l2();
        l2Var9.a(9);
        f11374j = c0461bA9.b(l2Var9.b()).a();
        b.C0461b c0461bA10 = gv.b.a("isAccelerated");
        l2 l2Var10 = new l2();
        l2Var10.a(10);
        f11375k = c0461bA10.b(l2Var10.b()).a();
    }

    private z7() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        le leVar = (le) obj;
        gv.d dVar = (gv.d) obj2;
        dVar.a(f11366b, leVar.e());
        dVar.a(f11367c, leVar.a());
        dVar.a(f11368d, leVar.d());
        dVar.a(f11369e, leVar.b());
        dVar.a(f11370f, leVar.c());
        dVar.a(f11371g, null);
        dVar.a(f11372h, null);
        dVar.a(f11373i, null);
        dVar.a(f11374j, null);
        dVar.a(f11375k, null);
    }
}
