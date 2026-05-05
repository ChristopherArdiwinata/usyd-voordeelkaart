package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class p7 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final p7 f11083a = new p7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f11084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f11085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f11086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.b f11087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gv.b f11088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gv.b f11089g;

    static {
        b.C0461b c0461bA = gv.b.a("maxMs");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11084b = c0461bA.b(l2Var.b()).a();
        b.C0461b c0461bA2 = gv.b.a("minMs");
        l2 l2Var2 = new l2();
        l2Var2.a(2);
        f11085c = c0461bA2.b(l2Var2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("avgMs");
        l2 l2Var3 = new l2();
        l2Var3.a(3);
        f11086d = c0461bA3.b(l2Var3.b()).a();
        b.C0461b c0461bA4 = gv.b.a("firstQuartileMs");
        l2 l2Var4 = new l2();
        l2Var4.a(4);
        f11087e = c0461bA4.b(l2Var4.b()).a();
        b.C0461b c0461bA5 = gv.b.a("medianMs");
        l2 l2Var5 = new l2();
        l2Var5.a(5);
        f11088f = c0461bA5.b(l2Var5.b()).a();
        b.C0461b c0461bA6 = gv.b.a("thirdQuartileMs");
        l2 l2Var6 = new l2();
        l2Var6.a(6);
        f11089g = c0461bA6.b(l2Var6.b()).a();
    }

    private p7() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        yd ydVar = (yd) obj;
        gv.d dVar = (gv.d) obj2;
        dVar.a(f11084b, ydVar.c());
        dVar.a(f11085c, ydVar.e());
        dVar.a(f11086d, ydVar.a());
        dVar.a(f11087e, ydVar.b());
        dVar.a(f11088f, ydVar.d());
        dVar.a(f11089g, ydVar.f());
    }
}
