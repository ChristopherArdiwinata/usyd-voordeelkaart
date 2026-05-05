package u6;

import java.util.Iterator;
import t6.g;

/* JADX INFO: compiled from: AlignHorizontallyReference.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends t6.e {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f75259q0;

    public a(t6.g gVar) {
        super(gVar, g.d.ALIGN_VERTICALLY);
        this.f75259q0 = 0.5f;
    }

    @Override // t6.e, t6.a, t6.f
    public void apply() {
        Iterator<Object> it = this.f71254o0.iterator();
        while (it.hasNext()) {
            t6.a aVarD = this.f71252m0.d(it.next());
            aVarD.u();
            Object obj = this.O;
            if (obj != null) {
                aVarD.i0(obj);
            } else {
                Object obj2 = this.P;
                if (obj2 != null) {
                    aVarD.h0(obj2);
                } else {
                    aVarD.i0(t6.g.f71256k);
                }
            }
            Object obj3 = this.Q;
            if (obj3 != null) {
                aVarD.A(obj3);
            } else {
                Object obj4 = this.R;
                if (obj4 != null) {
                    aVarD.z(obj4);
                } else {
                    aVarD.z(t6.g.f71256k);
                }
            }
            float f11 = this.f75259q0;
            if (f11 != 0.5f) {
                aVarD.F(f11);
            }
        }
    }
}
