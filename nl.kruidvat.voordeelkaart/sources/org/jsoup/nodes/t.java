package org.jsoup.nodes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Stream;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Node.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class t implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final List<t> f58778c = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    m f58779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f58780b;

    protected t() {
    }

    public boolean B(String str) {
        zi0.b.i(str);
        if (!C()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (i().t(strSubstring) && !a(strSubstring).isEmpty()) {
                return true;
            }
        }
        return i().t(str);
    }

    protected abstract boolean C();

    public boolean D() {
        return this.f58779a != null;
    }

    public boolean F(String str) {
        return N().equals(str);
    }

    public m G() {
        t tVarH = this;
        do {
            tVarH = tVarH.H();
            if (tVarH == null) {
                return null;
            }
        } while (!(tVarH instanceof m));
        return (m) tVarH;
    }

    public t H() {
        m mVar = this.f58779a;
        if (mVar == null) {
            return null;
        }
        List<t> listW = mVar.w();
        int iL0 = l0() + 1;
        if (listW.size() > iL0) {
            return listW.get(iL0);
        }
        return null;
    }

    public abstract String J();

    public Stream<t> K() {
        return v.d(this, t.class);
    }

    public <T extends t> Stream<T> L(Class<T> cls) {
        return v.d(this, cls);
    }

    public String M() {
        return "";
    }

    public String N() {
        return J();
    }

    public String O() {
        StringBuilder sbE = aj0.t.e();
        P(aj0.g.d(sbE));
        return aj0.t.v(sbE);
    }

    protected void P(aj0.g gVar) {
        w.i(this, gVar).b(this);
    }

    abstract void Q(aj0.g gVar, f.a aVar);

    public f R() {
        for (t tVar = this; tVar != null; tVar = tVar.f58779a) {
            if (tVar instanceof f) {
                return (f) tVar;
            }
        }
        return null;
    }

    public t T() {
        return this.f58779a;
    }

    public boolean U(String str) {
        m mVar = this.f58779a;
        return mVar != null && mVar.N().equals(str);
    }

    public final t V() {
        return this.f58779a;
    }

    public m W() {
        t tVarX = this;
        do {
            tVarX = tVarX.X();
            if (tVarX == null) {
                return null;
            }
        } while (!(tVarX instanceof m));
        return (m) tVarX;
    }

    public t X() {
        if (this.f58779a != null && l0() > 0) {
            return this.f58779a.w().get(this.f58780b - 1);
        }
        return null;
    }

    public void Y() {
        m mVar = this.f58779a;
        if (mVar != null) {
            mVar.Z(this);
        }
    }

    protected void Z(t tVar) {
        zi0.b.c(tVar.f58779a == this);
        m mVar = (m) this;
        if (mVar.Z0()) {
            w().remove(tVar.f58780b);
        } else {
            w().remove(tVar);
        }
        mVar.f1();
        tVar.f58779a = null;
    }

    public String a(String str) {
        zi0.b.g(str);
        return (C() && i().t(str)) ? aj0.t.x(j(), i().p(str)) : "";
    }

    protected void b(int i11, t... tVarArr) {
        zi0.b.i(tVarArr);
        if (tVarArr.length == 0) {
            return;
        }
        List<t> listW = w();
        t tVarT = tVarArr[0].T();
        if (tVarT != null && tVarT.n() == tVarArr.length) {
            List<t> listW2 = tVarT.w();
            int length = tVarArr.length;
            while (true) {
                int i12 = length - 1;
                if (length <= 0) {
                    tVarT.v();
                    listW.addAll(i11, Arrays.asList(tVarArr));
                    int length2 = tVarArr.length;
                    while (true) {
                        int i13 = length2 - 1;
                        if (length2 <= 0) {
                            ((m) this).f1();
                            return;
                        } else {
                            tVarArr[i13].f58779a = (m) this;
                            length2 = i13;
                        }
                    }
                } else if (tVarArr[i12] != listW2.get(i12)) {
                    break;
                } else {
                    length = i12;
                }
            }
        }
        zi0.b.e(tVarArr);
        for (t tVar : tVarArr) {
            c0(tVar);
        }
        listW.addAll(i11, Arrays.asList(tVarArr));
        ((m) this).f1();
    }

    public String c(String str) {
        zi0.b.i(str);
        if (!C()) {
            return "";
        }
        String strP = i().p(str);
        return strP.length() > 0 ? strP : str.startsWith("abs:") ? a(str.substring(4)) : "";
    }

    protected void c0(t tVar) {
        tVar.j0(this);
    }

    public t d(String str, String str2) {
        f fVarR = R();
        i().J((fVarR != null ? fVarR.J1().n() : org.jsoup.parser.q.f58933c).b(str), str2);
        return this;
    }

    protected void e0(t tVar, t tVar2) {
        zi0.b.c(tVar.f58779a == this);
        zi0.b.i(tVar2);
        if (tVar == tVar2) {
            return;
        }
        m mVar = tVar2.f58779a;
        if (mVar != null) {
            mVar.Z(tVar2);
        }
        int iL0 = tVar.l0();
        w().set(iL0, tVar2);
        tVar2.f58779a = (m) this;
        tVar2.k0(iL0);
        tVar.f58779a = null;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public void f0(t tVar) {
        zi0.b.i(tVar);
        if (this.f58779a == null) {
            this.f58779a = tVar.f58779a;
        }
        zi0.b.i(this.f58779a);
        this.f58779a.e0(this, tVar);
    }

    public void g0(String str) {
        zi0.b.i(str);
        t(str);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public abstract b i();

    public abstract String j();

    protected void j0(t tVar) {
        zi0.b.i(tVar);
        m mVar = this.f58779a;
        if (mVar != null) {
            mVar.Z(this);
        }
        this.f58779a = (m) tVar;
    }

    protected void k0(int i11) {
        this.f58780b = i11;
    }

    public t l(t tVar) {
        zi0.b.i(tVar);
        zi0.b.i(this.f58779a);
        if (tVar.f58779a == this.f58779a) {
            tVar.Y();
        }
        this.f58779a.b(l0(), tVar);
        return this;
    }

    public int l0() {
        m mVar = this.f58779a;
        if (mVar != null && !mVar.f58762e.f58764a) {
            mVar.n1();
        }
        return this.f58780b;
    }

    public t m(int i11) {
        return w().get(i11);
    }

    public List<t> m0() {
        m mVar = this.f58779a;
        if (mVar == null) {
            return Collections.EMPTY_LIST;
        }
        List<t> listW = mVar.w();
        ArrayList arrayList = new ArrayList(listW.size() - 1);
        for (t tVar : listW) {
            if (tVar != this) {
                arrayList.add(tVar);
            }
        }
        return arrayList;
    }

    public abstract int n();

    public List<t> o() {
        if (n() == 0) {
            return f58778c;
        }
        List<t> listW = w();
        ArrayList arrayList = new ArrayList(listW.size());
        arrayList.addAll(listW);
        return Collections.unmodifiableList(arrayList);
    }

    public t p() {
        if (C()) {
            Iterator<a> it = i().iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
        }
        return this;
    }

    @Override // 
    public t q() {
        t tVarR = r(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(tVarR);
        while (!linkedList.isEmpty()) {
            t tVar = (t) linkedList.remove();
            int iN = tVar.n();
            for (int i11 = 0; i11 < iN; i11++) {
                List<t> listW = tVar.w();
                t tVarR2 = listW.get(i11).r(tVar);
                listW.set(i11, tVarR2);
                linkedList.add(tVarR2);
            }
        }
        return tVarR;
    }

    public t q0(cj0.h hVar) {
        zi0.b.i(hVar);
        hVar.b(this);
        return this;
    }

    protected t r(t tVar) {
        f fVarR;
        try {
            t tVar2 = (t) super.clone();
            tVar2.f58779a = (m) tVar;
            tVar2.f58780b = tVar == null ? 0 : l0();
            if (tVar == null && !(this instanceof f) && (fVarR = R()) != null) {
                f fVarR1 = fVarR.r1();
                tVar2.f58779a = fVarR1;
                fVarR1.w().add(tVar2);
            }
            return tVar2;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    protected abstract void t(String str);

    public String toString() {
        return O();
    }

    public abstract t v();

    protected abstract List<t> w();

    public t x() {
        if (n() == 0) {
            return null;
        }
        return w().get(0);
    }

    public t y() {
        m mVar = this.f58779a;
        return mVar != null ? mVar.x() : this;
    }
}
