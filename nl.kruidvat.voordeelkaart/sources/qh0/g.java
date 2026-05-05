package qh0;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes6.dex */
public class g extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final byte[] f63262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final short[][] f63263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final short[][] f63264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final short[][] f63265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final short[][] f63266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final short[][][] f63267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final short[][][] f63268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final short[][][] f63269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final short[][][] f63270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final short[][][] f63271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final short[][][] f63272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final short[][][] f63273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final byte[] f63274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private byte[] f63275q;

    public g(f fVar, byte[] bArr) {
        super(true, fVar);
        if (fVar.i() == j.COMPRESSED) {
            byte[] bArrM = ti0.a.m(bArr, 0, fVar.b());
            this.f63274p = bArrM;
            byte[] bArrM2 = ti0.a.m(bArr, fVar.b(), fVar.b() + fVar.c());
            this.f63262d = bArrM2;
            g gVarD = new d(fVar, bArrM, bArrM2).d();
            this.f63275q = gVarD.f63275q;
            this.f63263e = gVarD.f63263e;
            this.f63264f = gVarD.f63264f;
            this.f63265g = gVarD.f63265g;
            this.f63266h = gVarD.f63266h;
            this.f63267i = gVarD.f63267i;
            this.f63268j = gVarD.f63268j;
            this.f63269k = gVarD.f63269k;
            this.f63270l = gVarD.f63270l;
            this.f63271m = gVarD.f63271m;
            this.f63272n = gVarD.f63272n;
            this.f63273o = gVarD.f63273o;
            return;
        }
        int iH = fVar.h();
        int iF = fVar.f();
        int iG = fVar.g();
        Class cls = Short.TYPE;
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) cls, iF, iG);
        this.f63263e = sArr;
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) cls, iH, iF);
        this.f63264f = sArr2;
        short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) cls, iH, iG);
        this.f63266h = sArr3;
        short[][] sArr4 = (short[][]) Array.newInstance((Class<?>) cls, iF, iG);
        this.f63265g = sArr4;
        short[][][] sArr5 = (short[][][]) Array.newInstance((Class<?>) cls, iF, iH, iH);
        this.f63267i = sArr5;
        short[][][] sArr6 = (short[][][]) Array.newInstance((Class<?>) cls, iF, iH, iF);
        this.f63268j = sArr6;
        short[][][] sArr7 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iH, iH);
        this.f63269k = sArr7;
        short[][][] sArr8 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iH, iF);
        this.f63270l = sArr8;
        short[][][] sArr9 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iH, iG);
        this.f63271m = sArr9;
        short[][][] sArr10 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iF, iF);
        this.f63272n = sArr10;
        short[][][] sArr11 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iF, iG);
        this.f63273o = sArr11;
        this.f63274p = null;
        byte[] bArrM3 = ti0.a.m(bArr, 0, fVar.c());
        this.f63262d = bArrM3;
        int length = bArrM3.length;
        int iH2 = length + i.h(sArr, bArr, length);
        int iH3 = iH2 + i.h(sArr2, bArr, iH2);
        int iH4 = iH3 + i.h(sArr3, bArr, iH3);
        int iH5 = iH4 + i.h(sArr4, bArr, iH4);
        int i11 = iH5 + i.i(sArr5, bArr, iH5, true);
        int i12 = i11 + i.i(sArr6, bArr, i11, false);
        int i13 = i12 + i.i(sArr7, bArr, i12, true);
        int i14 = i13 + i.i(sArr8, bArr, i13, false);
        int i15 = i14 + i.i(sArr9, bArr, i14, false);
        int i16 = i15 + i.i(sArr10, bArr, i15, true);
        this.f63275q = ti0.a.m(bArr, i16 + i.i(sArr11, bArr, i16, false), bArr.length);
    }

    public byte[] c() {
        return b().i() == j.COMPRESSED ? ti0.a.h(this.f63274p, this.f63262d) : ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(ti0.a.h(this.f63262d, i.e(this.f63263e)), i.e(this.f63264f)), i.e(this.f63266h)), i.e(this.f63265g)), i.f(this.f63267i, true)), i.f(this.f63268j, false)), i.f(this.f63269k, true)), i.f(this.f63270l, false)), i.f(this.f63271m, false)), i.f(this.f63272n, true)), i.f(this.f63273o, false));
    }

    public byte[] getEncoded() {
        return b().i() == j.COMPRESSED ? ti0.a.h(this.f63274p, this.f63262d) : ti0.a.h(c(), this.f63275q);
    }

    g(f fVar, byte[] bArr, short[][] sArr, short[][] sArr2, short[][] sArr3, short[][] sArr4, short[][][] sArr5, short[][][] sArr6, short[][][] sArr7, short[][][] sArr8, short[][][] sArr9, short[][][] sArr10, short[][][] sArr11, byte[] bArr2) {
        super(true, fVar);
        this.f63274p = null;
        this.f63275q = bArr2;
        this.f63262d = (byte[]) bArr.clone();
        this.f63263e = i.a(sArr);
        this.f63264f = i.a(sArr2);
        this.f63265g = i.a(sArr3);
        this.f63266h = i.a(sArr4);
        this.f63267i = i.b(sArr5);
        this.f63268j = i.b(sArr6);
        this.f63269k = i.b(sArr7);
        this.f63270l = i.b(sArr8);
        this.f63271m = i.b(sArr9);
        this.f63272n = i.b(sArr10);
        this.f63273o = i.b(sArr11);
    }
}
