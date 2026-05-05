package yt;

import jt.y;

/* JADX INFO: compiled from: SecretBytes.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f91207a;

    private b(a aVar) {
        this.f91207a = aVar;
    }

    public static b a(byte[] bArr, y yVar) {
        if (yVar != null) {
            return new b(a.a(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public int b() {
        return this.f91207a.c();
    }
}
