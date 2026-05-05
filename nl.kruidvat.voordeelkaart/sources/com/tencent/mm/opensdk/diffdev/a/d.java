package com.tencent.mm.opensdk.diffdev.a;

/* JADX INFO: loaded from: classes5.dex */
public enum d {
    UUID_EXPIRED(402),
    UUID_CANCELED(403),
    UUID_SCANED(404),
    UUID_CONFIRM(405),
    UUID_KEEP_CONNECT(408),
    UUID_ERROR(500);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21623a;

    d(int i11) {
        this.f21623a = i11;
    }

    public int a() {
        return this.f21623a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "UUIDStatusCode:" + this.f21623a;
    }
}
