package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class x4 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final x4 f11288a = new x4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f11289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f11290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f11291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.b f11292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gv.b f11293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gv.b f11294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final gv.b f11295h;

    static {
        b.C0461b c0461bA = gv.b.a("errorCode");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11289b = c0461bA.b(l2Var.b()).a();
        b.C0461b c0461bA2 = gv.b.a("hasResult");
        l2 l2Var2 = new l2();
        l2Var2.a(2);
        f11290c = c0461bA2.b(l2Var2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("isColdCall");
        l2 l2Var3 = new l2();
        l2Var3.a(3);
        f11291d = c0461bA3.b(l2Var3.b()).a();
        b.C0461b c0461bA4 = gv.b.a("imageInfo");
        l2 l2Var4 = new l2();
        l2Var4.a(4);
        f11292e = c0461bA4.b(l2Var4.b()).a();
        b.C0461b c0461bA5 = gv.b.a("options");
        l2 l2Var5 = new l2();
        l2Var5.a(5);
        f11293f = c0461bA5.b(l2Var5.b()).a();
        b.C0461b c0461bA6 = gv.b.a("detectedBarcodeFormats");
        l2 l2Var6 = new l2();
        l2Var6.a(6);
        f11294g = c0461bA6.b(l2Var6.b()).a();
        b.C0461b c0461bA7 = gv.b.a("detectedBarcodeValueTypes");
        l2 l2Var7 = new l2();
        l2Var7.a(7);
        f11295h = c0461bA7.b(l2Var7.b()).a();
    }

    private x4() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        e3 e3Var = (e3) obj;
        gv.d dVar = (gv.d) obj2;
        dVar.a(f11289b, e3Var.c());
        dVar.a(f11290c, null);
        dVar.a(f11291d, e3Var.e());
        dVar.a(f11292e, null);
        dVar.a(f11293f, e3Var.d());
        dVar.a(f11294g, e3Var.a());
        dVar.a(f11295h, e3Var.b());
    }
}
