package tm;

import android.graphics.Color;
import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: ColorParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class g implements n0<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f73910a = new g();

    private g() {
    }

    @Override // tm.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(um.c cVar, float f11) throws IOException {
        boolean z11 = cVar.b0() == c.b.BEGIN_ARRAY;
        if (z11) {
            cVar.f();
        }
        double dA = cVar.A();
        double dA2 = cVar.A();
        double dA3 = cVar.A();
        double dA4 = cVar.b0() == c.b.NUMBER ? cVar.A() : 1.0d;
        if (z11) {
            cVar.k();
        }
        if (dA <= 1.0d && dA2 <= 1.0d && dA3 <= 1.0d) {
            dA *= 255.0d;
            dA2 *= 255.0d;
            dA3 *= 255.0d;
            if (dA4 <= 1.0d) {
                dA4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dA4, (int) dA, (int) dA2, (int) dA3));
    }
}
