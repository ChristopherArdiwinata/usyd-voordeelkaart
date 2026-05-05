package jm;

import android.graphics.Path;
import hm.a0;
import hm.g0;
import java.util.List;
import km.a;

/* JADX INFO: compiled from: ShapeContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class r implements m, a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f42396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a0 f42397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final km.m f42398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f42399f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f42394a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f42400g = new b();

    public r(a0 a0Var, rm.b bVar, qm.r rVar) {
        this.f42395b = rVar.b();
        this.f42396c = rVar.d();
        this.f42397d = a0Var;
        km.m mVarA = rVar.c().a();
        this.f42398e = mVarA;
        bVar.j(mVarA);
        mVarA.a(this);
    }

    private void h() {
        this.f42399f = false;
        this.f42397d.invalidateSelf();
    }

    @Override // km.a.b
    public void a() {
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // jm.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.util.List<jm.c> r6, java.util.List<jm.c> r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L3c
            java.lang.Object r1 = r6.get(r0)
            jm.c r1 = (jm.c) r1
            boolean r2 = r1 instanceof jm.u
            if (r2 == 0) goto L26
            r2 = r1
            jm.u r2 = (jm.u) r2
            qm.t$a r3 = r2.k()
            qm.t$a r4 = qm.t.a.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            jm.b r1 = r5.f42400g
            r1.a(r2)
            r2.e(r5)
            goto L39
        L26:
            boolean r2 = r1 instanceof jm.s
            if (r2 == 0) goto L39
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            jm.s r1 = (jm.s) r1
            r1.d(r5)
            r7.add(r1)
        L39:
            int r0 = r0 + 1
            goto L2
        L3c:
            km.m r6 = r5.f42398e
            r6.s(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jm.r.b(java.util.List, java.util.List):void");
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        vm.j.k(eVar, i11, list, eVar2, this);
    }

    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        if (t11 == g0.S) {
            this.f42398e.o(cVar);
        }
    }

    @Override // jm.c
    public String getName() {
        return this.f42395b;
    }

    @Override // jm.m
    public Path getPath() {
        if (this.f42399f && !this.f42398e.k()) {
            return this.f42394a;
        }
        this.f42394a.reset();
        if (this.f42396c) {
            this.f42399f = true;
            return this.f42394a;
        }
        Path pathH = this.f42398e.h();
        if (pathH == null) {
            return this.f42394a;
        }
        this.f42394a.set(pathH);
        this.f42394a.setFillType(Path.FillType.EVEN_ODD);
        this.f42400g.b(this.f42394a);
        this.f42399f = true;
        return this.f42394a;
    }
}
