package q20;

import g20.h;
import java.util.Arrays;

/* JADX INFO: compiled from: PDLineDashPattern.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f62387b;

    public b() {
        this.f62387b = new float[0];
        this.f62386a = 0;
    }

    @Override // l20.c
    public g20.b d0() {
        g20.a aVar = new g20.a();
        g20.a aVar2 = new g20.a();
        aVar2.X1(this.f62387b);
        aVar.A0(aVar2);
        aVar.A0(h.X0(this.f62386a));
        return aVar;
    }

    public String toString() {
        return "PDLineDashPattern{array=" + Arrays.toString(this.f62387b) + ", phase=" + this.f62386a + "}";
    }

    public b(g20.a aVar, int i11) {
        this.f62387b = aVar.Y1();
        this.f62386a = i11;
    }
}
