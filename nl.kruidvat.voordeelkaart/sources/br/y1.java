package br;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class y1 extends i1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ z1 f11322d;

    y1(z1 z1Var) {
        this.f11322d = z1Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        t.a(i11, this.f11322d.f11361e, "index");
        int i12 = i11 + i11;
        Object obj = this.f11322d.f11360d[i12];
        Objects.requireNonNull(obj);
        Object obj2 = this.f11322d.f11360d[i12 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11322d.f11361e;
    }
}
