package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import kq.q1;
import kq.r1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class n extends q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15112a;

    protected n(byte[] bArr) {
        kq.q.a(bArr.length == 25);
        this.f15112a = Arrays.hashCode(bArr);
    }

    protected static byte[] t3(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e11) {
            throw new AssertionError(e11);
        }
    }

    abstract byte[] C();

    public final boolean equals(Object obj) {
        sq.b bVarG;
        if (!(obj instanceof r1)) {
            return false;
        }
        try {
            r1 r1Var = (r1) obj;
            if (r1Var.f() == this.f15112a && (bVarG = r1Var.g()) != null) {
                return Arrays.equals(C(), (byte[]) sq.d.C(bVarG));
            }
            return false;
        } catch (RemoteException e11) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            return false;
        }
    }

    @Override // kq.r1
    public final int f() {
        return this.f15112a;
    }

    @Override // kq.r1
    public final sq.b g() {
        return sq.d.t3(C());
    }

    public final int hashCode() {
        return this.f15112a;
    }
}
