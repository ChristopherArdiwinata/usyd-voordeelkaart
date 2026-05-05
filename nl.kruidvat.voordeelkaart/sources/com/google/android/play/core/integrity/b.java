package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t f18625b;

    b() {
    }

    @Override // com.google.android.play.core.integrity.m
    final m a(t tVar) {
        this.f18625b = tVar;
        return this;
    }

    @Override // com.google.android.play.core.integrity.m
    final m b(String str) {
        this.f18624a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.m
    final n c() {
        t tVar;
        String str = this.f18624a;
        if (str != null && (tVar = this.f18625b) != null) {
            return new n(str, tVar);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18624a == null) {
            sb2.append(" token");
        }
        if (this.f18625b == null) {
            sb2.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
