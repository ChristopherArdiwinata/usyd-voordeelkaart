package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class v8 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final v8 f11246a = new v8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f11247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f11248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f11249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.b f11250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gv.b f11251f;

    static {
        b.C0461b c0461bA = gv.b.a("inferenceCommonLogEvent");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11247b = c0461bA.b(l2Var.b()).a();
        b.C0461b c0461bA2 = gv.b.a("options");
        l2 l2Var2 = new l2();
        l2Var2.a(2);
        f11248c = c0461bA2.b(l2Var2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("detectedBarcodeFormats");
        l2 l2Var3 = new l2();
        l2Var3.a(3);
        f11249d = c0461bA3.b(l2Var3.b()).a();
        b.C0461b c0461bA4 = gv.b.a("detectedBarcodeValueTypes");
        l2 l2Var4 = new l2();
        l2Var4.a(4);
        f11250e = c0461bA4.b(l2Var4.b()).a();
        b.C0461b c0461bA5 = gv.b.a("imageInfo");
        l2 l2Var5 = new l2();
        l2Var5.a(5);
        f11251f = c0461bA5.b(l2Var5.b()).a();
    }

    private v8() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        of ofVar = (of) obj;
        gv.d dVar = (gv.d) obj2;
        dVar.a(f11247b, ofVar.d());
        dVar.a(f11248c, ofVar.e());
        dVar.a(f11249d, ofVar.a());
        dVar.a(f11250e, ofVar.b());
        dVar.a(f11251f, ofVar.c());
    }
}
