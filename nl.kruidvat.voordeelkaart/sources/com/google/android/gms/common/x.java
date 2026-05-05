package com.google.android.gms.common;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15166a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f15167b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f15168c = null;

    /* synthetic */ x(byte[] bArr) {
    }

    final x a(String str) {
        this.f15166a = str;
        return this;
    }

    final x b(boolean z11) {
        this.f15167b = Boolean.valueOf(z11);
        return this;
    }

    final x c(boolean z11) {
        this.f15168c = Boolean.valueOf(z11);
        return this;
    }

    final y d() {
        Boolean bool = this.f15167b;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (this.f15168c != null) {
            return new y(this.f15166a, bool.booleanValue(), false, false, this.f15168c.booleanValue(), false, null);
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
