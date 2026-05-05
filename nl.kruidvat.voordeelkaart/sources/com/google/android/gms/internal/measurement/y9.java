package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class y9 extends z9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ fa f15773c;

    y9(fa faVar) {
        Objects.requireNonNull(faVar);
        this.f15773c = faVar;
        this.f15771a = 0;
        this.f15772b = faVar.c();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15771a < this.f15772b;
    }

    @Override // com.google.android.gms.internal.measurement.ba
    public final byte zza() {
        int i11 = this.f15771a;
        if (i11 >= this.f15772b) {
            throw new NoSuchElementException();
        }
        this.f15771a = i11 + 1;
        return this.f15773c.b(i11);
    }
}
