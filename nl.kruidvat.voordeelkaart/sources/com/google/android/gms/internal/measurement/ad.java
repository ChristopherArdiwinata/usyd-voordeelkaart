package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ad implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f15221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ cd f15222d;

    /* synthetic */ ad(cd cdVar, byte[] bArr) {
        Objects.requireNonNull(cdVar);
        this.f15222d = cdVar;
        this.f15219a = -1;
    }

    private final Iterator a() {
        if (this.f15221c == null) {
            this.f15221c = this.f15222d.m().entrySet().iterator();
        }
        return this.f15221c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i11 = this.f15219a + 1;
        cd cdVar = this.f15222d;
        if (i11 >= cdVar.l()) {
            return !cdVar.m().isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f15220b = true;
        int i11 = this.f15219a + 1;
        this.f15219a = i11;
        cd cdVar = this.f15222d;
        return i11 < cdVar.l() ? (zc) cdVar.k()[i11] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f15220b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f15220b = false;
        cd cdVar = this.f15222d;
        cdVar.j();
        int i11 = this.f15219a;
        if (i11 >= cdVar.l()) {
            a().remove();
        } else {
            this.f15219a = i11 - 1;
            cdVar.h(i11);
        }
    }
}
