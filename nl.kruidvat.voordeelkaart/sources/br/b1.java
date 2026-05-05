package br;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
class b1 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f10663a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10664b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f10665c;

    b1(int i11) {
    }

    private final void d(int i11) {
        Object[] objArr = this.f10663a;
        int length = objArr.length;
        if (length >= i11) {
            if (this.f10665c) {
                this.f10663a = (Object[]) objArr.clone();
                this.f10665c = false;
                return;
            }
            return;
        }
        int i12 = length + (length >> 1) + 1;
        if (i12 < i11) {
            int iHighestOneBit = Integer.highestOneBit(i11 - 1);
            i12 = iHighestOneBit + iHighestOneBit;
        }
        if (i12 < 0) {
            i12 = Integer.MAX_VALUE;
        }
        this.f10663a = Arrays.copyOf(objArr, i12);
        this.f10665c = false;
    }

    public final b1 b(Object obj) {
        obj.getClass();
        d(this.f10664b + 1);
        Object[] objArr = this.f10663a;
        int i11 = this.f10664b;
        this.f10664b = i11 + 1;
        objArr[i11] = obj;
        return this;
    }

    public final c1 c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            d(this.f10664b + collection.size());
            if (collection instanceof d1) {
                this.f10664b = ((d1) collection).a(this.f10663a, this.f10664b);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }
}
