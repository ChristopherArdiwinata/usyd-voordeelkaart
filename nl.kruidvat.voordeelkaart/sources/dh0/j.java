package dh0;

/* JADX INFO: loaded from: classes6.dex */
final class j extends k {
    j() {
    }

    private short e(short s11) {
        return d(yg0.a.a(d(yg0.a.a(s11))));
    }

    private short f(short s11, short s12) {
        long j11 = s11;
        long j12 = s12;
        long j13 = (j12 << 18) * (64 & j11);
        long j14 = j11 ^ (j11 << 21);
        long j15 = ((j12 << 15) * (j14 & 8589934624L)) ^ (((((j13 ^ ((268435457 & j14) * j12)) ^ ((j12 << 3) * (536870914 & j14))) ^ ((j12 << 6) * (1073741828 & j14))) ^ ((j12 << 9) * (2147483656L & j14))) ^ ((j12 << 12) * (4294967312L & j14)));
        long j16 = 2305834213120671744L & j15;
        long j17 = j15 ^ ((j16 >>> 26) ^ (((j16 >>> 18) ^ (j16 >>> 20)) ^ (j16 >>> 24)));
        long j18 = 8796025913344L & j17;
        return d(((int) (j17 ^ ((j18 >>> 26) ^ (((j18 >>> 18) ^ (j18 >>> 20)) ^ (j18 >>> 24))))) & 67108863);
    }

    private short g(short s11, short s12) {
        long j11 = s11;
        long j12 = s12;
        long j13 = (j12 << 6) * (64 & j11);
        long j14 = j11 ^ (j11 << 7);
        long j15 = ((j12 << 5) * (j14 & 524320)) ^ (((((j13 ^ ((16385 & j14) * j12)) ^ ((j12 << 1) * (32770 & j14))) ^ ((j12 << 2) * (65540 & j14))) ^ ((j12 << 3) * (131080 & j14))) ^ ((j12 << 4) * (262160 & j14)));
        long j16 = 137371844608L & j15;
        return d(((int) (j15 ^ ((j16 >>> 26) ^ (((j16 >>> 18) ^ (j16 >>> 20)) ^ (j16 >>> 24))))) & 67108863);
    }

    @Override // dh0.k
    protected short a(short s11) {
        return c(s11, (short) 1);
    }

    @Override // dh0.k
    protected short b(short s11, short s12) {
        int i11 = (s12 & 1) * s11;
        for (int i12 = 1; i12 < 13; i12++) {
            i11 ^= ((1 << i12) & s12) * s11;
        }
        return d(i11);
    }

    protected short c(short s11, short s12) {
        short sG = g(s11, s11);
        short sF = f(sG, sG);
        return g(f(e(f(e(sF), sF)), sF), s12);
    }

    protected short d(int i11) {
        int i12 = i11 & 8191;
        int i13 = i11 >>> 13;
        int i14 = ((i13 << 4) ^ (i13 << 3)) ^ (i13 << 1);
        int i15 = i14 >>> 13;
        return (short) ((((i13 ^ i12) ^ i15) ^ (i14 & 8191)) ^ (((i15 << 4) ^ (i15 << 3)) ^ (i15 << 1)));
    }
}
