package g20;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: COSArray.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends b implements Iterable<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f30850b = new ArrayList();

    public void A0(b bVar) {
        this.f30850b.add(bVar);
    }

    public void D0(l20.c cVar) {
        this.f30850b.add(cVar.d0());
    }

    public void P0(int i11, Collection<b> collection) {
        this.f30850b.addAll(i11, collection);
    }

    public b R1(int i11) {
        b bVarW0 = this.f30850b.get(i11);
        if (bVarW0 instanceof l) {
            bVarW0 = ((l) bVarW0).W0();
        }
        if (bVarW0 instanceof j) {
            return null;
        }
        return bVarW0;
    }

    public int S1(b bVar) {
        for (int i11 = 0; i11 < size(); i11++) {
            b bVarX0 = X0(i11);
            if (bVarX0 == null) {
                if (bVarX0 == bVar) {
                    return i11;
                }
            } else {
                if (bVarX0.equals(bVar) || ((bVarX0 instanceof l) && ((l) bVarX0).W0().equals(bVar))) {
                    return i11;
                }
            }
        }
        return -1;
    }

    public b T1(int i11) {
        return this.f30850b.remove(i11);
    }

    public boolean U1(b bVar) {
        return this.f30850b.remove(bVar);
    }

    public boolean V1(b bVar) {
        boolean zU1 = U1(bVar);
        if (!zU1) {
            for (int i11 = 0; i11 < size(); i11++) {
                b bVarX0 = X0(i11);
                if ((bVarX0 instanceof l) && ((l) bVarX0).W0().equals(bVar)) {
                    return U1(bVarX0);
                }
            }
        }
        return zU1;
    }

    public void W0(Collection<b> collection) {
        this.f30850b.addAll(collection);
    }

    public void W1(int i11, b bVar) {
        this.f30850b.set(i11, bVar);
    }

    public b X0(int i11) {
        return this.f30850b.get(i11);
    }

    public void X1(float[] fArr) {
        clear();
        for (float f11 : fArr) {
            A0(new f(f11));
        }
    }

    public float[] Y1() {
        int size = size();
        float[] fArr = new float[size];
        for (int i11 = 0; i11 < size; i11++) {
            b bVarR1 = R1(i11);
            fArr[i11] = bVarR1 instanceof k ? ((k) bVarR1).r0() : 0.0f;
        }
        return fArr;
    }

    public int b1(int i11, int i12) {
        if (i11 < size()) {
            b bVar = this.f30850b.get(i11);
            if (bVar instanceof k) {
                return ((k) bVar).D0();
            }
        }
        return i12;
    }

    public String c1(int i11) {
        return d1(i11, null);
    }

    public void clear() {
        this.f30850b.clear();
    }

    public String d1(int i11, String str) {
        if (i11 < size()) {
            b bVar = this.f30850b.get(i11);
            if (bVar instanceof i) {
                return ((i) bVar).A0();
            }
        }
        return str;
    }

    public int getInt(int i11) {
        return b1(i11, -1);
    }

    @Override // java.lang.Iterable
    public Iterator<b> iterator() {
        return this.f30850b.iterator();
    }

    public void r0(int i11, b bVar) {
        this.f30850b.add(i11, bVar);
    }

    public int size() {
        return this.f30850b.size();
    }

    public List<? extends b> toList() {
        return new ArrayList(this.f30850b);
    }

    public String toString() {
        return "COSArray{" + this.f30850b + "}";
    }
}
