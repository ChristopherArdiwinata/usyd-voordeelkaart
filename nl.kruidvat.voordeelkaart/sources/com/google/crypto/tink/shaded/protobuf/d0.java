package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
public class d0 extends c<String> implements e0, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d0 f18735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f18736d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Object> f18737b;

    static {
        d0 d0Var = new d0();
        f18735c = d0Var;
        d0Var.makeImmutable();
        f18736d = d0Var;
    }

    public d0() {
        this(10);
    }

    private static String c(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof h ? ((h) obj).A() : z.j((byte[]) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public void T0(h hVar) {
        a();
        this.f18737b.add(hVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, String str) {
        a();
        this.f18737b.add(i11, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        a();
        this.f18737b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        Object obj = this.f18737b.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            String strA = hVar.A();
            if (hVar.l()) {
                this.f18737b.set(i11, strA);
            }
            return strA;
        }
        byte[] bArr = (byte[]) obj;
        String strJ = z.j(bArr);
        if (z.g(bArr)) {
            this.f18737b.set(i11, strJ);
        }
        return strJ;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z.i
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public d0 mutableCopyWithCapacity(int i11) {
        if (i11 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i11);
        arrayList.addAll(this.f18737b);
        return new d0((ArrayList<Object>) arrayList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String remove(int i11) {
        a();
        Object objRemove = this.f18737b.remove(i11);
        ((AbstractList) this).modCount++;
        return c(objRemove);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public Object getRaw(int i11) {
        return this.f18737b.get(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.f18737b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public e0 getUnmodifiableView() {
        return isModifiable() ? new n1(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public String set(int i11, String str) {
        a();
        return c(this.f18737b.set(i11, str));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, com.google.crypto.tink.shaded.protobuf.z.i
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18737b.size();
    }

    public d0(int i11) {
        this((ArrayList<Object>) new ArrayList(i11));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i11, Collection<? extends String> collection) {
        a();
        if (collection instanceof e0) {
            collection = ((e0) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f18737b.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    private d0(ArrayList<Object> arrayList) {
        this.f18737b = arrayList;
    }
}
