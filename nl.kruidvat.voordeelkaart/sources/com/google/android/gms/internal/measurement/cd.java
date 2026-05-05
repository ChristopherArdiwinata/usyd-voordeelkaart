package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
class cd extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f15257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f15259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile bd f15261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f15262f;

    /* synthetic */ cd(byte[] bArr) {
        Map map = Collections.EMPTY_MAP;
        this.f15259c = map;
        this.f15262f = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final Object h(int i11) {
        j();
        Object value = ((zc) this.f15257a[i11]).getValue();
        Object[] objArr = this.f15257a;
        System.arraycopy(objArr, i11 + 1, objArr, i11, (this.f15258b - i11) - 1);
        this.f15258b--;
        if (!this.f15259c.isEmpty()) {
            Iterator it = q().entrySet().iterator();
            Object[] objArr2 = this.f15257a;
            int i12 = this.f15258b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i12] = new zc(this, (Comparable) entry.getKey(), entry.getValue());
            this.f15258b++;
            it.remove();
        }
        return value;
    }

    private final int o(Comparable comparable) {
        int i11 = this.f15258b;
        int i12 = i11 - 1;
        int i13 = 0;
        if (i12 >= 0) {
            int iCompareTo = comparable.compareTo(((zc) this.f15257a[i12]).a());
            if (iCompareTo > 0) {
                return -(i11 + 1);
            }
            if (iCompareTo == 0) {
                return i12;
            }
        }
        while (i13 <= i12) {
            int i14 = (i13 + i12) / 2;
            int iCompareTo2 = comparable.compareTo(((zc) this.f15257a[i14]).a());
            if (iCompareTo2 < 0) {
                i12 = i14 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i14;
                }
                i13 = i14 + 1;
            }
        }
        return -(i13 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void j() {
        if (this.f15260d) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap q() {
        j();
        if (this.f15259c.isEmpty() && !(this.f15259c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f15259c = treeMap;
            this.f15262f = treeMap.descendingMap();
        }
        return (SortedMap) this.f15259c;
    }

    public void b() {
        if (this.f15260d) {
            return;
        }
        this.f15259c = this.f15259c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f15259c);
        this.f15262f = this.f15262f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f15262f);
        this.f15260d = true;
    }

    public final boolean c() {
        return this.f15260d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        j();
        if (this.f15258b != 0) {
            this.f15257a = null;
            this.f15258b = 0;
        }
        if (this.f15259c.isEmpty()) {
            return;
        }
        this.f15259c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return o(comparable) >= 0 || this.f15259c.containsKey(comparable);
    }

    public final int d() {
        return this.f15258b;
    }

    public final Map.Entry e(int i11) {
        if (i11 < this.f15258b) {
            return (zc) this.f15257a[i11];
        }
        throw new ArrayIndexOutOfBoundsException(i11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f15261e == null) {
            this.f15261e = new bd(this, null);
        }
        return this.f15261e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd)) {
            return super.equals(obj);
        }
        cd cdVar = (cd) obj;
        int size = size();
        if (size != cdVar.size()) {
            return false;
        }
        int i11 = this.f15258b;
        if (i11 != cdVar.f15258b) {
            return entrySet().equals(cdVar.entrySet());
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!e(i12).equals(cdVar.e(i12))) {
                return false;
            }
        }
        if (i11 != size) {
            return this.f15259c.equals(cdVar.f15259c);
        }
        return true;
    }

    public final Iterable f() {
        return this.f15259c.isEmpty() ? Collections.EMPTY_SET : this.f15259c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        j();
        int iO = o(comparable);
        if (iO >= 0) {
            return ((zc) this.f15257a[iO]).setValue(obj);
        }
        j();
        if (this.f15257a == null) {
            this.f15257a = new Object[16];
        }
        int i11 = -(iO + 1);
        if (i11 >= 16) {
            return q().put(comparable, obj);
        }
        if (this.f15258b == 16) {
            zc zcVar = (zc) this.f15257a[15];
            this.f15258b = 15;
            q().put(zcVar.a(), zcVar.getValue());
        }
        Object[] objArr = this.f15257a;
        int length = objArr.length;
        System.arraycopy(objArr, i11, objArr, i11 + 1, 15 - i11);
        this.f15257a[i11] = new zc(this, comparable, obj);
        this.f15258b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iO = o(comparable);
        return iO >= 0 ? ((zc) this.f15257a[iO]).getValue() : this.f15259c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i11 = this.f15258b;
        int iHashCode = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode += this.f15257a[i12].hashCode();
        }
        return this.f15259c.size() > 0 ? iHashCode + this.f15259c.hashCode() : iHashCode;
    }

    final /* synthetic */ Object[] k() {
        return this.f15257a;
    }

    final /* synthetic */ int l() {
        return this.f15258b;
    }

    final /* synthetic */ Map m() {
        return this.f15259c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int iO = o(comparable);
        if (iO >= 0) {
            return h(iO);
        }
        if (this.f15259c.isEmpty()) {
            return null;
        }
        return this.f15259c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f15258b + this.f15259c.size();
    }
}
