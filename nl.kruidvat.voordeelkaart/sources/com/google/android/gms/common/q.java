package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class q extends n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final WeakReference f15117g = new WeakReference(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference f15118f;

    q(byte[] bArr) {
        super(bArr);
        this.f15118f = f15117g;
    }

    @Override // com.google.android.gms.common.n
    final byte[] C() {
        byte[] bArrU3;
        synchronized (this) {
            try {
                bArrU3 = (byte[]) this.f15118f.get();
                if (bArrU3 == null) {
                    bArrU3 = u3();
                    this.f15118f = new WeakReference(bArrU3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrU3;
    }

    protected abstract byte[] u3();
}
