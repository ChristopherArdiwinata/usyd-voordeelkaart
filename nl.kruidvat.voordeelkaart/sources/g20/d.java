package g20;

import com.adyen.checkout.components.core.Address;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: COSDictionary.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Map<i, b> f30857b = new a30.d();

    private static String X1(b bVar, List<b> list) throws IOException {
        if (bVar == null) {
            return Address.ADDRESS_NULL_PLACEHOLDER;
        }
        if (list.contains(bVar)) {
            return String.valueOf(bVar.hashCode());
        }
        list.add(bVar);
        if (!(bVar instanceof d)) {
            if (bVar instanceof a) {
                StringBuilder sb2 = new StringBuilder("COSArray{");
                Iterator<b> it = ((a) bVar).iterator();
                while (it.hasNext()) {
                    sb2.append(X1(it.next(), list));
                    sb2.append(";");
                }
                sb2.append("}");
                return sb2.toString();
            }
            if (!(bVar instanceof l)) {
                return bVar.toString();
            }
            return "COSObject{" + X1(((l) bVar).W0(), list) + "}";
        }
        StringBuilder sb3 = new StringBuilder("COSDictionary{");
        for (Map.Entry<i, b> entry : ((d) bVar).D0()) {
            sb3.append(entry.getKey());
            sb3.append(":");
            sb3.append(X1(entry.getValue(), list));
            sb3.append(";");
        }
        sb3.append("}");
        if (bVar instanceof n) {
            InputStream inputStreamL2 = ((n) bVar).L2();
            byte[] bArrE = i20.a.e(inputStreamL2);
            sb3.append("COSStream{");
            sb3.append(Arrays.hashCode(bArrE));
            sb3.append("}");
            inputStreamL2.close();
        }
        return sb3.toString();
    }

    public boolean A0(i iVar) {
        return this.f30857b.containsKey(iVar);
    }

    public void A2(String str, l20.c cVar) {
        y2(i.D0(str), cVar);
    }

    public void B2(i iVar, long j11) {
        x2(iVar, h.X0(j11));
    }

    public void C2(i iVar, String str) {
        x2(iVar, str != null ? i.D0(str) : null);
    }

    public Set<Map.Entry<i, b>> D0() {
        return this.f30857b.entrySet();
    }

    public void D2(String str, String str2) {
        C2(i.D0(str), str2);
    }

    public void E2(i iVar, String str) {
        x2(iVar, str != null ? new o(str) : null);
    }

    public void F2(String str, String str2) {
        E2(i.D0(str), str2);
    }

    public boolean P0(i iVar, i iVar2, boolean z11) {
        b bVarV1 = V1(iVar, iVar2);
        return bVarV1 instanceof c ? bVarV1 == c.f30854e : z11;
    }

    public i R1(i iVar, i iVar2) {
        b bVarU1 = U1(iVar);
        return bVarU1 instanceof i ? (i) bVarU1 : iVar2;
    }

    public l S1(i iVar) {
        b bVarF2 = f2(iVar);
        if (bVarF2 instanceof l) {
            return (l) bVarF2;
        }
        return null;
    }

    public n T1(i iVar) {
        b bVarU1 = U1(iVar);
        if (bVarU1 instanceof n) {
            return (n) bVarU1;
        }
        return null;
    }

    public b U1(i iVar) {
        b bVarW0 = this.f30857b.get(iVar);
        if (bVarW0 instanceof l) {
            bVarW0 = ((l) bVarW0).W0();
        }
        if (bVarW0 instanceof j) {
            return null;
        }
        return bVarW0;
    }

    public b V1(i iVar, i iVar2) {
        b bVarU1 = U1(iVar);
        return (bVarU1 != null || iVar2 == null) ? bVarU1 : U1(iVar2);
    }

    public boolean W0(i iVar, boolean z11) {
        return P0(iVar, null, z11);
    }

    public b W1(String str) {
        return U1(i.D0(str));
    }

    public boolean X0(String str, boolean z11) {
        return W0(i.D0(str), z11);
    }

    public float Y1(i iVar, float f11) {
        b bVarU1 = U1(iVar);
        return bVarU1 instanceof k ? ((k) bVarU1).r0() : f11;
    }

    public float Z1(String str) {
        return Y1(i.D0(str), -1.0f);
    }

    public float a2(String str, float f11) {
        return Y1(i.D0(str), f11);
    }

    public a b1(i iVar) {
        b bVarU1 = U1(iVar);
        if (bVarU1 instanceof a) {
            return (a) bVarU1;
        }
        return null;
    }

    public int b2(i iVar) {
        return c2(iVar, -1);
    }

    public d c1(i iVar) {
        b bVarU1 = U1(iVar);
        if (bVarU1 instanceof d) {
            return (d) bVarU1;
        }
        return null;
    }

    public int c2(i iVar, int i11) {
        return d2(iVar, null, i11);
    }

    public void clear() {
        this.f30857b.clear();
    }

    public i d1(i iVar) {
        b bVarU1 = U1(iVar);
        if (bVarU1 instanceof i) {
            return (i) bVarU1;
        }
        return null;
    }

    public int d2(i iVar, i iVar2, int i11) {
        b bVarV1 = V1(iVar, iVar2);
        return bVarV1 instanceof k ? ((k) bVarV1).D0() : i11;
    }

    public int e2(String str, int i11) {
        return c2(i.D0(str), i11);
    }

    public b f2(i iVar) {
        return this.f30857b.get(iVar);
    }

    public long g2(i iVar) {
        return h2(iVar, -1L);
    }

    public long h2(i iVar, long j11) {
        b bVarU1 = U1(iVar);
        return bVarU1 instanceof k ? ((k) bVarU1).W0() : j11;
    }

    public String i2(i iVar) {
        b bVarU1 = U1(iVar);
        if (bVarU1 instanceof i) {
            return ((i) bVarU1).A0();
        }
        if (bVarU1 instanceof o) {
            return ((o) bVarU1).A0();
        }
        return null;
    }

    public String j2(i iVar, String str) {
        String strI2 = i2(iVar);
        return strI2 == null ? str : strI2;
    }

    public String k2(String str) {
        return i2(i.D0(str));
    }

    public String l2(String str, String str2) {
        return j2(i.D0(str), str2);
    }

    public String m2(i iVar) {
        b bVarU1 = U1(iVar);
        if (bVarU1 instanceof o) {
            return ((o) bVarU1).A0();
        }
        return null;
    }

    public String n2(String str) {
        return m2(i.D0(str));
    }

    public Collection<b> o2() {
        return this.f30857b.values();
    }

    public Set<i> p2() {
        return this.f30857b.keySet();
    }

    public void q2(i iVar) {
        this.f30857b.remove(iVar);
    }

    public void r0(d dVar) {
        Map<i, b> map = this.f30857b;
        if ((map instanceof a30.d) && map.size() + dVar.f30857b.size() >= 1000) {
            this.f30857b = new LinkedHashMap(this.f30857b);
        }
        this.f30857b.putAll(dVar.f30857b);
    }

    public void r2(i iVar, boolean z11) {
        x2(iVar, c.r0(z11));
    }

    public void s2(String str, boolean z11) {
        x2(i.D0(str), c.r0(z11));
    }

    public int size() {
        return this.f30857b.size();
    }

    public void t2(i iVar, float f11) {
        x2(iVar, new f(f11));
    }

    public String toString() {
        try {
            return X1(this, new ArrayList());
        } catch (IOException e11) {
            return "COSDictionary{" + e11.getMessage() + "}";
        }
    }

    public void u2(String str, float f11) {
        t2(i.D0(str), f11);
    }

    public void v2(i iVar, int i11) {
        x2(iVar, h.X0(i11));
    }

    public void w2(String str, int i11) {
        v2(i.D0(str), i11);
    }

    public void x2(i iVar, b bVar) {
        if (bVar == null) {
            q2(iVar);
            return;
        }
        Map<i, b> map = this.f30857b;
        if ((map instanceof a30.d) && map.size() >= 1000) {
            this.f30857b = new LinkedHashMap(this.f30857b);
        }
        this.f30857b.put(iVar, bVar);
    }

    public void y2(i iVar, l20.c cVar) {
        x2(iVar, cVar != null ? cVar.d0() : null);
    }

    public void z2(String str, b bVar) {
        x2(i.D0(str), bVar);
    }
}
