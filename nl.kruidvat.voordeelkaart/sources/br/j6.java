package br;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class j6 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j6 f10844a = new j6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f10845b;

    static {
        b.C0461b c0461bA = gv.b.a("format");
        l2 l2Var = new l2();
        l2Var.a(1);
        f10845b = c0461bA.b(l2Var.b()).a();
    }

    private j6() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ((gv.d) obj2).a(f10845b, ((wj) obj).a());
    }
}
