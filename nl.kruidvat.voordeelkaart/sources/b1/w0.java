package b1;

import android.graphics.Matrix;
import i1.p2;
import j1.h;

/* JADX INFO: compiled from: ImmutableImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 implements r0 {
    public static r0 f(p2 p2Var, long j11, int i11, Matrix matrix, int i12) {
        return new d(p2Var, j11, i11, matrix, i12);
    }

    @Override // b1.r0
    public abstract int a();

    @Override // b1.r0
    public void b(h.b bVar) {
        bVar.m(e());
    }

    @Override // b1.r0
    public abstract p2 c();

    @Override // b1.r0
    public abstract long d();

    @Override // b1.r0
    public abstract int e();

    public abstract Matrix g();
}
