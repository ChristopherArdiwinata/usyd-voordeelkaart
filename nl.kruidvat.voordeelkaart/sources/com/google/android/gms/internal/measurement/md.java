package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class md {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f15530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f15531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f15532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ld f15533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f15534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f15535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f15536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final boolean f15537h;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    static {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.md.<clinit>():void");
    }

    private md() {
    }

    static /* synthetic */ boolean A(Object obj, long j11) {
        return ((byte) ((f15533d.f15500a.getInt(obj, (-4) & j11) >>> ((int) ((j11 & 3) << 3))) & 255)) != 0;
    }

    static /* synthetic */ void D(Throwable th2) {
        Logger.getLogger(md.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
    }

    private static int E(Class cls) {
        if (f15535f) {
            return f15533d.f15500a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f15535f) {
            return f15533d.f15500a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i11 = s9.f15654a;
        Field fieldC = c(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = c(Buffer.class, "address");
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j11, byte b11) {
        Unsafe unsafe = f15533d.f15500a;
        long j12 = (-4) & j11;
        int i11 = unsafe.getInt(obj, j12);
        int i12 = ((~((int) j11)) & 3) << 3;
        unsafe.putInt(obj, j12, ((255 & b11) << i12) | (i11 & (~(255 << i12))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j11, byte b11) {
        Unsafe unsafe = f15533d.f15500a;
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        unsafe.putInt(obj, j12, ((255 & b11) << i11) | (unsafe.getInt(obj, j12) & (~(255 << i11))));
    }

    static boolean f() {
        return f15535f;
    }

    static boolean g() {
        return f15534e;
    }

    static Object h(Class cls) {
        try {
            return f15530a.allocateInstance(cls);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        }
    }

    static int i(Object obj, long j11) {
        return f15533d.f15500a.getInt(obj, j11);
    }

    static void j(Object obj, long j11, int i11) {
        f15533d.f15500a.putInt(obj, j11, i11);
    }

    static long k(Object obj, long j11) {
        return f15533d.f15500a.getLong(obj, j11);
    }

    static void l(Object obj, long j11, long j12) {
        f15533d.f15500a.putLong(obj, j11, j12);
    }

    static boolean m(Object obj, long j11) {
        return f15533d.b(obj, j11);
    }

    static void n(Object obj, long j11, boolean z11) {
        f15533d.c(obj, j11, z11);
    }

    static float o(Object obj, long j11) {
        return f15533d.d(obj, j11);
    }

    static void p(Object obj, long j11, float f11) {
        f15533d.e(obj, j11, f11);
    }

    static double q(Object obj, long j11) {
        return f15533d.f(obj, j11);
    }

    static void r(Object obj, long j11, double d11) {
        f15533d.g(obj, j11, d11);
    }

    static Object s(Object obj, long j11) {
        return f15533d.f15500a.getObject(obj, j11);
    }

    static void t(Object obj, long j11, Object obj2) {
        f15533d.f15500a.putObject(obj, j11, obj2);
    }

    static void u(byte[] bArr, long j11, byte b11) {
        f15533d.a(bArr, f15536g + j11, b11);
    }

    static Unsafe v() {
        try {
            return (Unsafe) AccessController.doPrivileged(new id());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean w(Class cls) {
        int i11 = s9.f15654a;
        try {
            Class cls2 = f15531b;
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

    static /* synthetic */ boolean z(Object obj, long j11) {
        return ((byte) ((f15533d.f15500a.getInt(obj, (-4) & j11) >>> ((int) (((~j11) & 3) << 3))) & 255)) != 0;
    }
}
