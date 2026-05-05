package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class yb implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final yb f11330a = new yb();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f11331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f11332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f11333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.b f11334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gv.b f11335f;

    static {
        b.C0461b c0461bA = gv.b.a("xMin");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11331b = c0461bA.b(l2Var.b()).a();
        b.C0461b c0461bA2 = gv.b.a("yMin");
        l2 l2Var2 = new l2();
        l2Var2.a(2);
        f11332c = c0461bA2.b(l2Var2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("xMax");
        l2 l2Var3 = new l2();
        l2Var3.a(3);
        f11333d = c0461bA3.b(l2Var3.b()).a();
        b.C0461b c0461bA4 = gv.b.a("yMax");
        l2 l2Var4 = new l2();
        l2Var4.a(4);
        f11334e = c0461bA4.b(l2Var4.b()).a();
        b.C0461b c0461bA5 = gv.b.a("confidenceScore");
        l2 l2Var5 = new l2();
        l2Var5.a(5);
        f11335f = c0461bA5.b(l2Var5.b()).a();
    }

    private yb() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        oi oiVar = (oi) obj;
        gv.d dVar = (gv.d) obj2;
        dVar.a(f11331b, oiVar.c());
        dVar.a(f11332c, oiVar.e());
        dVar.a(f11333d, oiVar.b());
        dVar.a(f11334e, oiVar.d());
        dVar.a(f11335f, oiVar.a());
    }
}
