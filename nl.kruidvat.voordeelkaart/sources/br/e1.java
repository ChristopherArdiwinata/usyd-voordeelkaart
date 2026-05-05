package br;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class e1 extends j0 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f10723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f10724b;

    e1(Object obj, Object obj2) {
        this.f10723a = obj;
        this.f10724b = obj2;
    }

    @Override // br.j0, java.util.Map.Entry
    public final Object getKey() {
        return this.f10723a;
    }

    @Override // br.j0, java.util.Map.Entry
    public final Object getValue() {
        return this.f10724b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
