package dh0;

/* JADX INFO: loaded from: classes6.dex */
final class i extends k {
    i() {
    }

    @Override // dh0.k
    protected short a(short s11) {
        short sB = b(d(s11), s11);
        short sB2 = b(d(d(sB)), sB);
        return d(b(d(b(d(d(b(d(d(d(d(sB2)))), sB2))), sB)), s11));
    }

    @Override // dh0.k
    protected short b(short s11, short s12) {
        int i11 = (s12 & 1) * s11;
        for (int i12 = 1; i12 < 12; i12++) {
            i11 ^= ((1 << i12) & s12) * s11;
        }
        return c(i11);
    }

    protected short c(int i11) {
        return (short) ((i11 >>> 21) ^ ((((i11 & 4095) ^ (i11 >>> 12)) ^ ((2093056 & i11) >>> 9)) ^ ((14680064 & i11) >>> 18)));
    }

    protected short d(short s11) {
        return c(yg0.a.a(s11));
    }
}
