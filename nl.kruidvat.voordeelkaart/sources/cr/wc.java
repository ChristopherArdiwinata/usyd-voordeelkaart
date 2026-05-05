package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class wc extends oc {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final oc f22605f = new wc(null, new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f22606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f22607e;

    private wc(Object obj, Object[] objArr, int i11) {
        this.f22606d = objArr;
        this.f22607e = i11;
    }

    static wc h(int i11, Object[] objArr, nc ncVar) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        i7.a(obj, obj2);
        return new wc(null, objArr, 1);
    }

    @Override // cr.oc
    final la b() {
        return new vc(this.f22606d, 1, this.f22607e);
    }

    @Override // cr.oc
    final pc e() {
        return new tc(this, this.f22606d, 0, this.f22607e);
    }

    @Override // cr.oc
    final pc f() {
        return new uc(this, new vc(this.f22606d, 0, this.f22607e));
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    @Override // cr.oc, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f22606d
            int r1 = r4.f22607e
            r2 = 0
            if (r5 != 0) goto L9
        L7:
            r5 = r2
            goto L1d
        L9:
            r3 = 1
            if (r1 != r3) goto L7
            r1 = 0
            r1 = r0[r1]
            r1.getClass()
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L7
            r5 = r0[r3]
            r5.getClass()
        L1d:
            if (r5 != 0) goto L20
            return r2
        L20:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cr.wc.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f22607e;
    }
}
