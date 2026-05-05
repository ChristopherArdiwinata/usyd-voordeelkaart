package tm;

import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: ScaleXYParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class g0 implements n0<wm.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f73911a = new g0();

    private g0() {
    }

    @Override // tm.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wm.d a(um.c cVar, float f11) throws IOException {
        boolean z11 = cVar.b0() == c.b.BEGIN_ARRAY;
        if (z11) {
            cVar.f();
        }
        float fA = (float) cVar.A();
        float fA2 = (float) cVar.A();
        while (cVar.u()) {
            cVar.n0();
        }
        if (z11) {
            cVar.k();
        }
        return new wm.d((fA / 100.0f) * f11, (fA2 / 100.0f) * f11);
    }
}
