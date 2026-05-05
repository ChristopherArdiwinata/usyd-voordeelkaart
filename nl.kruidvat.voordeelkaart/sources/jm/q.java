package jm;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import hm.a0;
import java.util.ArrayList;
import java.util.List;
import km.a;

/* JADX INFO: compiled from: RoundedCornersContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class q implements s, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f42390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final km.a<Float, Float> f42392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private qm.o f42393d;

    public q(a0 a0Var, rm.b bVar, qm.n nVar) {
        this.f42390a = a0Var;
        this.f42391b = nVar.c();
        km.a<Float, Float> aVarA = nVar.b().a();
        this.f42392c = aVarA;
        bVar.j(aVarA);
        aVarA.a(this);
    }

    private static int e(int i11, int i12) {
        int i13 = i11 / i12;
        return ((i11 ^ i12) >= 0 || i12 * i13 == i11) ? i13 : i13 - 1;
    }

    private static int f(int i11, int i12) {
        return i11 - (e(i11, i12) * i12);
    }

    @NonNull
    private qm.o j(qm.o oVar) {
        List<om.a> listA = oVar.a();
        boolean zD = oVar.d();
        int size = listA.size() - 1;
        int i11 = 0;
        while (size >= 0) {
            om.a aVar = listA.get(size);
            om.a aVar2 = listA.get(f(size - 1, listA.size()));
            PointF pointFC = (size != 0 || zD) ? aVar2.c() : oVar.b();
            i11 = (((size != 0 || zD) ? aVar2.b() : pointFC).equals(pointFC) && aVar.a().equals(pointFC) && !(!oVar.d() && (size == 0 || size == listA.size() - 1))) ? i11 + 2 : i11 + 1;
            size--;
        }
        qm.o oVar2 = this.f42393d;
        if (oVar2 == null || oVar2.a().size() != i11) {
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList.add(new om.a());
            }
            this.f42393d = new qm.o(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f42393d.e(zD);
        return this.f42393d;
    }

    @Override // km.a.b
    public void a() {
        this.f42390a.invalidateSelf();
    }

    @Override // jm.s
    public void d(a.b bVar) {
        this.f42392c.a(bVar);
    }

    public km.a<Float, Float> h() {
        return this.f42392c;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    @Override // jm.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public qm.o i(qm.o r19) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jm.q.i(qm.o):qm.o");
    }

    @Override // jm.c
    public void b(List<c> list, List<c> list2) {
    }
}
