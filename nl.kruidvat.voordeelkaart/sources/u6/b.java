package u6;

import java.util.Iterator;
import t6.g;

/* JADX INFO: compiled from: AlignVerticallyReference.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends t6.e {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f75260q0;

    public b(t6.g gVar) {
        super(gVar, g.d.ALIGN_VERTICALLY);
        this.f75260q0 = 0.5f;
    }

    @Override // t6.e, t6.a, t6.f
    public void apply() {
        Iterator<Object> it = this.f71254o0.iterator();
        while (it.hasNext()) {
            t6.a aVarD = this.f71252m0.d(it.next());
            aVarD.v();
            Object obj = this.S;
            if (obj != null) {
                aVarD.m0(obj);
            } else {
                Object obj2 = this.T;
                if (obj2 != null) {
                    aVarD.l0(obj2);
                } else {
                    aVarD.m0(t6.g.f71256k);
                }
            }
            Object obj3 = this.V;
            if (obj3 != null) {
                aVarD.q(obj3);
            } else {
                Object obj4 = this.W;
                if (obj4 != null) {
                    aVarD.p(obj4);
                } else {
                    aVarD.p(t6.g.f71256k);
                }
            }
            float f11 = this.f75260q0;
            if (f11 != 0.5f) {
                aVarD.q0(f11);
            }
        }
    }
}
