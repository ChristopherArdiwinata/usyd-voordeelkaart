package gp;

import java.io.IOException;
import java.util.UUID;

/* JADX INFO: compiled from: UUIDSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class q0 extends i0<UUID> implements ep.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final char[] f32869d = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Boolean f32870c;

    public q0() {
        this(null);
    }

    private static final void v(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) (i11 >> 24);
        bArr[i12 + 1] = (byte) (i11 >> 16);
        bArr[i12 + 2] = (byte) (i11 >> 8);
        bArr[i12 + 3] = (byte) i11;
    }

    private static void x(int i11, char[] cArr, int i12) {
        y(i11 >> 16, cArr, i12);
        y(i11, cArr, i12 + 4);
    }

    private static void y(int i11, char[] cArr, int i12) {
        char[] cArr2 = f32869d;
        cArr[i12] = cArr2[(i11 >> 12) & 15];
        cArr[i12 + 1] = cArr2[(i11 >> 8) & 15];
        cArr[i12 + 2] = cArr2[(i11 >> 4) & 15];
        cArr[i12 + 3] = cArr2[i11 & 15];
    }

    private static final byte[] z(UUID uuid) {
        byte[] bArr = new byte[16];
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        v((int) (mostSignificantBits >> 32), bArr, 0);
        v((int) mostSignificantBits, bArr, 4);
        v((int) (leastSignificantBits >> 32), bArr, 8);
        v((int) leastSignificantBits, bArr, 12);
        return bArr;
    }

    protected boolean A(com.fasterxml.jackson.core.e eVar) {
        Boolean bool = this.f32870c;
        return bool != null ? bool.booleanValue() : !(eVar instanceof ip.b0) && eVar.u();
    }

    @Override // ro.o
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean d(ro.a0 a0Var, UUID uuid) {
        return uuid.getLeastSignificantBits() == 0 && uuid.getMostSignificantBits() == 0;
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void f(UUID uuid, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        if (A(eVar)) {
            eVar.W0(z(uuid));
            return;
        }
        char[] cArr = new char[36];
        long mostSignificantBits = uuid.getMostSignificantBits();
        x((int) (mostSignificantBits >> 32), cArr, 0);
        cArr[8] = '-';
        int i11 = (int) mostSignificantBits;
        y(i11 >>> 16, cArr, 9);
        cArr[13] = '-';
        y(i11, cArr, 14);
        cArr[18] = '-';
        long leastSignificantBits = uuid.getLeastSignificantBits();
        y((int) (leastSignificantBits >>> 48), cArr, 19);
        cArr[23] = '-';
        y((int) (leastSignificantBits >>> 32), cArr, 24);
        x((int) leastSignificantBits, cArr, 28);
        eVar.w2(cArr, 0, 36);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    @Override // ep.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.o<?> a(ro.a0 r2, ro.d r3) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r1 = this;
            java.lang.Class r0 = r1.c()
            io.k$d r2 = r1.p(r2, r3, r0)
            if (r2 == 0) goto L1c
            io.k$c r2 = r2.i()
            io.k$c r3 = io.k.c.BINARY
            if (r2 != r3) goto L15
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            goto L1d
        L15:
            io.k$c r3 = io.k.c.STRING
            if (r2 != r3) goto L1c
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            goto L1d
        L1c:
            r2 = 0
        L1d:
            java.lang.Boolean r3 = r1.f32870c
            boolean r3 = java.util.Objects.equals(r2, r3)
            if (r3 != 0) goto L2b
            gp.q0 r3 = new gp.q0
            r3.<init>(r2)
            return r3
        L2b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gp.q0.a(ro.a0, ro.d):ro.o");
    }

    protected q0(Boolean bool) {
        super(UUID.class);
        this.f32870c = bool;
    }
}
