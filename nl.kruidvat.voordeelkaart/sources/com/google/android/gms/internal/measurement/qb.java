package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class qb implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f15617a;

    public qb(Iterator it) {
        this.f15617a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15617a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f15617a.next();
        return entry.getValue() instanceof rb ? new pb(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f15617a.remove();
    }
}
