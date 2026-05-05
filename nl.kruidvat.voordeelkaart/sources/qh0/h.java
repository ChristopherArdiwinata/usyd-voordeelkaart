package qh0;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes6.dex */
public class h extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    short[][][] f63276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte[] f63277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    short[][][] f63278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    short[][][] f63279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    short[][][] f63280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    short[][][] f63281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    short[][][] f63282j;

    public h(f fVar, byte[] bArr) {
        super(false, fVar);
        int iD = fVar.d();
        int iE = fVar.e();
        j jVarI = b().i();
        j jVar = j.CLASSIC;
        Class cls = Short.TYPE;
        if (jVarI != jVar) {
            this.f63277e = ti0.a.m(bArr, 0, fVar.b());
            this.f63278f = (short[][][]) Array.newInstance((Class<?>) cls, fVar.f(), fVar.h(), fVar.g());
            this.f63279g = (short[][][]) Array.newInstance((Class<?>) cls, fVar.f(), fVar.f(), fVar.f());
            this.f63280h = (short[][][]) Array.newInstance((Class<?>) cls, fVar.f(), fVar.f(), fVar.g());
            this.f63281i = (short[][][]) Array.newInstance((Class<?>) cls, fVar.f(), fVar.g(), fVar.g());
            this.f63282j = (short[][][]) Array.newInstance((Class<?>) cls, fVar.g(), fVar.g(), fVar.g());
            int iB = fVar.b();
            int i11 = iB + i.i(this.f63278f, bArr, iB, false);
            int i12 = i11 + i.i(this.f63279g, bArr, i11, true);
            int i13 = i12 + i.i(this.f63280h, bArr, i12, false);
            int i14 = i13 + i.i(this.f63281i, bArr, i13, true);
            if (i14 + i.i(this.f63282j, bArr, i14, true) != bArr.length) {
                throw new IllegalArgumentException("unparsed data in key encoding");
            }
            return;
        }
        this.f63276d = (short[][][]) Array.newInstance((Class<?>) cls, iD, iE, iE);
        int i15 = 0;
        for (int i16 = 0; i16 < iE; i16++) {
            for (int i17 = 0; i17 < iE; i17++) {
                for (int i18 = 0; i18 < iD; i18++) {
                    short[][][] sArr = this.f63276d;
                    if (i16 > i17) {
                        sArr[i18][i16][i17] = 0;
                    } else {
                        sArr[i18][i16][i17] = (short) (bArr[i15] & 255);
                        i15++;
                    }
                }
            }
        }
    }

    public byte[] getEncoded() {
        return b().i() != j.CLASSIC ? ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(this.f63277e, i.f(this.f63278f, false)), i.f(this.f63279g, true)), i.f(this.f63280h, false)), i.f(this.f63281i, true)), i.f(this.f63282j, true)) : i.f(this.f63276d, true);
    }
}
