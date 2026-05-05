package vf0;

import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.f;
import uf0.d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements d {
    private int d(f fVar) {
        return c.d(fVar).hashCode();
    }

    public static Hashtable e(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Object objNextElement = enumerationKeys.nextElement();
            hashtable2.put(objNextElement, hashtable.get(objNextElement));
        }
        return hashtable2;
    }

    private boolean f(boolean z11, uf0.b bVar, uf0.b[] bVarArr) {
        if (z11) {
            for (int length = bVarArr.length - 1; length >= 0; length--) {
                uf0.b bVar2 = bVarArr[length];
                if (bVar2 != null && g(bVar, bVar2)) {
                    bVarArr[length] = null;
                    return true;
                }
            }
        } else {
            for (int i11 = 0; i11 != bVarArr.length; i11++) {
                uf0.b bVar3 = bVarArr[i11];
                if (bVar3 != null && g(bVar, bVar3)) {
                    bVarArr[i11] = null;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // uf0.d
    public boolean b(uf0.c cVar, uf0.c cVar2) {
        if (cVar.size() != cVar2.size()) {
            return false;
        }
        uf0.b[] bVarArrI = cVar.i();
        uf0.b[] bVarArrI2 = cVar2.i();
        boolean z11 = (bVarArrI[0].h() == null || bVarArrI2[0].h() == null) ? false : !r0.i().o(r1.i());
        for (int i11 = 0; i11 != bVarArrI.length; i11++) {
            if (!f(z11, bVarArrI[i11], bVarArrI2)) {
                return false;
            }
        }
        return true;
    }

    @Override // uf0.d
    public int c(uf0.c cVar) {
        uf0.b[] bVarArrI = cVar.i();
        int iHashCode = 0;
        for (int i11 = 0; i11 != bVarArrI.length; i11++) {
            if (bVarArrI[i11].l()) {
                uf0.a[] aVarArrJ = bVarArrI[i11].j();
                for (int i12 = 0; i12 != aVarArrJ.length; i12++) {
                    iHashCode = (iHashCode ^ aVarArrJ[i12].i().hashCode()) ^ d(aVarArrJ[i12].j());
                }
            } else {
                iHashCode = (iHashCode ^ bVarArrI[i11].h().i().hashCode()) ^ d(bVarArrI[i11].h().j());
            }
        }
        return iHashCode;
    }

    protected boolean g(uf0.b bVar, uf0.b bVar2) {
        return c.g(bVar, bVar2);
    }
}
