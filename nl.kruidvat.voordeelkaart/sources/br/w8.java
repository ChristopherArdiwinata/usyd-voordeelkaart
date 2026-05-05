package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class w8 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final w8 f11272a = new w8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f11273b;

    static {
        b.C0461b c0461bA = gv.b.a("errorCode");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11273b = c0461bA.b(l2Var.b()).a();
    }

    private w8() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ((gv.d) obj2).a(f11273b, ((rf) obj).a());
    }
}
