package cr;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class v4 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final v4 f22532a = new v4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f22533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f22534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f22535d;

    static {
        b.C0461b c0461bA = gv.b.a("maxLabels");
        f fVar = new f();
        fVar.a(1);
        f22533b = c0461bA.b(fVar.b()).a();
        b.C0461b c0461bA2 = gv.b.a("confidenceThreshold");
        f fVar2 = new f();
        fVar2.a(2);
        f22534c = c0461bA2.b(fVar2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("customLocalModelOptions");
        f fVar3 = new f();
        fVar3.a(3);
        f22535d = c0461bA3.b(fVar3.b()).a();
    }

    private v4() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
