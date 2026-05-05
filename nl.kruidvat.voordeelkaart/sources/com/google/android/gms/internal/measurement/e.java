package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f15338b;

    e(f fVar) {
        Objects.requireNonNull(fVar);
        this.f15338b = fVar;
        this.f15337a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15337a < this.f15338b.o();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        f fVar = this.f15338b;
        if (this.f15337a < fVar.o()) {
            int i11 = this.f15337a;
            this.f15337a = i11 + 1;
            return fVar.q(i11);
        }
        int i12 = this.f15337a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 21);
        sb2.append("Out of bounds index: ");
        sb2.append(i12);
        throw new NoSuchElementException(sb2.toString());
    }
}
