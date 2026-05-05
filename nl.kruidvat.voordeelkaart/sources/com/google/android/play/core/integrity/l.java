package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f18651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f18652c = null;

    /* synthetic */ l(String str, Long l11, Object obj, vs.g gVar) {
        this.f18650a = str;
        this.f18651b = l11;
    }

    private static boolean d() {
        return true;
    }

    @Override // com.google.android.play.core.integrity.a
    public final Long b() {
        return this.f18651b;
    }

    @Override // com.google.android.play.core.integrity.a
    public final String c() {
        return this.f18650a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.google.android.play.core.integrity.a
            r2 = 0
            if (r1 == 0) goto L24
            r1 = r6
            com.google.android.play.core.integrity.a r1 = (com.google.android.play.core.integrity.a) r1
            java.lang.String r3 = r5.f18650a
            java.lang.String r4 = r1.c()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L24
            java.lang.Long r3 = r5.f18651b
            if (r3 != 0) goto L26
            java.lang.Long r1 = r1.b()
            if (r1 != 0) goto L24
        L22:
            r1 = r0
            goto L31
        L24:
            r1 = r2
            goto L31
        L26:
            java.lang.Long r1 = r1.b()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L24
            goto L22
        L31:
            boolean r6 = r6 instanceof com.google.android.play.core.integrity.l
            if (r6 == 0) goto L3f
            boolean r6 = d()
            if (r6 == 0) goto L3f
            if (r1 == 0) goto L3e
            return r0
        L3e:
            return r2
        L3f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.integrity.l.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode = this.f18650a.hashCode() ^ 1000003;
        Long l11 = this.f18651b;
        int iHashCode2 = (iHashCode * 1000003) ^ (l11 == null ? 0 : l11.hashCode());
        return d() ? iHashCode2 * 1000003 : iHashCode2;
    }

    public final String toString() {
        String strConcat = "IntegrityTokenRequest{nonce=" + this.f18650a + ", cloudProjectNumber=" + this.f18651b;
        if (d()) {
            strConcat = strConcat.concat(", network=null");
        }
        return strConcat.concat("}");
    }
}
