package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class w4 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final w4 f11265a = new w4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f11266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f11267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f11268d;

    static {
        b.C0461b c0461bA = gv.b.a("logEventKey");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11266b = c0461bA.b(l2Var.b()).a();
        b.C0461b c0461bA2 = gv.b.a("eventCount");
        l2 l2Var2 = new l2();
        l2Var2.a(2);
        f11267c = c0461bA2.b(l2Var2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("inferenceDurationStats");
        l2 l2Var3 = new l2();
        l2Var3.a(3);
        f11268d = c0461bA3.b(l2Var3.b()).a();
    }

    private w4() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        g3 g3Var = (g3) obj;
        gv.d dVar = (gv.d) obj2;
        dVar.a(f11266b, g3Var.a());
        dVar.a(f11267c, g3Var.c());
        dVar.a(f11268d, g3Var.b());
    }
}
