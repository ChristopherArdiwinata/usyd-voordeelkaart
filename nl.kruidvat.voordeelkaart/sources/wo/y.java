package wo;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import ip.c;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: PrimitiveArrayDeserializers.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y<T> extends c0<T> implements uo.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Boolean f84546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient Object f84547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final uo.r f84548g;

    /* JADX INFO: compiled from: PrimitiveArrayDeserializers.java */
    @so.b
    static final class a extends y<boolean[]> {
        public a() {
            super(boolean[].class);
        }

        @Override // wo.y
        protected y<?> Y0(uo.r rVar, Boolean bool) {
            return new a(this, rVar, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public boolean[] T0(boolean[] zArr, boolean[] zArr2) {
            int length = zArr.length;
            int length2 = zArr2.length;
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
            System.arraycopy(zArr2, 0, zArrCopyOf, length, length2);
            return zArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public boolean[] U0() {
            return new boolean[0];
        }

        @Override // ro.l
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public boolean[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            boolean zF0;
            int i11;
            if (!gVar.k2()) {
                return W0(gVar, gVar2);
            }
            c.b bVarB = gVar2.Q().b();
            boolean[] zArrF = bVarB.f();
            int i12 = 0;
            while (true) {
                try {
                    com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                    if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                        return bVarB.e(zArrF, i12);
                    }
                    try {
                        if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_TRUE) {
                            zF0 = true;
                        } else {
                            if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_FALSE) {
                                if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_NULL) {
                                    uo.r rVar = this.f84548g;
                                    if (rVar != null) {
                                        rVar.d(gVar2);
                                    } else {
                                        C0(gVar2);
                                    }
                                } else {
                                    zF0 = f0(gVar, gVar2);
                                }
                            }
                            zF0 = false;
                        }
                        zArrF[i12] = zF0;
                        i12 = i11;
                    } catch (Exception e11) {
                        e = e11;
                        i12 = i11;
                        throw JsonMappingException.s(e, zArrF, bVarB.d() + i12);
                    }
                    if (i12 >= zArrF.length) {
                        boolean[] zArrC = bVarB.c(zArrF, i12);
                        i12 = 0;
                        zArrF = zArrC;
                    }
                    i11 = i12 + 1;
                } catch (Exception e12) {
                    e = e12;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
        public boolean[] X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return new boolean[]{f0(gVar, gVar2)};
        }

        protected a(a aVar, uo.r rVar, Boolean bool) {
            super(aVar, rVar, bool);
        }
    }

    /* JADX INFO: compiled from: PrimitiveArrayDeserializers.java */
    @so.b
    static final class b extends y<byte[]> {
        public b() {
            super(byte[].class);
        }

        @Override // wo.y
        protected y<?> Y0(uo.r rVar, Boolean bool) {
            return new b(this, rVar, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public byte[] T0(byte[] bArr, byte[] bArr2) {
            int length = bArr.length;
            int length2 = bArr2.length;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
            System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
            return bArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public byte[] U0() {
            return new byte[0];
        }

        @Override // ro.l
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public byte[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            byte bB0;
            int i11;
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            if (iVarZ == com.fasterxml.jackson.core.i.VALUE_STRING) {
                try {
                    return gVar.S(gVar2.R());
                } catch (StreamReadException | DatabindException e11) {
                    String strB = e11.b();
                    if (strB.contains("base64")) {
                        return (byte[]) gVar2.p0(byte[].class, gVar.R1(), strB, new Object[0]);
                    }
                }
            }
            if (iVarZ == com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT) {
                Object objV0 = gVar.v0();
                if (objV0 == null) {
                    return null;
                }
                if (objV0 instanceof byte[]) {
                    return (byte[]) objV0;
                }
            }
            if (!gVar.k2()) {
                return W0(gVar, gVar2);
            }
            c.C0566c c0566cC = gVar2.Q().c();
            byte[] bArrF = c0566cC.f();
            int i12 = 0;
            while (true) {
                try {
                    com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                    if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                        return c0566cC.e(bArrF, i12);
                    }
                    try {
                        if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) {
                            bB0 = gVar.b0();
                        } else if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_NULL) {
                            uo.r rVar = this.f84548g;
                            if (rVar != null) {
                                rVar.d(gVar2);
                            } else {
                                C0(gVar2);
                                bB0 = 0;
                            }
                        } else {
                            bB0 = g0(gVar, gVar2);
                        }
                        bArrF[i12] = bB0;
                        i12 = i11;
                    } catch (Exception e12) {
                        e = e12;
                        i12 = i11;
                        throw JsonMappingException.s(e, bArrF, c0566cC.d() + i12);
                    }
                    if (i12 >= bArrF.length) {
                        byte[] bArrC = c0566cC.c(bArrF, i12);
                        i12 = 0;
                        bArrF = bArrC;
                    }
                    i11 = i12 + 1;
                } catch (Exception e13) {
                    e = e13;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
        public byte[] X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            byte bByteValue;
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            if (iVarZ == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) {
                bByteValue = gVar.b0();
            } else {
                if (iVarZ == com.fasterxml.jackson.core.i.VALUE_NULL) {
                    uo.r rVar = this.f84548g;
                    if (rVar != null) {
                        rVar.d(gVar2);
                        return (byte[]) k(gVar2);
                    }
                    C0(gVar2);
                    return null;
                }
                bByteValue = ((Number) gVar2.g0(this.f84370a.getComponentType(), gVar)).byteValue();
            }
            return new byte[]{bByteValue};
        }

        @Override // wo.y, ro.l
        public hp.g q() {
            return hp.g.Binary;
        }

        protected b(b bVar, uo.r rVar, Boolean bool) {
            super(bVar, rVar, bool);
        }
    }

    /* JADX INFO: compiled from: PrimitiveArrayDeserializers.java */
    @so.b
    static final class d extends y<double[]> {
        public d() {
            super(double[].class);
        }

        @Override // wo.y
        protected y<?> Y0(uo.r rVar, Boolean bool) {
            return new d(this, rVar, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public double[] T0(double[] dArr, double[] dArr2) {
            int length = dArr.length;
            int length2 = dArr2.length;
            double[] dArrCopyOf = Arrays.copyOf(dArr, length + length2);
            System.arraycopy(dArr2, 0, dArrCopyOf, length, length2);
            return dArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public double[] U0() {
            return new double[0];
        }

        @Override // ro.l
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public double[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            uo.r rVar;
            if (!gVar.k2()) {
                return W0(gVar, gVar2);
            }
            c.d dVarD = gVar2.Q().d();
            double[] dArr = (double[]) dVarD.f();
            int i11 = 0;
            while (true) {
                try {
                    com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                    if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                        return (double[]) dVarD.e(dArr, i11);
                    }
                    if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL || (rVar = this.f84548g) == null) {
                        double dL0 = l0(gVar, gVar2);
                        if (i11 >= dArr.length) {
                            double[] dArr2 = (double[]) dVarD.c(dArr, i11);
                            i11 = 0;
                            dArr = dArr2;
                        }
                        int i12 = i11 + 1;
                        try {
                            dArr[i11] = dL0;
                            i11 = i12;
                        } catch (Exception e11) {
                            e = e11;
                            i11 = i12;
                            throw JsonMappingException.s(e, dArr, dVarD.d() + i11);
                        }
                    } else {
                        rVar.d(gVar2);
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
        public double[] X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return new double[]{l0(gVar, gVar2)};
        }

        protected d(d dVar, uo.r rVar, Boolean bool) {
            super(dVar, rVar, bool);
        }
    }

    /* JADX INFO: compiled from: PrimitiveArrayDeserializers.java */
    @so.b
    static final class e extends y<float[]> {
        public e() {
            super(float[].class);
        }

        @Override // wo.y
        protected y<?> Y0(uo.r rVar, Boolean bool) {
            return new e(this, rVar, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public float[] T0(float[] fArr, float[] fArr2) {
            int length = fArr.length;
            int length2 = fArr2.length;
            float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
            System.arraycopy(fArr2, 0, fArrCopyOf, length, length2);
            return fArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public float[] U0() {
            return new float[0];
        }

        @Override // ro.l
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public float[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            uo.r rVar;
            if (!gVar.k2()) {
                return W0(gVar, gVar2);
            }
            c.e eVarE = gVar2.Q().e();
            float[] fArr = (float[]) eVarE.f();
            int i11 = 0;
            while (true) {
                try {
                    com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                    if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                        return (float[]) eVarE.e(fArr, i11);
                    }
                    if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL || (rVar = this.f84548g) == null) {
                        float fN0 = n0(gVar, gVar2);
                        if (i11 >= fArr.length) {
                            float[] fArr2 = (float[]) eVarE.c(fArr, i11);
                            i11 = 0;
                            fArr = fArr2;
                        }
                        int i12 = i11 + 1;
                        try {
                            fArr[i11] = fN0;
                            i11 = i12;
                        } catch (Exception e11) {
                            e = e11;
                            i11 = i12;
                            throw JsonMappingException.s(e, fArr, eVarE.d() + i11);
                        }
                    } else {
                        rVar.d(gVar2);
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
        public float[] X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return new float[]{n0(gVar, gVar2)};
        }

        protected e(e eVar, uo.r rVar, Boolean bool) {
            super(eVar, rVar, bool);
        }
    }

    /* JADX INFO: compiled from: PrimitiveArrayDeserializers.java */
    @so.b
    static final class f extends y<int[]> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final f f84549h = new f();

        public f() {
            super(int[].class);
        }

        @Override // wo.y
        protected y<?> Y0(uo.r rVar, Boolean bool) {
            return new f(this, rVar, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public int[] T0(int[] iArr, int[] iArr2) {
            int length = iArr.length;
            int length2 = iArr2.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
            System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public int[] U0() {
            return new int[0];
        }

        @Override // ro.l
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public int[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            int iC0;
            int i11;
            if (!gVar.k2()) {
                return W0(gVar, gVar2);
            }
            c.f fVarF = gVar2.Q().f();
            int[] iArr = (int[]) fVarF.f();
            int i12 = 0;
            while (true) {
                try {
                    com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                    if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                        return (int[]) fVarF.e(iArr, i12);
                    }
                    try {
                        if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) {
                            iC0 = gVar.C0();
                        } else if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_NULL) {
                            uo.r rVar = this.f84548g;
                            if (rVar != null) {
                                rVar.d(gVar2);
                            } else {
                                C0(gVar2);
                                iC0 = 0;
                            }
                        } else {
                            iC0 = p0(gVar, gVar2);
                        }
                        iArr[i12] = iC0;
                        i12 = i11;
                    } catch (Exception e11) {
                        e = e11;
                        i12 = i11;
                        throw JsonMappingException.s(e, iArr, fVarF.d() + i12);
                    }
                    if (i12 >= iArr.length) {
                        int[] iArr2 = (int[]) fVarF.c(iArr, i12);
                        i12 = 0;
                        iArr = iArr2;
                    }
                    i11 = i12 + 1;
                } catch (Exception e12) {
                    e = e12;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
        public int[] X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return new int[]{p0(gVar, gVar2)};
        }

        protected f(f fVar, uo.r rVar, Boolean bool) {
            super(fVar, rVar, bool);
        }
    }

    /* JADX INFO: compiled from: PrimitiveArrayDeserializers.java */
    @so.b
    static final class g extends y<long[]> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final g f84550h = new g();

        public g() {
            super(long[].class);
        }

        @Override // wo.y
        protected y<?> Y0(uo.r rVar, Boolean bool) {
            return new g(this, rVar, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public long[] T0(long[] jArr, long[] jArr2) {
            int length = jArr.length;
            int length2 = jArr2.length;
            long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
            System.arraycopy(jArr2, 0, jArrCopyOf, length, length2);
            return jArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public long[] U0() {
            return new long[0];
        }

        @Override // ro.l
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public long[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            long jD0;
            int i11;
            if (!gVar.k2()) {
                return W0(gVar, gVar2);
            }
            c.g gVarG = gVar2.Q().g();
            long[] jArr = (long[]) gVarG.f();
            int i12 = 0;
            while (true) {
                try {
                    com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                    if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                        return (long[]) gVarG.e(jArr, i12);
                    }
                    try {
                        if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_NUMBER_INT) {
                            jD0 = gVar.D0();
                        } else if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_NULL) {
                            uo.r rVar = this.f84548g;
                            if (rVar != null) {
                                rVar.d(gVar2);
                            } else {
                                C0(gVar2);
                                jD0 = 0;
                            }
                        } else {
                            jD0 = v0(gVar, gVar2);
                        }
                        jArr[i12] = jD0;
                        i12 = i11;
                    } catch (Exception e11) {
                        e = e11;
                        i12 = i11;
                        throw JsonMappingException.s(e, jArr, gVarG.d() + i12);
                    }
                    if (i12 >= jArr.length) {
                        long[] jArr2 = (long[]) gVarG.c(jArr, i12);
                        i12 = 0;
                        jArr = jArr2;
                    }
                    i11 = i12 + 1;
                } catch (Exception e12) {
                    e = e12;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
        public long[] X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return new long[]{v0(gVar, gVar2)};
        }

        protected g(g gVar, uo.r rVar, Boolean bool) {
            super(gVar, rVar, bool);
        }
    }

    /* JADX INFO: compiled from: PrimitiveArrayDeserializers.java */
    @so.b
    static final class h extends y<short[]> {
        public h() {
            super(short[].class);
        }

        @Override // wo.y
        protected y<?> Y0(uo.r rVar, Boolean bool) {
            return new h(this, rVar, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public short[] T0(short[] sArr, short[] sArr2) {
            int length = sArr.length;
            int length2 = sArr2.length;
            short[] sArrCopyOf = Arrays.copyOf(sArr, length + length2);
            System.arraycopy(sArr2, 0, sArrCopyOf, length, length2);
            return sArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public short[] U0() {
            return new short[0];
        }

        @Override // ro.l
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public short[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            short sX0;
            int i11;
            if (!gVar.k2()) {
                return W0(gVar, gVar2);
            }
            c.h hVarH = gVar2.Q().h();
            short[] sArrF = hVarH.f();
            int i12 = 0;
            while (true) {
                try {
                    com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                    if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                        return hVarH.e(sArrF, i12);
                    }
                    try {
                        if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_NULL) {
                            uo.r rVar = this.f84548g;
                            if (rVar != null) {
                                rVar.d(gVar2);
                            } else {
                                C0(gVar2);
                                sX0 = 0;
                            }
                        } else {
                            sX0 = x0(gVar, gVar2);
                        }
                        sArrF[i12] = sX0;
                        i12 = i11;
                    } catch (Exception e11) {
                        e = e11;
                        i12 = i11;
                        throw JsonMappingException.s(e, sArrF, hVarH.d() + i12);
                    }
                    if (i12 >= sArrF.length) {
                        short[] sArrC = hVarH.c(sArrF, i12);
                        i12 = 0;
                        sArrF = sArrC;
                    }
                    i11 = i12 + 1;
                } catch (Exception e12) {
                    e = e12;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
        public short[] X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return new short[]{x0(gVar, gVar2)};
        }

        protected h(h hVar, uo.r rVar, Boolean bool) {
            super(hVar, rVar, bool);
        }
    }

    protected y(Class<T> cls) {
        super((Class<?>) cls);
        this.f84546e = null;
        this.f84548g = null;
    }

    public static ro.l<?> V0(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return f.f84549h;
        }
        if (cls == Long.TYPE) {
            return g.f84550h;
        }
        if (cls == Byte.TYPE) {
            return new b();
        }
        if (cls == Short.TYPE) {
            return new h();
        }
        if (cls == Float.TYPE) {
            return new e();
        }
        if (cls == Double.TYPE) {
            return new d();
        }
        if (cls == Boolean.TYPE) {
            return new a();
        }
        if (cls == Character.TYPE) {
            return new c();
        }
        throw new IllegalStateException();
    }

    protected abstract T T0(T t11, T t12);

    protected abstract T U0();

    protected T W0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING)) {
            return N(gVar, gVar2);
        }
        Boolean bool = this.f84546e;
        return (bool == Boolean.TRUE || (bool == null && gVar2.t0(ro.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) ? X0(gVar, gVar2) : (T) gVar2.g0(this.f84370a, gVar);
    }

    protected abstract T X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException;

    protected abstract y<?> Y0(uo.r rVar, Boolean bool);

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        Boolean boolI0 = I0(gVar, dVar, this.f84370a, k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        io.j0 j0VarF0 = F0(gVar, dVar);
        uo.r rVarF = j0VarF0 == io.j0.SKIP ? vo.q.f() : j0VarF0 == io.j0.FAIL ? dVar == null ? vo.r.e(gVar.C(this.f84370a.getComponentType())) : vo.r.c(dVar, dVar.getType().k()) : null;
        return (Objects.equals(boolI0, this.f84546e) && rVarF == this.f84548g) ? this : Y0(rVarF, boolI0);
    }

    @Override // ro.l
    public T f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, T t11) throws IOException {
        T tE = e(gVar, gVar2);
        return (t11 == null || Array.getLength(t11) == 0) ? tE : T0(t11, tE);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.d(gVar, gVar2);
    }

    @Override // ro.l
    public ip.a j() {
        return ip.a.CONSTANT;
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        Object obj = this.f84547f;
        if (obj != null) {
            return obj;
        }
        T tU0 = U0();
        this.f84547f = tU0;
        return tU0;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Array;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.TRUE;
    }

    protected y(y<?> yVar, uo.r rVar, Boolean bool) {
        super(yVar.f84370a);
        this.f84546e = bool;
        this.f84548g = rVar;
    }

    /* JADX INFO: compiled from: PrimitiveArrayDeserializers.java */
    @so.b
    static final class c extends y<char[]> {
        public c() {
            super(char[].class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public char[] T0(char[] cArr, char[] cArr2) {
            int length = cArr.length;
            int length2 = cArr2.length;
            char[] cArrCopyOf = Arrays.copyOf(cArr, length + length2);
            System.arraycopy(cArr2, 0, cArrCopyOf, length, length2);
            return cArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public char[] U0() {
            return new char[0];
        }

        @Override // ro.l
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public char[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strR1;
            if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING)) {
                char[] cArrS1 = gVar.S1();
                int iU1 = gVar.U1();
                int iT1 = gVar.T1();
                char[] cArr = new char[iT1];
                System.arraycopy(cArrS1, iU1, cArr, 0, iT1);
                return cArr;
            }
            if (!gVar.k2()) {
                if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT)) {
                    Object objV0 = gVar.v0();
                    if (objV0 == null) {
                        return null;
                    }
                    if (objV0 instanceof char[]) {
                        return (char[]) objV0;
                    }
                    if (objV0 instanceof String) {
                        return ((String) objV0).toCharArray();
                    }
                    if (objV0 instanceof byte[]) {
                        return com.fasterxml.jackson.core.b.a().i((byte[]) objV0, false).toCharArray();
                    }
                }
                return (char[]) gVar2.g0(this.f84370a, gVar);
            }
            StringBuilder sb2 = new StringBuilder(64);
            while (true) {
                com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                    return sb2.toString().toCharArray();
                }
                if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_STRING) {
                    strR1 = gVar.R1();
                } else if (iVarP2 == com.fasterxml.jackson.core.i.VALUE_NULL) {
                    uo.r rVar = this.f84548g;
                    if (rVar != null) {
                        rVar.d(gVar2);
                    } else {
                        C0(gVar2);
                        strR1 = "\u0000";
                    }
                } else {
                    strR1 = ((CharSequence) gVar2.g0(Character.TYPE, gVar)).toString();
                }
                if (strR1.length() != 1) {
                    gVar2.I0(this, "Cannot convert a JSON String of length %d into a char element of char array", Integer.valueOf(strR1.length()));
                }
                sb2.append(strR1.charAt(0));
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // wo.y
        /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
        public char[] X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return (char[]) gVar2.g0(this.f84370a, gVar);
        }

        @Override // wo.y
        protected y<?> Y0(uo.r rVar, Boolean bool) {
            return this;
        }
    }
}
