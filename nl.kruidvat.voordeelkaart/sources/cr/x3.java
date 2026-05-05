package cr;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class x3 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final x3 f22626a = new x3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f22627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f22628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f22629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.b f22630e;

    static {
        b.C0461b c0461bA = gv.b.a("isChargingRequired");
        f fVar = new f();
        fVar.a(1);
        f22627b = c0461bA.b(fVar.b()).a();
        b.C0461b c0461bA2 = gv.b.a("isWifiRequired");
        f fVar2 = new f();
        fVar2.a(2);
        f22628c = c0461bA2.b(fVar2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("isDeviceIdleRequired");
        f fVar3 = new f();
        fVar3.a(3);
        f22629d = c0461bA3.b(fVar3.b()).a();
        b.C0461b c0461bA4 = gv.b.a("canDownloadInBackground");
        f fVar4 = new f();
        fVar4.a(4);
        f22630e = c0461bA4.b(fVar4.b()).a();
    }

    private x3() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
