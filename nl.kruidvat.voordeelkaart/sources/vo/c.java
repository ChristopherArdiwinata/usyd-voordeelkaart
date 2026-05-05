package vo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BeanPropertyMap.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements Iterable<uo.u>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final boolean f81395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f81396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f81397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f81398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object[] f81399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final uo.u[] f81400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<String, List<ro.w>> f81401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<String, String> f81402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Locale f81403i;

    public c(boolean z11, Collection<uo.u> collection, Map<String, List<ro.w>> map, Locale locale) {
        this.f81395a = z11;
        this.f81400f = (uo.u[]) collection.toArray(new uo.u[collection.size()]);
        this.f81401g = map;
        this.f81403i = locale;
        this.f81402h = a(map, z11, locale);
        q(collection);
    }

    private Map<String, String> a(Map<String, List<ro.w>> map, boolean z11, Locale locale) {
        if (map == null || map.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, List<ro.w>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (z11) {
                key = key.toLowerCase(locale);
            }
            Iterator<ro.w> it = entry.getValue().iterator();
            while (it.hasNext()) {
                String strC = it.next().c();
                if (z11) {
                    strC = strC.toLowerCase(locale);
                }
                map2.put(strC, key);
            }
        }
        return map2;
    }

    private final uo.u b(String str, int i11, Object obj) {
        if (obj == null) {
            return f(this.f81402h.get(str));
        }
        int i12 = this.f81396b + 1;
        int i13 = ((i11 >> 1) + i12) << 1;
        Object obj2 = this.f81399e[i13];
        if (str.equals(obj2)) {
            return (uo.u) this.f81399e[i13 + 1];
        }
        if (obj2 != null) {
            int i14 = (i12 + (i12 >> 1)) << 1;
            int i15 = this.f81398d + i14;
            while (i14 < i15) {
                Object obj3 = this.f81399e[i14];
                if (obj3 == str || str.equals(obj3)) {
                    return (uo.u) this.f81399e[i14 + 1];
                }
                i14 += 2;
            }
        }
        return f(this.f81402h.get(str));
    }

    private uo.u c(String str, int i11, Object obj) {
        int i12 = this.f81396b + 1;
        int i13 = ((i11 >> 1) + i12) << 1;
        Object obj2 = this.f81399e[i13];
        if (str.equals(obj2)) {
            return (uo.u) this.f81399e[i13 + 1];
        }
        if (obj2 == null) {
            return null;
        }
        int i14 = (i12 + (i12 >> 1)) << 1;
        int i15 = this.f81398d + i14;
        while (i14 < i15) {
            Object obj3 = this.f81399e[i14];
            if (obj3 == str || str.equals(obj3)) {
                return (uo.u) this.f81399e[i14 + 1];
            }
            i14 += 2;
        }
        return null;
    }

    private final int d(uo.u uVar) {
        int length = this.f81400f.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (this.f81400f[i11] == uVar) {
                return i11;
            }
        }
        throw new IllegalStateException("Illegal state: property '" + uVar.getName() + "' missing from _propsInOrder");
    }

    private uo.u f(String str) {
        if (str == null) {
            return null;
        }
        int iG = g(str);
        int i11 = iG << 1;
        Object obj = this.f81399e[i11];
        if (str.equals(obj)) {
            return (uo.u) this.f81399e[i11 + 1];
        }
        if (obj == null) {
            return null;
        }
        return c(str, iG, obj);
    }

    private final int g(String str) {
        return str.hashCode() & this.f81396b;
    }

    private List<uo.u> h() {
        ArrayList arrayList = new ArrayList(this.f81397c);
        int length = this.f81399e.length;
        for (int i11 = 1; i11 < length; i11 += 2) {
            uo.u uVar = (uo.u) this.f81399e[i11];
            if (uVar != null) {
                arrayList.add(uVar);
            }
        }
        return arrayList;
    }

    public static c l(to.q<?> qVar, Collection<uo.u> collection, Map<String, List<ro.w>> map, boolean z11) {
        return new c(z11, collection, map, qVar.v());
    }

    private static final int n(int i11) {
        if (i11 <= 5) {
            return 8;
        }
        if (i11 <= 12) {
            return 16;
        }
        int i12 = 32;
        while (i12 < i11 + (i11 >> 2)) {
            i12 += i12;
        }
        return i12;
    }

    public c A(uo.u uVar) {
        String strP = p(uVar);
        int length = this.f81399e.length;
        for (int i11 = 1; i11 < length; i11 += 2) {
            uo.u uVar2 = (uo.u) this.f81399e[i11];
            if (uVar2 != null && uVar2.getName().equals(strP)) {
                return new c(this, uVar, i11, d(uVar2));
            }
        }
        return new c(this, uVar, strP, g(strP));
    }

    public c B(Collection<String> collection, Collection<String> collection2) {
        if ((collection == null || collection.isEmpty()) && collection2 == null) {
            return this;
        }
        int length = this.f81400f.length;
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            uo.u uVar = this.f81400f[i11];
            if (uVar != null && !ip.o.c(uVar.getName(), collection, collection2)) {
                arrayList.add(uVar);
            }
        }
        return new c(this.f81395a, arrayList, this.f81401g, this.f81403i);
    }

    protected uo.u i(uo.u uVar, ip.s sVar) {
        ro.l<Object> lVarS;
        if (uVar == null) {
            return uVar;
        }
        uo.u uVarM = uVar.M(sVar.c(uVar.getName()));
        ro.l<Object> lVarV = uVarM.v();
        return (lVarV == null || (lVarS = lVarV.s(sVar)) == lVarV) ? uVarM : uVarM.N(lVarS);
    }

    @Override // java.lang.Iterable
    public Iterator<uo.u> iterator() {
        return h().iterator();
    }

    public c j() {
        int length = this.f81399e.length;
        int i11 = 0;
        for (int i12 = 1; i12 < length; i12 += 2) {
            uo.u uVar = (uo.u) this.f81399e[i12];
            if (uVar != null) {
                uVar.j(i11);
                i11++;
            }
        }
        return this;
    }

    public uo.u m(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot pass null property name");
        }
        if (this.f81395a) {
            str = str.toLowerCase(this.f81403i);
        }
        int iHashCode = str.hashCode() & this.f81396b;
        int i11 = iHashCode << 1;
        Object obj = this.f81399e[i11];
        return (obj == str || str.equals(obj)) ? (uo.u) this.f81399e[i11 + 1] : b(str, iHashCode, obj);
    }

    public uo.u[] o() {
        return this.f81400f;
    }

    protected final String p(uo.u uVar) {
        boolean z11 = this.f81395a;
        String name = uVar.getName();
        return z11 ? name.toLowerCase(this.f81403i) : name;
    }

    protected void q(Collection<uo.u> collection) {
        int size = collection.size();
        this.f81397c = size;
        int iN = n(size);
        this.f81396b = iN - 1;
        int i11 = (iN >> 1) + iN;
        Object[] objArrCopyOf = new Object[i11 * 2];
        int i12 = 0;
        for (uo.u uVar : collection) {
            if (uVar != null) {
                String strP = p(uVar);
                int iG = g(strP);
                int i13 = iG << 1;
                if (objArrCopyOf[i13] != null) {
                    i13 = ((iG >> 1) + iN) << 1;
                    if (objArrCopyOf[i13] != null) {
                        i13 = (i11 << 1) + i12;
                        i12 += 2;
                        if (i13 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i13] = strP;
                objArrCopyOf[i13 + 1] = uVar;
            }
        }
        this.f81399e = objArrCopyOf;
        this.f81398d = i12;
    }

    public boolean r() {
        return this.f81395a;
    }

    public int size() {
        return this.f81397c;
    }

    public void t(uo.u uVar) {
        ArrayList arrayList = new ArrayList(this.f81397c);
        String strP = p(uVar);
        int length = this.f81399e.length;
        boolean zEquals = false;
        for (int i11 = 1; i11 < length; i11 += 2) {
            Object[] objArr = this.f81399e;
            uo.u uVar2 = (uo.u) objArr[i11];
            if (uVar2 != null) {
                if (zEquals || !(zEquals = strP.equals(objArr[i11 - 1]))) {
                    arrayList.add(uVar2);
                } else {
                    this.f81400f[d(uVar2)] = null;
                }
            }
        }
        if (zEquals) {
            q(arrayList);
            return;
        }
        throw new NoSuchElementException("No entry '" + uVar.getName() + "' found, can't remove");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Properties=[");
        int i11 = 0;
        for (uo.u uVar : this) {
            int i12 = i11 + 1;
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(uVar.getName());
            sb2.append('(');
            sb2.append(uVar.getType());
            sb2.append(')');
            i11 = i12;
        }
        sb2.append(']');
        if (!this.f81401g.isEmpty()) {
            sb2.append("(aliases: ");
            sb2.append(this.f81401g);
            sb2.append(")");
        }
        return sb2.toString();
    }

    public c v(ip.s sVar) {
        if (sVar == null || sVar == ip.s.f39951a) {
            return this;
        }
        int length = this.f81400f.length;
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            uo.u uVar = this.f81400f[i11];
            if (uVar == null) {
                arrayList.add(uVar);
            } else {
                arrayList.add(i(uVar, sVar));
            }
        }
        return new c(this.f81395a, arrayList, this.f81401g, this.f81403i);
    }

    public void x(uo.u uVar, uo.u uVar2) {
        int length = this.f81399e.length;
        for (int i11 = 1; i11 < length; i11 += 2) {
            Object[] objArr = this.f81399e;
            if (objArr[i11] == uVar) {
                objArr[i11] = uVar2;
                this.f81400f[d(uVar)] = uVar2;
                return;
            }
        }
        throw new NoSuchElementException("No entry '" + uVar.getName() + "' found, can't replace");
    }

    public c y(boolean z11) {
        return this.f81395a == z11 ? this : new c(this, z11);
    }

    private c(c cVar, uo.u uVar, int i11, int i12) {
        this.f81395a = cVar.f81395a;
        this.f81403i = cVar.f81403i;
        this.f81396b = cVar.f81396b;
        this.f81397c = cVar.f81397c;
        this.f81398d = cVar.f81398d;
        this.f81401g = cVar.f81401g;
        this.f81402h = cVar.f81402h;
        Object[] objArr = cVar.f81399e;
        this.f81399e = Arrays.copyOf(objArr, objArr.length);
        uo.u[] uVarArr = cVar.f81400f;
        uo.u[] uVarArr2 = (uo.u[]) Arrays.copyOf(uVarArr, uVarArr.length);
        this.f81400f = uVarArr2;
        this.f81399e[i11] = uVar;
        uVarArr2[i12] = uVar;
    }

    private c(c cVar, uo.u uVar, String str, int i11) {
        this.f81395a = cVar.f81395a;
        this.f81403i = cVar.f81403i;
        this.f81396b = cVar.f81396b;
        this.f81397c = cVar.f81397c;
        this.f81398d = cVar.f81398d;
        this.f81401g = cVar.f81401g;
        this.f81402h = cVar.f81402h;
        Object[] objArr = cVar.f81399e;
        this.f81399e = Arrays.copyOf(objArr, objArr.length);
        uo.u[] uVarArr = cVar.f81400f;
        int length = uVarArr.length;
        uo.u[] uVarArr2 = (uo.u[]) Arrays.copyOf(uVarArr, length + 1);
        this.f81400f = uVarArr2;
        uVarArr2[length] = uVar;
        int i12 = this.f81396b + 1;
        int i13 = i11 << 1;
        Object[] objArr2 = this.f81399e;
        if (objArr2[i13] != null) {
            i13 = ((i11 >> 1) + i12) << 1;
            if (objArr2[i13] != null) {
                int i14 = this.f81398d;
                i13 = ((i12 + (i12 >> 1)) << 1) + i14;
                this.f81398d = i14 + 2;
                if (i13 >= objArr2.length) {
                    this.f81399e = Arrays.copyOf(objArr2, objArr2.length + 4);
                }
            }
        }
        Object[] objArr3 = this.f81399e;
        objArr3[i13] = str;
        objArr3[i13 + 1] = uVar;
    }

    protected c(c cVar, boolean z11) {
        this.f81395a = z11;
        this.f81403i = cVar.f81403i;
        this.f81401g = cVar.f81401g;
        this.f81402h = cVar.f81402h;
        uo.u[] uVarArr = cVar.f81400f;
        uo.u[] uVarArr2 = (uo.u[]) Arrays.copyOf(uVarArr, uVarArr.length);
        this.f81400f = uVarArr2;
        q(Arrays.asList(uVarArr2));
    }
}
