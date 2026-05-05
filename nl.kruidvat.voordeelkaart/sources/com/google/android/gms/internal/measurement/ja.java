package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ja extends w9 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f15462b = Logger.getLogger(ja.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f15463c = md.f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f15464d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ka f15465a;

    private ja() {
        throw null;
    }

    public static int G(int i11) {
        return (352 - (Integer.numberOfLeadingZeros(i11) * 9)) >>> 6;
    }

    public static int a(long j11) {
        return (640 - (Long.numberOfLeadingZeros(j11) * 9)) >>> 6;
    }

    public static int b(String str) {
        int length;
        try {
            length = pd.b(str);
        } catch (od unused) {
            length = str.getBytes(nb.f15560a).length;
        }
        return G(length) + length;
    }

    public static int c(jc jcVar) {
        int iA = jcVar.a();
        return G(iA) + iA;
    }

    static int d(jc jcVar, uc ucVar) {
        int iG = ((p9) jcVar).g(ucVar);
        return G(iG) + iG;
    }

    @Deprecated
    static int g(int i11, jc jcVar, uc ucVar) {
        int iG = G(i11 << 3);
        return iG + iG + ((p9) jcVar).g(ucVar);
    }

    public abstract void A(int i11) throws IOException;

    public abstract void B(long j11) throws IOException;

    public abstract void C(long j11) throws IOException;

    public abstract void D(byte[] bArr, int i11, int i12) throws IOException;

    public abstract void E(String str) throws IOException;

    public abstract int F();

    public final void e() {
        if (F() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void f(String str, od odVar) throws IOException {
        f15462b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) odVar);
        byte[] bytes = str.getBytes(nb.f15560a);
        try {
            int length = bytes.length;
            z(length);
            D(bytes, 0, length);
        } catch (IndexOutOfBoundsException e11) {
            throw new zzll(e11);
        }
    }

    public abstract void i(int i11, int i12) throws IOException;

    public abstract void j(int i11, int i12) throws IOException;

    public abstract void k(int i11, int i12) throws IOException;

    public abstract void l(int i11, int i12) throws IOException;

    public abstract void m(int i11, long j11) throws IOException;

    public abstract void n(int i11, long j11) throws IOException;

    public abstract void o(int i11, boolean z11) throws IOException;

    public abstract void p(int i11, String str) throws IOException;

    public abstract void q(int i11, fa faVar) throws IOException;

    public abstract void r(fa faVar) throws IOException;

    abstract void s(byte[] bArr, int i11, int i12) throws IOException;

    abstract void t(int i11, jc jcVar, uc ucVar) throws IOException;

    public abstract void u(int i11, jc jcVar) throws IOException;

    public abstract void v(int i11, fa faVar) throws IOException;

    public abstract void w(jc jcVar) throws IOException;

    public abstract void x(byte b11) throws IOException;

    public abstract void y(int i11) throws IOException;

    public abstract void z(int i11) throws IOException;

    /* synthetic */ ja(byte[] bArr) {
    }
}
