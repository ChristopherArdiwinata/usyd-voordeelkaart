package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
public class i0 extends c<String> implements j0, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0 f20343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final j0 f20344d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Object> f20345b;

    static {
        i0 i0Var = new i0(false);
        f20343c = i0Var;
        f20344d = i0Var;
    }

    private i0(boolean z11) {
        super(z11);
        this.f20345b = Collections.EMPTY_LIST;
    }

    private static String c(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof i ? ((i) obj).K() : b0.j((byte[]) obj);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, String str) {
        a();
        this.f20345b.add(i11, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        a();
        this.f20345b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        Object obj = this.f20345b.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            String strK = iVar.K();
            if (iVar.t()) {
                this.f20345b.set(i11, strK);
            }
            return strK;
        }
        byte[] bArr = (byte[]) obj;
        String strJ = b0.j(bArr);
        if (b0.g(bArr)) {
            this.f20345b.set(i11, strJ);
        }
        return strJ;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.protobuf.b0.i, com.google.protobuf.b0.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public i0 mutableCopyWithCapacity2(int i11) {
        if (i11 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i11);
        arrayList.addAll(this.f20345b);
        return new i0((ArrayList<Object>) arrayList);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String remove(int i11) {
        a();
        Object objRemove = this.f20345b.remove(i11);
        ((AbstractList) this).modCount++;
        return c(objRemove);
    }

    @Override // com.google.protobuf.j0
    public Object getRaw(int i11) {
        return this.f20345b.get(i11);
    }

    @Override // com.google.protobuf.j0
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.f20345b);
    }

    @Override // com.google.protobuf.j0
    public j0 getUnmodifiableView() {
        return isModifiable() ? new w1(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public String set(int i11, String str) {
        a();
        return c(this.f20345b.set(i11, str));
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.protobuf.c, com.google.protobuf.b0.i
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20345b.size();
    }

    @Override // com.google.protobuf.j0
    public void z(i iVar) {
        a();
        this.f20345b.add(iVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i11, Collection<? extends String> collection) {
        a();
        if (collection instanceof j0) {
            collection = ((j0) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f20345b.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public i0(int i11) {
        this((ArrayList<Object>) new ArrayList(i11));
    }

    private i0(ArrayList<Object> arrayList) {
        this.f20345b = arrayList;
    }
}
