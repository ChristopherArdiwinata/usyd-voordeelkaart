package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
final class b1<E> extends c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b1<Object> f18719d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E[] f18720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18721c;

    static {
        b1<Object> b1Var = new b1<>(new Object[0], 0);
        f18719d = b1Var;
        b1Var.makeImmutable();
    }

    private b1(E[] eArr, int i11) {
        this.f18720b = eArr;
        this.f18721c = i11;
    }

    private static <E> E[] b(int i11) {
        return (E[]) new Object[i11];
    }

    public static <E> b1<E> c() {
        return (b1<E>) f18719d;
    }

    private void d(int i11) {
        if (i11 < 0 || i11 >= this.f18721c) {
            throw new IndexOutOfBoundsException(f(i11));
        }
    }

    private String f(int i11) {
        return "Index:" + i11 + ", Size:" + this.f18721c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e11) {
        a();
        int i11 = this.f18721c;
        E[] eArr = this.f18720b;
        if (i11 == eArr.length) {
            this.f18720b = (E[]) Arrays.copyOf(eArr, ((i11 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f18720b;
        int i12 = this.f18721c;
        this.f18721c = i12 + 1;
        eArr2[i12] = e11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z.i
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b1<E> mutableCopyWithCapacity(int i11) {
        if (i11 >= this.f18721c) {
            return new b1<>(Arrays.copyOf(this.f18720b, i11), this.f18721c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i11) {
        d(i11);
        return this.f18720b[i11];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    public E remove(int i11) {
        a();
        d(i11);
        E[] eArr = this.f18720b;
        E e11 = eArr[i11];
        if (i11 < this.f18721c - 1) {
            System.arraycopy(eArr, i11 + 1, eArr, i11, (r2 - i11) - 1);
        }
        this.f18721c--;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i11, E e11) {
        a();
        d(i11);
        E[] eArr = this.f18720b;
        E e12 = eArr[i11];
        eArr[i11] = e11;
        ((AbstractList) this).modCount++;
        return e12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18721c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i11, E e11) {
        int i12;
        a();
        if (i11 >= 0 && i11 <= (i12 = this.f18721c)) {
            E[] eArr = this.f18720b;
            if (i12 < eArr.length) {
                System.arraycopy(eArr, i11, eArr, i11 + 1, i12 - i11);
            } else {
                E[] eArr2 = (E[]) b(((i12 * 3) / 2) + 1);
                System.arraycopy(this.f18720b, 0, eArr2, 0, i11);
                System.arraycopy(this.f18720b, i11, eArr2, i11 + 1, this.f18721c - i11);
                this.f18720b = eArr2;
            }
            this.f18720b[i11] = e11;
            this.f18721c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(f(i11));
    }
}
