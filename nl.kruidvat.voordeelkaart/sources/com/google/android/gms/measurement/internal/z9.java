package com.google.android.gms.measurement.internal;

import java.net.URL;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class z9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f16955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f16956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x9 f16957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f16958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f16959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ aa f16960f;

    public z9(aa aaVar, String str, URL url, byte[] bArr, Map map, x9 x9Var) {
        Objects.requireNonNull(aaVar);
        this.f16960f = aaVar;
        kq.q.f(str);
        kq.q.l(url);
        kq.q.l(x9Var);
        this.f16955a = url;
        this.f16956b = bArr;
        this.f16957c = x9Var;
        this.f16958d = str;
        this.f16959e = map;
    }

    private final void b(final int i11, final Exception exc, final byte[] bArr, final Map map) {
        this.f16960f.f16952a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.y9
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16917a.a(i11, exc, bArr, map);
            }
        });
    }

    final /* synthetic */ void a(int i11, Exception exc, byte[] bArr, Map map) {
        this.f16957c.a(this.f16958d, i11, exc, bArr, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.gms.measurement.internal.z9] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.z9.run():void");
    }
}
