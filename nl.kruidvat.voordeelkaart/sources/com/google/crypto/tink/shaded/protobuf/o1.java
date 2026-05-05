package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: UnsafeUtil.java */
/* JADX INFO: loaded from: classes4.dex */
final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f18853a = D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f18854b = com.google.crypto.tink.shaded.protobuf.d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f18855c = o(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f18856d = o(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f18857e = B();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f18858f = T();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f18859g = S();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f18860h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f18861i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f18862j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f18863k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f18864l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f18865m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f18866n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f18867o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f18868p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f18869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f18870r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f18871s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f18872t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f18873u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f18874v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f18875w;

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

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public boolean c(Object obj, long j11) {
            return o1.f18875w ? o1.s(obj, j11) : o1.t(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public byte d(Object obj, long j11) {
            return o1.f18875w ? o1.v(obj, j11) : o1.w(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public double e(Object obj, long j11) {
            return Double.longBitsToDouble(h(obj, j11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public float f(Object obj, long j11) {
            return Float.intBitsToFloat(g(obj, j11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void k(Object obj, long j11, boolean z11) {
            if (o1.f18875w) {
                o1.I(obj, j11, z11);
            } else {
                o1.J(obj, j11, z11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void l(Object obj, long j11, byte b11) {
            if (o1.f18875w) {
                o1.L(obj, j11, b11);
            } else {
                o1.M(obj, j11, b11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void m(Object obj, long j11, double d11) {
            p(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void n(Object obj, long j11, float f11) {
            o(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public boolean c(Object obj, long j11) {
            return o1.f18875w ? o1.s(obj, j11) : o1.t(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public byte d(Object obj, long j11) {
            return o1.f18875w ? o1.v(obj, j11) : o1.w(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public double e(Object obj, long j11) {
            return Double.longBitsToDouble(h(obj, j11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public float f(Object obj, long j11) {
            return Float.intBitsToFloat(g(obj, j11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void k(Object obj, long j11, boolean z11) {
            if (o1.f18875w) {
                o1.I(obj, j11, z11);
            } else {
                o1.J(obj, j11, z11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void l(Object obj, long j11, byte b11) {
            if (o1.f18875w) {
                o1.L(obj, j11, b11);
            } else {
                o1.M(obj, j11, b11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void m(Object obj, long j11, double d11) {
            p(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void n(Object obj, long j11, float f11) {
            o(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public boolean c(Object obj, long j11) {
            return this.f18876a.getBoolean(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public byte d(Object obj, long j11) {
            return this.f18876a.getByte(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public double e(Object obj, long j11) {
            return this.f18876a.getDouble(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public float f(Object obj, long j11) {
            return this.f18876a.getFloat(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void k(Object obj, long j11, boolean z11) {
            this.f18876a.putBoolean(obj, j11, z11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void l(Object obj, long j11, byte b11) {
            this.f18876a.putByte(obj, j11, b11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void m(Object obj, long j11, double d11) {
            this.f18876a.putDouble(obj, j11, d11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public void n(Object obj, long j11, float f11) {
            this.f18876a.putFloat(obj, j11, f11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f18876a.getClass();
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
                o1.G(th2);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o1.e
        public boolean s() {
            if (!super.s()) {
                return false;
            }
            try {
                Class<?> cls = this.f18876a.getClass();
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
                o1.G(th2);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f18876a;

        e(Unsafe unsafe) {
            this.f18876a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f18876a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f18876a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j11);

        public abstract byte d(Object obj, long j11);

        public abstract double e(Object obj, long j11);

        public abstract float f(Object obj, long j11);

        public final int g(Object obj, long j11) {
            return this.f18876a.getInt(obj, j11);
        }

        public final long h(Object obj, long j11) {
            return this.f18876a.getLong(obj, j11);
        }

        public final Object i(Object obj, long j11) {
            return this.f18876a.getObject(obj, j11);
        }

        public final long j(Field field) {
            return this.f18876a.objectFieldOffset(field);
        }

        public abstract void k(Object obj, long j11, boolean z11);

        public abstract void l(Object obj, long j11, byte b11);

        public abstract void m(Object obj, long j11, double d11);

        public abstract void n(Object obj, long j11, float f11);

        public final void o(Object obj, long j11, int i11) {
            this.f18876a.putInt(obj, j11, i11);
        }

        public final void p(Object obj, long j11, long j12) {
            this.f18876a.putLong(obj, j11, j12);
        }

        public final void q(Object obj, long j11, Object obj2) {
            this.f18876a.putObject(obj, j11, obj2);
        }

        public boolean r() {
            Unsafe unsafe = this.f18876a;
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
                o1.G(th2);
                return false;
            }
        }

        public boolean s() {
            Unsafe unsafe = this.f18876a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return o1.n() != null;
            } catch (Throwable th2) {
                o1.G(th2);
                return false;
            }
        }
    }

    static {
        long jL = l(byte[].class);
        f18860h = jL;
        f18861i = l(boolean[].class);
        f18862j = m(boolean[].class);
        f18863k = l(int[].class);
        f18864l = m(int[].class);
        f18865m = l(long[].class);
        f18866n = m(long[].class);
        f18867o = l(float[].class);
        f18868p = m(float[].class);
        f18869q = l(double[].class);
        f18870r = m(double[].class);
        f18871s = l(Object[].class);
        f18872t = m(Object[].class);
        f18873u = q(n());
        f18874v = (int) (jL & 7);
        f18875w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private o1() {
    }

    static long A(Object obj, long j11) {
        return f18857e.h(obj, j11);
    }

    private static e B() {
        Unsafe unsafe = f18853a;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.crypto.tink.shaded.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (f18855c) {
            return new c(unsafe);
        }
        if (f18856d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object C(Object obj, long j11) {
        return f18857e.i(obj, j11);
    }

    static Unsafe D() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean E() {
        return f18859g;
    }

    static boolean F() {
        return f18858f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Throwable th2) {
        Logger.getLogger(o1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    static void H(Object obj, long j11, boolean z11) {
        f18857e.k(obj, j11, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Object obj, long j11, boolean z11) {
        L(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j11, boolean z11) {
        M(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    static void K(byte[] bArr, long j11, byte b11) {
        f18857e.l(bArr, f18860h + j11, b11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void L(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int iZ = z(obj, j12);
        int i11 = ((~((int) j11)) & 3) << 3;
        P(obj, j12, ((255 & b11) << i11) | (iZ & (~(255 << i11))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        P(obj, j12, ((255 & b11) << i11) | (z(obj, j12) & (~(255 << i11))));
    }

    static void N(Object obj, long j11, double d11) {
        f18857e.m(obj, j11, d11);
    }

    static void O(Object obj, long j11, float f11) {
        f18857e.n(obj, j11, f11);
    }

    static void P(Object obj, long j11, int i11) {
        f18857e.o(obj, j11, i11);
    }

    static void Q(Object obj, long j11, long j12) {
        f18857e.p(obj, j11, j12);
    }

    static void R(Object obj, long j11, Object obj2) {
        f18857e.q(obj, j11, obj2);
    }

    private static boolean S() {
        e eVar = f18857e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    private static boolean T() {
        e eVar = f18857e;
        if (eVar == null) {
            return false;
        }
        return eVar.s();
    }

    static <T> T k(Class<T> cls) {
        try {
            return (T) f18853a.allocateInstance(cls);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        }
    }

    private static int l(Class<?> cls) {
        if (f18859g) {
            return f18857e.a(cls);
        }
        return -1;
    }

    private static int m(Class<?> cls) {
        if (f18859g) {
            return f18857e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field n() {
        Field fieldP;
        if (com.google.crypto.tink.shaded.protobuf.d.c() && (fieldP = p(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldP;
        }
        Field fieldP2 = p(Buffer.class, "address");
        if (fieldP2 == null || fieldP2.getType() != Long.TYPE) {
            return null;
        }
        return fieldP2;
    }

    static boolean o(Class<?> cls) {
        if (!com.google.crypto.tink.shaded.protobuf.d.c()) {
            return false;
        }
        try {
            Class<?> cls2 = f18854b;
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

    private static Field p(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long q(Field field) {
        e eVar;
        if (field == null || (eVar = f18857e) == null) {
            return -1L;
        }
        return eVar.j(field);
    }

    static boolean r(Object obj, long j11) {
        return f18857e.c(obj, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean s(Object obj, long j11) {
        return v(obj, j11) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(Object obj, long j11) {
        return w(obj, j11) != 0;
    }

    static byte u(byte[] bArr, long j11) {
        return f18857e.d(bArr, f18860h + j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte v(Object obj, long j11) {
        return (byte) ((z(obj, (-4) & j11) >>> ((int) (((~j11) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte w(Object obj, long j11) {
        return (byte) ((z(obj, (-4) & j11) >>> ((int) ((j11 & 3) << 3))) & 255);
    }

    static double x(Object obj, long j11) {
        return f18857e.e(obj, j11);
    }

    static float y(Object obj, long j11) {
        return f18857e.f(obj, j11);
    }

    static int z(Object obj, long j11) {
        return f18857e.g(obj, j11);
    }
}
