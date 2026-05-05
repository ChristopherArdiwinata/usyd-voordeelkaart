package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.a;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k extends a.AbstractC0261a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f18649b;

    k() {
    }

    @Override // com.google.android.play.core.integrity.a.AbstractC0261a
    public final a a() {
        String str = this.f18648a;
        if (str == null) {
            throw new IllegalStateException("Missing required properties: nonce");
        }
        vs.g gVar = null;
        return new l(str, this.f18649b, gVar, gVar);
    }

    @Override // com.google.android.play.core.integrity.a.AbstractC0261a
    public final a.AbstractC0261a b(long j11) {
        this.f18649b = Long.valueOf(j11);
        return this;
    }

    @Override // com.google.android.play.core.integrity.a.AbstractC0261a
    public final a.AbstractC0261a c(String str) {
        if (str == null) {
            throw new NullPointerException("Null nonce");
        }
        this.f18648a = str;
        return this;
    }
}
