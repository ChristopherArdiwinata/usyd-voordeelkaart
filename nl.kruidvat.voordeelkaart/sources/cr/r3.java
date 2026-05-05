package cr;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class r3 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final r3 f22362a = new r3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f22363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f22364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f22365d;

    static {
        b.C0461b c0461bA = gv.b.a("identifyLanguageConfidenceThreshold");
        f fVar = new f();
        fVar.a(1);
        f22363b = c0461bA.b(fVar.b()).a();
        b.C0461b c0461bA2 = gv.b.a("identifyAllLanguagesConfidenceThreshold");
        f fVar2 = new f();
        fVar2.a(2);
        f22364c = c0461bA2.b(fVar2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("confidenceThreshold");
        f fVar3 = new f();
        fVar3.a(3);
        f22365d = c0461bA3.b(fVar3.b()).a();
    }

    private r3() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
