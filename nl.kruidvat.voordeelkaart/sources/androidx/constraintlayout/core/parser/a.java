package androidx.constraintlayout.core.parser;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: CLContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<b> f5309f;

    public a(char[] cArr) {
        super(cArr);
        this.f5309f = new ArrayList<>();
    }

    public int B(String str) throws CLParsingException {
        b bVarT = t(str);
        if (bVarT != null) {
            return bVarT.d();
        }
        throw new CLParsingException("no int found for key <" + str + ">, found [" + bVarT.j() + "] : " + bVarT, this);
    }

    public d C(String str) throws CLParsingException {
        b bVarT = t(str);
        if (bVarT instanceof d) {
            return (d) bVarT;
        }
        throw new CLParsingException("no object found for key <" + str + ">, found [" + bVarT.j() + "] : " + bVarT, this);
    }

    public d D(String str) {
        b bVarG = G(str);
        if (bVarG instanceof d) {
            return (d) bVarG;
        }
        return null;
    }

    public b F(int i11) {
        if (i11 < 0 || i11 >= this.f5309f.size()) {
            return null;
        }
        return this.f5309f.get(i11);
    }

    public b G(String str) {
        Iterator<b> it = this.f5309f.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.b().equals(str)) {
                return cVar.U();
            }
        }
        return null;
    }

    public String H(int i11) throws CLParsingException {
        b bVarR = r(i11);
        if (bVarR instanceof s6.c) {
            return bVarR.b();
        }
        throw new CLParsingException("no string at index " + i11, this);
    }

    public String J(String str) throws CLParsingException {
        b bVarT = t(str);
        if (bVarT instanceof s6.c) {
            return bVarT.b();
        }
        throw new CLParsingException("no string found for key <" + str + ">, found [" + (bVarT != null ? bVarT.j() : null) + "] : " + bVarT, this);
    }

    public String K(int i11) {
        b bVarF = F(i11);
        if (bVarF instanceof s6.c) {
            return bVarF.b();
        }
        return null;
    }

    public String L(String str) {
        b bVarG = G(str);
        if (bVarG instanceof s6.c) {
            return bVarG.b();
        }
        return null;
    }

    public boolean M(String str) {
        for (b bVar : this.f5309f) {
            if ((bVar instanceof c) && ((c) bVar).b().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<String> N() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (b bVar : this.f5309f) {
            if (bVar instanceof c) {
                arrayList.add(((c) bVar).b());
            }
        }
        return arrayList;
    }

    public void O(String str, b bVar) {
        Iterator<b> it = this.f5309f.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.b().equals(str)) {
                cVar.V(bVar);
                return;
            }
        }
        this.f5309f.add((c) c.R(str, bVar));
    }

    public void P(String str, float f11) {
        O(str, new s6.b(f11));
    }

    public void Q(String str, String str2) {
        s6.c cVar = new s6.c(str2.toCharArray());
        cVar.o(0L);
        cVar.n(str2.length() - 1);
        O(str, cVar);
    }

    public void clear() {
        this.f5309f.clear();
    }

    @Override // androidx.constraintlayout.core.parser.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f5309f.equals(((a) obj).f5309f);
        }
        return false;
    }

    public float getFloat(int i11) throws CLParsingException {
        b bVarR = r(i11);
        if (bVarR != null) {
            return bVarR.c();
        }
        throw new CLParsingException("no float at index " + i11, this);
    }

    public int getInt(int i11) throws CLParsingException {
        b bVarR = r(i11);
        if (bVarR != null) {
            return bVarR.d();
        }
        throw new CLParsingException("no int at index " + i11, this);
    }

    @Override // androidx.constraintlayout.core.parser.b
    public int hashCode() {
        return Objects.hash(this.f5309f, Integer.valueOf(super.hashCode()));
    }

    public void p(b bVar) {
        this.f5309f.add(bVar);
        if (e.f5318a) {
            System.out.println("added element " + bVar + " to " + this);
        }
    }

    @Override // androidx.constraintlayout.core.parser.b
    @NonNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a a() {
        a aVar = (a) super.a();
        ArrayList<b> arrayList = new ArrayList<>(this.f5309f.size());
        Iterator<b> it = this.f5309f.iterator();
        while (it.hasNext()) {
            b bVarClone = it.next().a();
            bVarClone.m(aVar);
            arrayList.add(bVarClone);
        }
        aVar.f5309f = arrayList;
        return aVar;
    }

    public b r(int i11) throws CLParsingException {
        if (i11 >= 0 && i11 < this.f5309f.size()) {
            return this.f5309f.get(i11);
        }
        throw new CLParsingException("no element at index " + i11, this);
    }

    public int size() {
        return this.f5309f.size();
    }

    public b t(String str) throws CLParsingException {
        Iterator<b> it = this.f5309f.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.b().equals(str)) {
                return cVar.U();
            }
        }
        throw new CLParsingException("no element for key <" + str + ">", this);
    }

    @Override // androidx.constraintlayout.core.parser.b
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (b bVar : this.f5309f) {
            if (sb2.length() > 0) {
                sb2.append("; ");
            }
            sb2.append(bVar);
        }
        return super.toString() + " = <" + ((Object) sb2) + " >";
    }

    public s6.a v(String str) throws CLParsingException {
        b bVarT = t(str);
        if (bVarT instanceof s6.a) {
            return (s6.a) bVarT;
        }
        throw new CLParsingException("no array found for key <" + str + ">, found [" + bVarT.j() + "] : " + bVarT, this);
    }

    public s6.a w(String str) {
        b bVarG = G(str);
        if (bVarG instanceof s6.a) {
            return (s6.a) bVarG;
        }
        return null;
    }

    public float x(String str) throws CLParsingException {
        b bVarT = t(str);
        if (bVarT != null) {
            return bVarT.c();
        }
        throw new CLParsingException("no float found for key <" + str + ">, found [" + bVarT.j() + "] : " + bVarT, this);
    }

    public float y(String str) {
        b bVarG = G(str);
        if (bVarG instanceof s6.b) {
            return bVarG.c();
        }
        return Float.NaN;
    }
}
