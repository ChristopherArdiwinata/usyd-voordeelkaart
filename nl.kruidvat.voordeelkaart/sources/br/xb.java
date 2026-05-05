package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class xb implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final xb f11302a = new xb();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f11303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f11304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f11305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.b f11306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gv.b f11307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gv.b f11308g;

    static {
        b.C0461b c0461bA = gv.b.a("appName");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11303b = c0461bA.b(l2Var.b()).a();
        b.C0461b c0461bA2 = gv.b.a("sessionId");
        l2 l2Var2 = new l2();
        l2Var2.a(2);
        f11304c = c0461bA2.b(l2Var2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("startZoomLevel");
        l2 l2Var3 = new l2();
        l2Var3.a(3);
        f11305d = c0461bA3.b(l2Var3.b()).a();
        b.C0461b c0461bA4 = gv.b.a("endZoomLevel");
        l2 l2Var4 = new l2();
        l2Var4.a(4);
        f11306e = c0461bA4.b(l2Var4.b()).a();
        b.C0461b c0461bA5 = gv.b.a("durationMs");
        l2 l2Var5 = new l2();
        l2Var5.a(5);
        f11307f = c0461bA5.b(l2Var5.b()).a();
        b.C0461b c0461bA6 = gv.b.a("predictedArea");
        l2 l2Var6 = new l2();
        l2Var6.a(6);
        f11308g = c0461bA6.b(l2Var6.b()).a();
    }

    private xb() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        pi piVar = (pi) obj;
        gv.d dVar = (gv.d) obj2;
        dVar.a(f11303b, piVar.e());
        dVar.a(f11304c, piVar.f());
        dVar.a(f11305d, piVar.c());
        dVar.a(f11306e, piVar.b());
        dVar.a(f11307f, piVar.d());
        dVar.a(f11308g, piVar.a());
    }
}
