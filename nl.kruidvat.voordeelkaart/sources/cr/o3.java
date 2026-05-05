package cr;

import gv.b;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o3 implements gv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final o3 f22292a = new o3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gv.b f22293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gv.b f22294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.b f22295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.b f22296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gv.b f22297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gv.b f22298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final gv.b f22299h;

    static {
        b.C0461b c0461bA = gv.b.a("durationMs");
        f fVar = new f();
        fVar.a(1);
        f22293b = c0461bA.b(fVar.b()).a();
        b.C0461b c0461bA2 = gv.b.a("imageSource");
        f fVar2 = new f();
        fVar2.a(2);
        f22294c = c0461bA2.b(fVar2.b()).a();
        b.C0461b c0461bA3 = gv.b.a("imageFormat");
        f fVar3 = new f();
        fVar3.a(3);
        f22295d = c0461bA3.b(fVar3.b()).a();
        b.C0461b c0461bA4 = gv.b.a("imageByteSize");
        f fVar4 = new f();
        fVar4.a(4);
        f22296e = c0461bA4.b(fVar4.b()).a();
        b.C0461b c0461bA5 = gv.b.a("imageWidth");
        f fVar5 = new f();
        fVar5.a(5);
        f22297f = c0461bA5.b(fVar5.b()).a();
        b.C0461b c0461bA6 = gv.b.a("imageHeight");
        f fVar6 = new f();
        fVar6.a(6);
        f22298g = c0461bA6.b(fVar6.b()).a();
        b.C0461b c0461bA7 = gv.b.a("rotationDegrees");
        f fVar7 = new f();
        fVar7.a(7);
        f22299h = c0461bA7.b(fVar7.b()).a();
    }

    private o3() {
    }

    @Override // gv.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        z7 z7Var = (z7) obj;
        gv.d dVar = (gv.d) obj2;
        dVar.a(f22293b, z7Var.g());
        dVar.a(f22294c, z7Var.b());
        dVar.a(f22295d, z7Var.a());
        dVar.a(f22296e, z7Var.c());
        dVar.a(f22297f, z7Var.e());
        dVar.a(f22298g, z7Var.d());
        dVar.a(f22299h, z7Var.f());
    }
}
