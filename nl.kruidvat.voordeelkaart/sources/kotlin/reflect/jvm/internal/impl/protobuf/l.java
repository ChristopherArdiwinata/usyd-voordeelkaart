package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes5.dex */
public class l extends AbstractList<String> implements RandomAccess, m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f45215b = new l().getUnmodifiableView();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Object> f45216a;

    public l() {
        this.f45216a = new ArrayList();
    }

    private static d b(Object obj) {
        return obj instanceof d ? (d) obj : obj instanceof String ? d.g((String) obj) : d.d((byte[]) obj);
    }

    private static String c(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof d ? ((d) obj).x() : i.b((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i11, String str) {
        this.f45216a.add(i11, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f45216a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        Object obj = this.f45216a.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String strX = dVar.x();
            if (dVar.m()) {
                this.f45216a.set(i11, strX);
            }
            return strX;
        }
        byte[] bArr = (byte[]) obj;
        String strB = i.b(bArr);
        if (i.a(bArr)) {
            this.f45216a.set(i11, strB);
        }
        return strB;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public String remove(int i11) {
        Object objRemove = this.f45216a.remove(i11);
        ((AbstractList) this).modCount++;
        return c(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String set(int i11, String str) {
        return c(this.f45216a.set(i11, str));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public d getByteString(int i11) {
        Object obj = this.f45216a.get(i11);
        d dVarB = b(obj);
        if (dVarB != obj) {
            this.f45216a.set(i11, dVarB);
        }
        return dVarB;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.f45216a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public m getUnmodifiableView() {
        return new u(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public void n0(d dVar) {
        this.f45216a.add(dVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f45216a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i11, Collection<? extends String> collection) {
        if (collection instanceof m) {
            collection = ((m) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f45216a.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public l(m mVar) {
        this.f45216a = new ArrayList(mVar.size());
        addAll(mVar);
    }
}
