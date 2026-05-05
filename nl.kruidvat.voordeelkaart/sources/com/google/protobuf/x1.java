package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: UnsafeUtil.java */
/* JADX INFO: loaded from: classes4.dex */
final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f20532a = H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f20533b = com.google.protobuf.d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f20534c = q(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f20535d = q(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f20536e = F();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f20537f = X();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f20538g = W();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f20539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f20540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f20541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f20542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f20543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f20544m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f20545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f20546o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f20547p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f20548q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f20549r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f20550s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f20551t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f20552u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f20553v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f20554w;

    /* JADX INFO: compiled from: UnsafeUtil.java */
    class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.x1.e
        public void c(long j11, byte[] bArr, long j12, long j13) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.x1.e
        public boolean d(Object obj, long j11) {
            return x1.f20554w ? x1.u(obj, j11) : x1.v(obj, j11);
        }

        @Override // com.google.protobuf.x1.e
        public byte e(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.x1.e
        public byte f(Object obj, long j11) {
            return x1.f20554w ? x1.y(obj, j11) : x1.z(obj, j11);
        }

        @Override // com.google.protobuf.x1.e
        public double g(Object obj, long j11) {
            return Double.longBitsToDouble(k(obj, j11));
        }

        @Override // com.google.protobuf.x1.e
        public float h(Object obj, long j11) {
            return Float.intBitsToFloat(i(obj, j11));
        }

        @Override // com.google.protobuf.x1.e
        public long j(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.x1.e
        public void n(Object obj, long j11, boolean z11) {
            if (x1.f20554w) {
                x1.M(obj, j11, z11);
            } else {
                x1.N(obj, j11, z11);
            }
        }

        @Override // com.google.protobuf.x1.e
        public void o(Object obj, long j11, byte b11) {
            if (x1.f20554w) {
                x1.P(obj, j11, b11);
            } else {
                x1.Q(obj, j11, b11);
            }
        }

        @Override // com.google.protobuf.x1.e
        public void p(Object obj, long j11, double d11) {
            s(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // com.google.protobuf.x1.e
        public void q(Object obj, long j11, float f11) {
            r(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.protobuf.x1.e
        public boolean v() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.x1.e
        public void c(long j11, byte[] bArr, long j12, long j13) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.x1.e
        public boolean d(Object obj, long j11) {
            return x1.f20554w ? x1.u(obj, j11) : x1.v(obj, j11);
        }

        @Override // com.google.protobuf.x1.e
        public byte e(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.x1.e
        public byte f(Object obj, long j11) {
            return x1.f20554w ? x1.y(obj, j11) : x1.z(obj, j11);
        }

        @Override // com.google.protobuf.x1.e
        public double g(Object obj, long j11) {
            return Double.longBitsToDouble(k(obj, j11));
        }

        @Override // com.google.protobuf.x1.e
        public float h(Object obj, long j11) {
            return Float.intBitsToFloat(i(obj, j11));
        }

        @Override // com.google.protobuf.x1.e
        public long j(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.x1.e
        public void n(Object obj, long j11, boolean z11) {
            if (x1.f20554w) {
                x1.M(obj, j11, z11);
            } else {
                x1.N(obj, j11, z11);
            }
        }

        @Override // com.google.protobuf.x1.e
        public void o(Object obj, long j11, byte b11) {
            if (x1.f20554w) {
                x1.P(obj, j11, b11);
            } else {
                x1.Q(obj, j11, b11);
            }
        }

        @Override // com.google.protobuf.x1.e
        public void p(Object obj, long j11, double d11) {
            s(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // com.google.protobuf.x1.e
        public void q(Object obj, long j11, float f11) {
            r(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.protobuf.x1.e
        public boolean v() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.x1.e
        public void c(long j11, byte[] bArr, long j12, long j13) {
            this.f20555a.copyMemory((Object) null, j11, bArr, x1.f20539h + j12, j13);
        }

        @Override // com.google.protobuf.x1.e
        public boolean d(Object obj, long j11) {
            return this.f20555a.getBoolean(obj, j11);
        }

        @Override // com.google.protobuf.x1.e
        public byte e(long j11) {
            return this.f20555a.getByte(j11);
        }

        @Override // com.google.protobuf.x1.e
        public byte f(Object obj, long j11) {
            return this.f20555a.getByte(obj, j11);
        }

        @Override // com.google.protobuf.x1.e
        public double g(Object obj, long j11) {
            return this.f20555a.getDouble(obj, j11);
        }

        @Override // com.google.protobuf.x1.e
        public float h(Object obj, long j11) {
            return this.f20555a.getFloat(obj, j11);
        }

        @Override // com.google.protobuf.x1.e
        public long j(long j11) {
            return this.f20555a.getLong(j11);
        }

        @Override // com.google.protobuf.x1.e
        public void n(Object obj, long j11, boolean z11) {
            this.f20555a.putBoolean(obj, j11, z11);
        }

        @Override // com.google.protobuf.x1.e
        public void o(Object obj, long j11, byte b11) {
            this.f20555a.putByte(obj, j11, b11);
        }

        @Override // com.google.protobuf.x1.e
        public void p(Object obj, long j11, double d11) {
            this.f20555a.putDouble(obj, j11, d11);
        }

        @Override // com.google.protobuf.x1.e
        public void q(Object obj, long j11, float f11) {
            this.f20555a.putFloat(obj, j11, f11);
        }

        @Override // com.google.protobuf.x1.e
        public boolean u() {
            if (!super.u()) {
                return false;
            }
            try {
                Class<?> cls = this.f20555a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th2) {
                x1.K(th2);
                return false;
            }
        }

        @Override // com.google.protobuf.x1.e
        public boolean v() {
            if (!super.v()) {
                return false;
            }
            try {
                Class<?> cls = this.f20555a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th2) {
                x1.K(th2);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f20555a;

        e(Unsafe unsafe) {
            this.f20555a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f20555a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f20555a.arrayIndexScale(cls);
        }

        public abstract void c(long j11, byte[] bArr, long j12, long j13);

        public abstract boolean d(Object obj, long j11);

        public abstract byte e(long j11);

        public abstract byte f(Object obj, long j11);

        public abstract double g(Object obj, long j11);

        public abstract float h(Object obj, long j11);

        public final int i(Object obj, long j11) {
            return this.f20555a.getInt(obj, j11);
        }

        public abstract long j(long j11);

        public final long k(Object obj, long j11) {
            return this.f20555a.getLong(obj, j11);
        }

        public final Object l(Object obj, long j11) {
            return this.f20555a.getObject(obj, j11);
        }

        public final long m(Field field) {
            return this.f20555a.objectFieldOffset(field);
        }

        public abstract void n(Object obj, long j11, boolean z11);

        public abstract void o(Object obj, long j11, byte b11);

        public abstract void p(Object obj, long j11, double d11);

        public abstract void q(Object obj, long j11, float f11);

        public final void r(Object obj, long j11, int i11) {
            this.f20555a.putInt(obj, j11, i11);
        }

        public final void s(Object obj, long j11, long j12) {
            this.f20555a.putLong(obj, j11, j12);
        }

        public final void t(Object obj, long j11, Object obj2) {
            this.f20555a.putObject(obj, j11, obj2);
        }

        public boolean u() {
            Unsafe unsafe = this.f20555a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th2) {
                x1.K(th2);
                return false;
            }
        }

        public boolean v() {
            Unsafe unsafe = this.f20555a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return x1.o() != null;
            } catch (Throwable th2) {
                x1.K(th2);
                return false;
            }
        }
    }

    static {
        long jM = m(byte[].class);
        f20539h = jM;
        f20540i = m(boolean[].class);
        f20541j = n(boolean[].class);
        f20542k = m(int[].class);
        f20543l = n(int[].class);
        f20544m = m(long[].class);
        f20545n = n(long[].class);
        f20546o = m(float[].class);
        f20547p = n(float[].class);
        f20548q = m(double[].class);
        f20549r = n(double[].class);
        f20550s = m(Object[].class);
        f20551t = n(Object[].class);
        f20552u = s(o());
        f20553v = (int) (jM & 7);
        f20554w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private x1() {
    }

    static double A(Object obj, long j11) {
        return f20536e.g(obj, j11);
    }

    static float B(Object obj, long j11) {
        return f20536e.h(obj, j11);
    }

    static int C(Object obj, long j11) {
        return f20536e.i(obj, j11);
    }

    static long D(long j11) {
        return f20536e.j(j11);
    }

    static long E(Object obj, long j11) {
        return f20536e.k(obj, j11);
    }

    private static e F() {
        Unsafe unsafe = f20532a;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (f20534c) {
            return new c(unsafe);
        }
        if (f20535d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object G(Object obj, long j11) {
        return f20536e.l(obj, j11);
    }

    static Unsafe H() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean I() {
        return f20538g;
    }

    static boolean J() {
        return f20537f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void K(Throwable th2) {
        Logger.getLogger(x1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    static void L(Object obj, long j11, boolean z11) {
        f20536e.n(obj, j11, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M(Object obj, long j11, boolean z11) {
        P(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void N(Object obj, long j11, boolean z11) {
        Q(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    static void O(byte[] bArr, long j11, byte b11) {
        f20536e.o(bArr, f20539h + j11, b11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int iC = C(obj, j12);
        int i11 = ((~((int) j11)) & 3) << 3;
        T(obj, j12, ((255 & b11) << i11) | (iC & (~(255 << i11))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Q(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        T(obj, j12, ((255 & b11) << i11) | (C(obj, j12) & (~(255 << i11))));
    }

    static void R(Object obj, long j11, double d11) {
        f20536e.p(obj, j11, d11);
    }

    static void S(Object obj, long j11, float f11) {
        f20536e.q(obj, j11, f11);
    }

    static void T(Object obj, long j11, int i11) {
        f20536e.r(obj, j11, i11);
    }

    static void U(Object obj, long j11, long j12) {
        f20536e.s(obj, j11, j12);
    }

    static void V(Object obj, long j11, Object obj2) {
        f20536e.t(obj, j11, obj2);
    }

    private static boolean W() {
        e eVar = f20536e;
        if (eVar == null) {
            return false;
        }
        return eVar.u();
    }

    private static boolean X() {
        e eVar = f20536e;
        if (eVar == null) {
            return false;
        }
        return eVar.v();
    }

    static long k(ByteBuffer byteBuffer) {
        return f20536e.k(byteBuffer, f20552u);
    }

    static <T> T l(Class<T> cls) {
        try {
            return (T) f20532a.allocateInstance(cls);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        }
    }

    private static int m(Class<?> cls) {
        if (f20538g) {
            return f20536e.a(cls);
        }
        return -1;
    }

    private static int n(Class<?> cls) {
        if (f20538g) {
            return f20536e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field o() {
        Field fieldR;
        if (com.google.protobuf.d.c() && (fieldR = r(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldR;
        }
        Field fieldR2 = r(Buffer.class, "address");
        if (fieldR2 == null || fieldR2.getType() != Long.TYPE) {
            return null;
        }
        return fieldR2;
    }

    static void p(long j11, byte[] bArr, long j12, long j13) {
        f20536e.c(j11, bArr, j12, j13);
    }

    static boolean q(Class<?> cls) {
        if (!com.google.protobuf.d.c()) {
            return false;
        }
        try {
            Class<?> cls2 = f20533b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field r(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long s(Field field) {
        e eVar;
        if (field == null || (eVar = f20536e) == null) {
            return -1L;
        }
        return eVar.m(field);
    }

    static boolean t(Object obj, long j11) {
        return f20536e.d(obj, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean u(Object obj, long j11) {
        return y(obj, j11) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean v(Object obj, long j11) {
        return z(obj, j11) != 0;
    }

    static byte w(long j11) {
        return f20536e.e(j11);
    }

    static byte x(byte[] bArr, long j11) {
        return f20536e.f(bArr, f20539h + j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte y(Object obj, long j11) {
        return (byte) ((C(obj, (-4) & j11) >>> ((int) (((~j11) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte z(Object obj, long j11) {
        return (byte) ((C(obj, (-4) & j11) >>> ((int) ((j11 & 3) << 3))) & 255);
    }
}
