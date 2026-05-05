package gp;

import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: StdArraySerializers.java */
/* JADX INFO: loaded from: classes4.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final HashMap<String, ro.o<?>> f32839a;

    /* JADX INFO: compiled from: StdArraySerializers.java */
    @so.b
    public static class a extends gp.a<boolean[]> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ro.k f32840e = hp.p.J().O(Boolean.class);

        public a() {
            super(boolean[].class);
        }

        @Override // ro.o
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean d(ro.a0 a0Var, boolean[] zArr) {
            return zArr.length == 0;
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void f(boolean[] zArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            int length = zArr.length;
            if (length == 1 && y(a0Var)) {
                A(zArr, eVar, a0Var);
                return;
            }
            eVar.q2(zArr, length);
            A(zArr, eVar, a0Var);
            eVar.d1();
        }

        @Override // gp.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void A(boolean[] zArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            for (boolean z11 : zArr) {
                eVar.b1(z11);
            }
        }

        @Override // gp.a
        public ro.o<?> z(ro.d dVar, Boolean bool) {
            return new a(this, dVar, bool);
        }

        protected a(a aVar, ro.d dVar, Boolean bool) {
            super(aVar, dVar, bool);
        }

        @Override // ep.h
        public ep.h<?> v(bp.h hVar) {
            return this;
        }
    }

    /* JADX INFO: compiled from: StdArraySerializers.java */
    @so.b
    public static class b extends j0<char[]> {
        public b() {
            super(char[].class);
        }

        private final void v(com.fasterxml.jackson.core.e eVar, char[] cArr) throws IOException {
            int length = cArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                eVar.w2(cArr, i11, 1);
            }
        }

        @Override // ro.o
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public boolean d(ro.a0 a0Var, char[] cArr) {
            return cArr.length == 0;
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void f(char[] cArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            if (!a0Var.n0(ro.z.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                eVar.w2(cArr, 0, cArr.length);
                return;
            }
            eVar.q2(cArr, cArr.length);
            v(eVar, cArr);
            eVar.d1();
        }

        @Override // ro.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public void g(char[] cArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
            po.b bVarG;
            if (a0Var.n0(ro.z.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                bVarG = hVar.g(eVar, hVar.d(cArr, com.fasterxml.jackson.core.i.START_ARRAY));
                v(eVar, cArr);
            } else {
                bVarG = hVar.g(eVar, hVar.d(cArr, com.fasterxml.jackson.core.i.VALUE_STRING));
                eVar.w2(cArr, 0, cArr.length);
            }
            hVar.h(eVar, bVarG);
        }
    }

    /* JADX INFO: compiled from: StdArraySerializers.java */
    @so.b
    public static class c extends gp.a<double[]> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ro.k f32841e = hp.p.J().O(Double.TYPE);

        public c() {
            super(double[].class);
        }

        @Override // ro.o
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean d(ro.a0 a0Var, double[] dArr) {
            return dArr.length == 0;
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void f(double[] dArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            if (dArr.length == 1 && y(a0Var)) {
                A(dArr, eVar, a0Var);
            } else {
                eVar.v0(dArr, 0, dArr.length);
            }
        }

        @Override // gp.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void A(double[] dArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            for (double d11 : dArr) {
                eVar.W1(d11);
            }
        }

        @Override // gp.a
        public ro.o<?> z(ro.d dVar, Boolean bool) {
            return new c(this, dVar, bool);
        }

        protected c(c cVar, ro.d dVar, Boolean bool) {
            super(cVar, dVar, bool);
        }

        @Override // ep.h
        public ep.h<?> v(bp.h hVar) {
            return this;
        }
    }

    /* JADX INFO: compiled from: StdArraySerializers.java */
    @so.b
    public static class d extends h<float[]> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ro.k f32842e = hp.p.J().O(Float.TYPE);

        public d() {
            super(float[].class);
        }

        @Override // ro.o
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean d(ro.a0 a0Var, float[] fArr) {
            return fArr.length == 0;
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void f(float[] fArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            int length = fArr.length;
            if (length == 1 && y(a0Var)) {
                A(fArr, eVar, a0Var);
                return;
            }
            eVar.q2(fArr, length);
            A(fArr, eVar, a0Var);
            eVar.d1();
        }

        @Override // gp.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void A(float[] fArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            for (float f11 : fArr) {
                eVar.X1(f11);
            }
        }

        @Override // gp.a
        public ro.o<?> z(ro.d dVar, Boolean bool) {
            return new d(this, dVar, bool);
        }

        public d(d dVar, ro.d dVar2, Boolean bool) {
            super(dVar, dVar2, bool);
        }
    }

    /* JADX INFO: compiled from: StdArraySerializers.java */
    @so.b
    public static class e extends gp.a<int[]> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ro.k f32843e = hp.p.J().O(Integer.TYPE);

        public e() {
            super(int[].class);
        }

        @Override // ro.o
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean d(ro.a0 a0Var, int[] iArr) {
            return iArr.length == 0;
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void f(int[] iArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            if (iArr.length == 1 && y(a0Var)) {
                A(iArr, eVar, a0Var);
            } else {
                eVar.A0(iArr, 0, iArr.length);
            }
        }

        @Override // gp.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void A(int[] iArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            for (int i11 : iArr) {
                eVar.Y1(i11);
            }
        }

        @Override // gp.a
        public ro.o<?> z(ro.d dVar, Boolean bool) {
            return new e(this, dVar, bool);
        }

        protected e(e eVar, ro.d dVar, Boolean bool) {
            super(eVar, dVar, bool);
        }

        @Override // ep.h
        public ep.h<?> v(bp.h hVar) {
            return this;
        }
    }

    /* JADX INFO: compiled from: StdArraySerializers.java */
    @so.b
    public static class f extends h<long[]> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ro.k f32844e = hp.p.J().O(Long.TYPE);

        public f() {
            super(long[].class);
        }

        @Override // ro.o
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean d(ro.a0 a0Var, long[] jArr) {
            return jArr.length == 0;
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void f(long[] jArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            if (jArr.length == 1 && y(a0Var)) {
                A(jArr, eVar, a0Var);
            } else {
                eVar.C0(jArr, 0, jArr.length);
            }
        }

        @Override // gp.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void A(long[] jArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            for (long j11 : jArr) {
                eVar.Z1(j11);
            }
        }

        @Override // gp.a
        public ro.o<?> z(ro.d dVar, Boolean bool) {
            return new f(this, dVar, bool);
        }

        public f(f fVar, ro.d dVar, Boolean bool) {
            super(fVar, dVar, bool);
        }
    }

    /* JADX INFO: compiled from: StdArraySerializers.java */
    @so.b
    public static class g extends h<short[]> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ro.k f32845e = hp.p.J().O(Short.TYPE);

        public g() {
            super(short[].class);
        }

        @Override // ro.o
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean d(ro.a0 a0Var, short[] sArr) {
            return sArr.length == 0;
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void f(short[] sArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            int length = sArr.length;
            if (length == 1 && y(a0Var)) {
                A(sArr, eVar, a0Var);
                return;
            }
            eVar.q2(sArr, length);
            A(sArr, eVar, a0Var);
            eVar.d1();
        }

        @Override // gp.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public void A(short[] sArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            for (short s11 : sArr) {
                eVar.Y1(s11);
            }
        }

        @Override // gp.a
        public ro.o<?> z(ro.d dVar, Boolean bool) {
            return new g(this, dVar, bool);
        }

        public g(g gVar, ro.d dVar, Boolean bool) {
            super(gVar, dVar, bool);
        }
    }

    /* JADX INFO: compiled from: StdArraySerializers.java */
    protected static abstract class h<T> extends gp.a<T> {
        protected h(Class<T> cls) {
            super(cls);
        }

        protected h(h<T> hVar, ro.d dVar, Boolean bool) {
            super(hVar, dVar, bool);
        }

        @Override // ep.h
        public final ep.h<?> v(bp.h hVar) {
            return this;
        }
    }

    static {
        HashMap<String, ro.o<?>> map = new HashMap<>();
        f32839a = map;
        map.put(boolean[].class.getName(), new a());
        map.put(byte[].class.getName(), new gp.f());
        map.put(char[].class.getName(), new b());
        map.put(short[].class.getName(), new g());
        map.put(int[].class.getName(), new e());
        map.put(long[].class.getName(), new f());
        map.put(float[].class.getName(), new d());
        map.put(double[].class.getName(), new c());
    }

    public static ro.o<?> a(Class<?> cls) {
        return f32839a.get(cls.getName());
    }
}
