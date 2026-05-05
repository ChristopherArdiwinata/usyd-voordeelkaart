package org.jsoup.nodes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.jsoup.nodes.f;
import org.jsoup.nodes.y;

/* JADX INFO: compiled from: Attributes.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements Iterable<org.jsoup.nodes.a>, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f58736a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String[] f58737b = new String[3];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f58738c = new Object[3];

    /* JADX INFO: compiled from: Attributes.java */
    class a implements Iterator<org.jsoup.nodes.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f58740b = 0;

        a() {
            this.f58739a = b.this.f58736a;
        }

        private void a() {
            if (b.this.f58736a != this.f58739a) {
                throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public org.jsoup.nodes.a next() {
            a();
            int i11 = this.f58740b;
            b bVar = b.this;
            if (i11 >= bVar.f58736a) {
                throw new NoSuchElementException();
            }
            String str = bVar.f58737b[i11];
            b bVar2 = b.this;
            org.jsoup.nodes.a aVar = new org.jsoup.nodes.a(str, (String) bVar2.f58738c[this.f58740b], bVar2);
            this.f58740b++;
            return aVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            while (true) {
                int i11 = this.f58740b;
                b bVar = b.this;
                if (i11 >= bVar.f58736a || !b.D(bVar.f58737b[i11])) {
                    break;
                }
                this.f58740b++;
            }
            return this.f58740b < b.this.f58736a;
        }

        @Override // java.util.Iterator
        public void remove() {
            b bVar = b.this;
            int i11 = this.f58740b - 1;
            this.f58740b = i11;
            bVar.K(i11);
            this.f58739a--;
        }
    }

    private int B(String str) {
        zi0.b.i(str);
        for (int i11 = 0; i11 < this.f58736a; i11++) {
            if (str.equalsIgnoreCase(this.f58737b[i11])) {
                return i11;
            }
        }
        return -1;
    }

    static String C(String str) {
        return '/' + str;
    }

    static boolean D(String str) {
        return str.length() > 1 && str.charAt(0) == '/';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(int i11) {
        zi0.b.b(i11 >= this.f58736a);
        int i12 = (this.f58736a - i11) - 1;
        if (i12 > 0) {
            String[] strArr = this.f58737b;
            int i13 = i11 + 1;
            System.arraycopy(strArr, i13, strArr, i11, i12);
            Object[] objArr = this.f58738c;
            System.arraycopy(objArr, i13, objArr, i11, i12);
        }
        int i14 = this.f58736a - 1;
        this.f58736a = i14;
        this.f58737b[i14] = null;
        this.f58738c[i14] = null;
    }

    private void d(String str, Object obj) {
        j(this.f58736a + 1);
        String[] strArr = this.f58737b;
        int i11 = this.f58736a;
        strArr[i11] = str;
        this.f58738c[i11] = obj;
        this.f58736a = i11 + 1;
    }

    private void j(int i11) {
        zi0.b.c(i11 >= this.f58736a);
        String[] strArr = this.f58737b;
        int length = strArr.length;
        if (length >= i11) {
            return;
        }
        int i12 = length >= 3 ? this.f58736a * 2 : 3;
        if (i11 <= i12) {
            i11 = i12;
        }
        this.f58737b = (String[]) Arrays.copyOf(strArr, i11);
        this.f58738c = Arrays.copyOf(this.f58738c, i11);
    }

    static String l(Object obj) {
        return obj == null ? "" : (String) obj;
    }

    public void F() {
        for (int i11 = 0; i11 < this.f58736a; i11++) {
            String str = this.f58737b[i11];
            if (!D(str)) {
                this.f58737b[i11] = aj0.f.a(str);
            }
        }
    }

    public b G(String str, String str2) {
        zi0.b.i(str);
        int iY = y(str);
        if (iY != -1) {
            this.f58738c[iY] = str2;
            return this;
        }
        d(str, str2);
        return this;
    }

    public b H(org.jsoup.nodes.a aVar) {
        zi0.b.i(aVar);
        G(aVar.getKey(), aVar.getValue());
        aVar.f58735c = this;
        return this;
    }

    void J(String str, String str2) {
        int iB = B(str);
        if (iB == -1) {
            d(str, str2);
            return;
        }
        this.f58738c[iB] = str2;
        if (this.f58737b[iB].equals(str)) {
            return;
        }
        this.f58737b[iB] = str;
    }

    public void L(String str) {
        int iY = y(str);
        if (iY != -1) {
            K(iY);
        }
    }

    public b M(String str, y.a aVar) {
        zi0.b.i(str);
        zi0.b.i(aVar);
        Map<String, y.a> mapQ = q();
        if (mapQ == null) {
            mapQ = new HashMap<>();
            Q("jsoup.attrs", mapQ);
        }
        mapQ.put(str, aVar);
        return this;
    }

    public y.a N(String str) {
        if (!r(str)) {
            return y.a.f58795c;
        }
        Map<String, y.a> mapQ = q();
        if (mapQ == null) {
            return y.a.f58795c;
        }
        y.a aVar = mapQ.get(str);
        return aVar != null ? aVar : y.a.f58795c;
    }

    public Object O(String str) {
        zi0.b.i(str);
        if (v()) {
            return P().get(str);
        }
        return null;
    }

    Map<String, Object> P() {
        int iY = y("/jsoup.userdata");
        if (iY != -1) {
            return (Map) this.f58738c[iY];
        }
        HashMap map = new HashMap();
        d("/jsoup.userdata", map);
        return map;
    }

    public b Q(String str, Object obj) {
        zi0.b.i(str);
        if (obj == null && !r("/jsoup.userdata")) {
            return this;
        }
        Map<String, Object> mapP = P();
        if (obj == null) {
            mapP.remove(str);
            return this;
        }
        mapP.put(str, obj);
        return this;
    }

    public b b(String str, String str2) {
        d(str, str2);
        return this;
    }

    public void c(b bVar) {
        int size = bVar.size();
        if (size == 0) {
            return;
        }
        j(this.f58736a + size);
        boolean z11 = this.f58736a != 0;
        for (org.jsoup.nodes.a aVar : bVar) {
            if (z11) {
                H(aVar);
            } else {
                d(aVar.getKey(), aVar.getValue());
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f58736a != bVar.f58736a) {
            return false;
        }
        for (int i11 = 0; i11 < this.f58736a; i11++) {
            int iY = bVar.y(this.f58737b[i11]);
            if (iY == -1 || !Objects.equals(this.f58738c[i11], bVar.f58738c[iY])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return (((this.f58736a * 31) + Arrays.hashCode(this.f58737b)) * 31) + Arrays.hashCode(this.f58738c);
    }

    public List<org.jsoup.nodes.a> i() {
        ArrayList arrayList = new ArrayList(this.f58736a);
        for (int i11 = 0; i11 < this.f58736a; i11++) {
            String str = this.f58737b[i11];
            if (!D(str)) {
                arrayList.add(new org.jsoup.nodes.a(str, (String) this.f58738c[i11], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<org.jsoup.nodes.a> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public b clone() {
        try {
            b bVar = (b) super.clone();
            bVar.f58736a = this.f58736a;
            bVar.f58737b = (String[]) Arrays.copyOf(this.f58737b, this.f58736a);
            bVar.f58738c = Arrays.copyOf(this.f58738c, this.f58736a);
            int iY = y("/jsoup.userdata");
            if (iY != -1) {
                this.f58738c[iY] = new HashMap((Map) this.f58738c[iY]);
            }
            return bVar;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    public int n(org.jsoup.parser.q qVar) {
        int i11 = 0;
        if (this.f58736a == 0) {
            return 0;
        }
        boolean zE = qVar.e();
        int i12 = 0;
        while (i11 < this.f58736a) {
            String str = this.f58737b[i11];
            i11++;
            int i13 = i11;
            while (i13 < this.f58736a) {
                if ((zE && str.equals(this.f58737b[i13])) || (!zE && str.equalsIgnoreCase(this.f58737b[i13]))) {
                    i12++;
                    K(i13);
                    i13--;
                }
                i13++;
            }
        }
        return i12;
    }

    public String o(String str) {
        int iY = y(str);
        return iY == -1 ? "" : l(this.f58738c[iY]);
    }

    public String p(String str) {
        int iB = B(str);
        return iB == -1 ? "" : l(this.f58738c[iB]);
    }

    Map<String, y.a> q() {
        return (Map) O("jsoup.attrs");
    }

    public boolean r(String str) {
        return y(str) != -1;
    }

    public int size() {
        if (this.f58736a == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f58736a; i12++) {
            if (!D(this.f58737b[i12])) {
                i11++;
            }
        }
        return i11;
    }

    public boolean t(String str) {
        return B(str) != -1;
    }

    public String toString() {
        return w();
    }

    boolean v() {
        return r("/jsoup.userdata");
    }

    public String w() {
        StringBuilder sbE = aj0.t.e();
        x(aj0.g.d(sbE), new f.a());
        return aj0.t.v(sbE);
    }

    final void x(aj0.g gVar, f.a aVar) {
        String strC;
        int i11 = this.f58736a;
        for (int i12 = 0; i12 < i11; i12++) {
            String str = this.f58737b[i12];
            if (!D(str) && (strC = org.jsoup.nodes.a.c(str, aVar.m())) != null) {
                org.jsoup.nodes.a.k(strC, (String) this.f58738c[i12], gVar.a(' '), aVar);
            }
        }
    }

    int y(String str) {
        zi0.b.i(str);
        for (int i11 = 0; i11 < this.f58736a; i11++) {
            if (str.equals(this.f58737b[i11])) {
                return i11;
            }
        }
        return -1;
    }
}
