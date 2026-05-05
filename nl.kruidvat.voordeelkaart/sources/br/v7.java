package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class v7 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final v7 f11241a = new v7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f11242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f11243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f11244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.b f11245e;

    static {
        b.C0461b c0461bA = gv.b.a("imageFormat");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11242b = c0461bA.b(l2Var.b()).a();
        b.C0461b c0461bA2 = gv.b.a("originalImageSize");
        l2 l2Var2 = new l2();
        l2Var2.a(2);
        f11243c = c0461bA2.b(l2Var2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("compressedImageSize");
        l2 l2Var3 = new l2();
        l2Var3.a(3);
        f11244d = c0461bA3.b(l2Var3.b()).a();
        b.C0461b c0461bA4 = gv.b.a("isOdmlImage");
        l2 l2Var4 = new l2();
        l2Var4.a(4);
        f11245e = c0461bA4.b(l2Var4.b()).a();
    }

    private v7() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        fe feVar = (fe) obj;
        gv.d dVar = (gv.d) obj2;
        dVar.a(f11242b, feVar.a());
        dVar.a(f11243c, feVar.b());
        dVar.a(f11244d, null);
        dVar.a(f11245e, null);
    }
}
