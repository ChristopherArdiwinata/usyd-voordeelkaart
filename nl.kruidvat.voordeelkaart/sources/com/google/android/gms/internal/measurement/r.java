package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class r implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f15620b;

    r(t tVar) {
        Objects.requireNonNull(tVar);
        this.f15620b = tVar;
        this.f15619a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15619a < this.f15620b.a().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String strA = this.f15620b.a();
        int i11 = this.f15619a;
        if (i11 >= strA.length()) {
            throw new NoSuchElementException();
        }
        this.f15619a = i11 + 1;
        return new t(String.valueOf(i11));
    }
}
