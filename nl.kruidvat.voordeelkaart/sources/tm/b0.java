package tm;

import android.graphics.PointF;
import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: PointFParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class b0 implements n0<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f73900a = new b0();

    private b0() {
    }

    @Override // tm.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(um.c cVar, float f11) throws IOException {
        c.b bVarB0 = cVar.b0();
        if (bVarB0 == c.b.BEGIN_ARRAY) {
            return s.e(cVar, f11);
        }
        if (bVarB0 == c.b.BEGIN_OBJECT) {
            return s.e(cVar, f11);
        }
        if (bVarB0 == c.b.NUMBER) {
            PointF pointF = new PointF(((float) cVar.A()) * f11, ((float) cVar.A()) * f11);
            while (cVar.u()) {
                cVar.n0();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarB0);
    }
}
