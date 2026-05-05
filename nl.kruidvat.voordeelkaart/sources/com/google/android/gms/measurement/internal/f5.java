package com.google.android.gms.measurement.internal;

import com.adyen.checkout.components.core.Address;
import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f5 extends e5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f16153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f16154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f16155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f16156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f16157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f16158k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f16159l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f16160m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f16161n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f16162o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f16163p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f16164q;

    f5(w6 w6Var, long j11, long j12) {
        super(w6Var);
        this.f16163p = 0L;
        this.f16164q = null;
        this.f16156i = j11;
        this.f16157j = j12;
    }

    @Override // com.google.android.gms.measurement.internal.e5
    protected final boolean m() {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(1:4)(17:79|6|(1:10)(2:11|(1:13))|83|14|(4:16|(1:18)(1:20)|77|21)|26|(2:28|(2:30|(2:32|(2:34|(2:36|(2:38|(1:40)(1:41))(1:42))(1:43))(1:44))(1:45))(1:46))(1:47)|48|81|49|(1:51)(1:52)|53|(1:55)|59|(2:62|(1:64)(4:65|(3:68|(1:86)(1:87)|66)|85|71))(1:71)|(2:73|74)(2:75|76))|5|26|(0)(0)|48|81|49|(0)(0)|53|(0)|59|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0199, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x019a, code lost:
    
        r11.f16952a.a().o().c("Fetching Google App Id failed with exception. appId", com.google.android.gms.measurement.internal.p5.x(r1), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0187 A[Catch: IllegalStateException -> 0x0199, TRY_LEAVE, TryCatch #2 {IllegalStateException -> 0x0199, blocks: (B:49:0x016d, B:53:0x0183, B:55:0x0187), top: B:81:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0202  */
    @Override // com.google.android.gms.measurement.internal.e5
    @org.checkerframework.checker.nullness.qual.EnsuresNonNull({"appId", "appStore", "appName", "gmpAppId", "gaAppId"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void n() {
        /*
            Method dump skipped, instruction units count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.f5.n():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 com.google.android.gms.measurement.internal.ae, still in use, count: 2, list:
          (r2v0 com.google.android.gms.measurement.internal.ae) from 0x018d: MOVE (r21v1 com.google.android.gms.measurement.internal.ae) = (r2v0 com.google.android.gms.measurement.internal.ae) (LINE:398)
          (r2v0 com.google.android.gms.measurement.internal.ae) from 0x0188: MOVE (r21v4 com.google.android.gms.measurement.internal.ae) = (r2v0 com.google.android.gms.measurement.internal.ae) (LINE:393)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    final com.google.android.gms.measurement.internal.ae o(java.lang.String r45) {
        /*
            Method dump skipped, instruction units count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.f5.o(java.lang.String):com.google.android.gms.measurement.internal.ae");
    }

    final void p() {
        String str;
        h();
        w6 w6Var = this.f16952a;
        if (w6Var.x().w().o(mr.r.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            w6Var.C().q0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            w6Var.a().v().a("Analytics Storage consent is not granted");
            str = null;
        }
        w6Var.a().v().a(String.format("Resetting session stitching token to %s", str == null ? Address.ADDRESS_NULL_PLACEHOLDER : "not null"));
        this.f16162o = str;
        this.f16163p = w6Var.e().a();
    }

    final String q() {
        j();
        kq.q.l(this.f16150c);
        return this.f16150c;
    }

    final String r() {
        h();
        j();
        kq.q.l(this.f16161n);
        return this.f16161n;
    }

    final String s() {
        j();
        kq.q.l(this.f16154g);
        return this.f16154g;
    }

    final int t() {
        j();
        return this.f16152e;
    }

    final long u() {
        return this.f16157j;
    }

    final int v() {
        j();
        return this.f16160m;
    }

    final List w() {
        return this.f16158k;
    }

    final boolean x(String str) {
        String str2 = this.f16164q;
        boolean z11 = false;
        if (str2 != null && !str2.equals(str)) {
            z11 = true;
        }
        this.f16164q = str;
        return z11;
    }
}
