package u6;

import java.util.Iterator;
import t6.g;

/* JADX INFO: compiled from: VerticalChainReference.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends d {

    /* JADX INFO: compiled from: VerticalChainReference.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f75300a;

        static {
            int[] iArr = new int[g.a.values().length];
            f75300a = iArr;
            try {
                iArr[g.a.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75300a[g.a.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75300a[g.a.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(t6.g gVar) {
        super(gVar, g.d.VERTICAL_CHAIN);
    }

    @Override // t6.e, t6.a, t6.f
    public void apply() {
        Iterator<Object> it = this.f71254o0.iterator();
        while (it.hasNext()) {
            this.f71252m0.d(it.next()).v();
        }
        t6.a aVar = null;
        t6.a aVar2 = null;
        for (Object obj : this.f71254o0) {
            t6.a aVarD = this.f71252m0.d(obj);
            if (aVar2 == null) {
                Object obj2 = this.S;
                if (obj2 != null) {
                    aVarD.m0(obj2).J(this.f71209o).L(this.f71215u);
                } else {
                    Object obj3 = this.T;
                    if (obj3 != null) {
                        aVarD.l0(obj3).J(this.f71209o).L(this.f71215u);
                    } else {
                        String string = aVarD.getKey().toString();
                        aVarD.m0(t6.g.f71256k).K(Float.valueOf(B0(string))).M(Float.valueOf(A0(string)));
                    }
                }
                aVar2 = aVarD;
            }
            if (aVar != null) {
                String string2 = aVar.getKey().toString();
                String string3 = aVarD.getKey().toString();
                aVar.q(aVarD.getKey()).K(Float.valueOf(z0(string2))).M(Float.valueOf(y0(string2)));
                aVarD.l0(aVar.getKey()).K(Float.valueOf(B0(string3))).M(Float.valueOf(A0(string3)));
            }
            float fC0 = C0(obj.toString());
            if (fC0 != -1.0f) {
                aVarD.d0(fC0);
            }
            aVar = aVarD;
        }
        if (aVar != null) {
            Object obj4 = this.V;
            if (obj4 != null) {
                aVar.q(obj4).J(this.f71210p).L(this.f71216v);
            } else {
                Object obj5 = this.W;
                if (obj5 != null) {
                    aVar.p(obj5).J(this.f71210p).L(this.f71216v);
                } else {
                    String string4 = aVar.getKey().toString();
                    aVar.p(t6.g.f71256k).K(Float.valueOf(z0(string4))).M(Float.valueOf(y0(string4)));
                }
            }
        }
        if (aVar2 == null) {
            return;
        }
        float f11 = this.f75265q0;
        if (f11 != 0.5f) {
            aVar2.q0(f11);
        }
        int i11 = a.f75300a[this.f75271w0.ordinal()];
        if (i11 == 1) {
            aVar2.c0(0);
        } else if (i11 == 2) {
            aVar2.c0(1);
        } else {
            if (i11 != 3) {
                return;
            }
            aVar2.c0(2);
        }
    }
}
