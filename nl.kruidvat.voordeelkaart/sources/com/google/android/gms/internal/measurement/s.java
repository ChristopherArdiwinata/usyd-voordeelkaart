package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f15645b;

    s(t tVar) {
        Objects.requireNonNull(tVar);
        this.f15645b = tVar;
        this.f15644a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15644a < this.f15645b.a().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        t tVar = this.f15645b;
        String strA = tVar.a();
        int i11 = this.f15644a;
        if (i11 >= strA.length()) {
            throw new NoSuchElementException();
        }
        this.f15644a = i11 + 1;
        return new t(String.valueOf(tVar.a().charAt(i11)));
    }
}
