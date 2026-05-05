package u6;

import java.util.Iterator;
import t6.g;

/* JADX INFO: compiled from: HorizontalChainReference.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends d {

    /* JADX INFO: compiled from: HorizontalChainReference.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f75299a;

        static {
            int[] iArr = new int[g.a.values().length];
            f75299a = iArr;
            try {
                iArr[g.a.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75299a[g.a.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75299a[g.a.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public i(t6.g gVar) {
        super(gVar, g.d.HORIZONTAL_CHAIN);
    }

    @Override // t6.e, t6.a, t6.f
    public void apply() {
        Iterator<Object> it = this.f71254o0.iterator();
        while (it.hasNext()) {
            this.f71252m0.d(it.next()).u();
        }
        t6.a aVar = null;
        t6.a aVar2 = null;
        for (Object obj : this.f71254o0) {
            t6.a aVarD = this.f71252m0.d(obj);
            if (aVar2 == null) {
                Object obj2 = this.O;
                if (obj2 != null) {
                    aVarD.i0(obj2).J(this.f71207m).L(this.f71213s);
                } else {
                    Object obj3 = this.P;
                    if (obj3 != null) {
                        aVarD.h0(obj3).J(this.f71207m).L(this.f71213s);
                    } else {
                        Object obj4 = this.K;
                        if (obj4 != null) {
                            aVarD.i0(obj4).J(this.f71203k).L(this.f71211q);
                        } else {
                            Object obj5 = this.L;
                            if (obj5 != null) {
                                aVarD.h0(obj5).J(this.f71203k).L(this.f71211q);
                            } else {
                                String string = aVarD.getKey().toString();
                                aVarD.i0(t6.g.f71256k).K(Float.valueOf(B0(string))).M(Float.valueOf(A0(string)));
                            }
                        }
                    }
                }
                aVar2 = aVarD;
            }
            if (aVar != null) {
                String string2 = aVar.getKey().toString();
                String string3 = aVarD.getKey().toString();
                aVar.A(aVarD.getKey()).K(Float.valueOf(z0(string2))).M(Float.valueOf(y0(string2)));
                aVarD.h0(aVar.getKey()).K(Float.valueOf(B0(string3))).M(Float.valueOf(A0(string3)));
            }
            float fC0 = C0(obj.toString());
            if (fC0 != -1.0f) {
                aVarD.a0(fC0);
            }
            aVar = aVarD;
        }
        if (aVar != null) {
            Object obj6 = this.Q;
            if (obj6 != null) {
                aVar.A(obj6).J(this.f71208n).L(this.f71214t);
            } else {
                Object obj7 = this.R;
                if (obj7 != null) {
                    aVar.z(obj7).J(this.f71208n).L(this.f71214t);
                } else {
                    Object obj8 = this.M;
                    if (obj8 != null) {
                        aVar.A(obj8).J(this.f71205l).L(this.f71212r);
                    } else {
                        Object obj9 = this.N;
                        if (obj9 != null) {
                            aVar.z(obj9).J(this.f71205l).L(this.f71212r);
                        } else {
                            String string4 = aVar.getKey().toString();
                            aVar.z(t6.g.f71256k).K(Float.valueOf(z0(string4))).M(Float.valueOf(y0(string4)));
                        }
                    }
                }
            }
        }
        if (aVar2 == null) {
            return;
        }
        float f11 = this.f75265q0;
        if (f11 != 0.5f) {
            aVar2.F(f11);
        }
        int i11 = a.f75299a[this.f75271w0.ordinal()];
        if (i11 == 1) {
            aVar2.Z(0);
        } else if (i11 == 2) {
            aVar2.Z(1);
        } else {
            if (i11 != 3) {
                return;
            }
            aVar2.Z(2);
        }
    }
}
