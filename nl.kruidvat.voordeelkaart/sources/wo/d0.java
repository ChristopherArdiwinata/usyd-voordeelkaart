package wo;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: StdKeyDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class d0 extends ro.p implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f84373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Class<?> f84374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final p<?> f84375c;

    /* JADX INFO: compiled from: StdKeyDeserializer.java */
    static final class a extends ro.p implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Class<?> f84376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final ro.l<?> f84377b;

        protected a(Class<?> cls, ro.l<?> lVar) {
            this.f84376a = cls;
            this.f84377b = lVar;
        }

        @Override // ro.p
        public final Object a(String str, ro.g gVar) throws IOException {
            if (str == null) {
                return null;
            }
            ip.b0 b0VarX = gVar.x();
            b0VarX.v2(str);
            try {
                com.fasterxml.jackson.core.g gVarM2 = b0VarX.M2();
                gVarM2.p2();
                Object objE = this.f84377b.e(gVarM2, gVar);
                return objE != null ? objE : gVar.m0(this.f84376a, str, "not a valid representation", new Object[0]);
            } catch (Exception e11) {
                return gVar.m0(this.f84376a, str, "not a valid representation: %s", e11.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: StdKeyDeserializer.java */
    @so.b
    static final class b extends d0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final ip.k f84378d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final yo.l f84379e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected volatile ip.k f84380f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected volatile ip.k f84381g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected final ip.k f84382h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected final Enum<?> f84383i;

        protected b(ip.k kVar, yo.l lVar, ip.k kVar2) {
            super(-1, kVar.s());
            this.f84378d = kVar;
            this.f84379e = lVar;
            this.f84383i = kVar.r();
            this.f84382h = kVar2;
        }

        private ip.k h(ro.g gVar) {
            ip.k kVarN;
            ip.k kVar = this.f84381g;
            if (kVar != null) {
                return kVar;
            }
            synchronized (this) {
                try {
                    kVarN = this.f84381g;
                    if (kVarN == null) {
                        kVarN = ip.k.n(gVar.k(), this.f84378d.s());
                        this.f84381g = kVarN;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return kVarN;
        }

        private ip.k i(ro.g gVar) {
            ip.k kVarP;
            ip.k kVar = this.f84380f;
            if (kVar != null) {
                return kVar;
            }
            synchronized (this) {
                try {
                    kVarP = this.f84380f;
                    if (kVarP == null) {
                        kVarP = ip.k.p(gVar.k(), this.f84378d.s());
                        this.f84380f = kVarP;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return kVarP;
        }

        @Override // wo.d0
        public Object b(String str, ro.g gVar) throws IOException {
            yo.l lVar = this.f84379e;
            if (lVar != null) {
                try {
                    return lVar.s(str);
                } catch (Exception e11) {
                    ip.h.m0(e11);
                }
            }
            ip.k kVarJ = j(gVar);
            Enum<?> enumQ = kVarJ.q(str);
            if (enumQ == null && gVar.v0(to.n.READ_ENUM_KEYS_USING_INDEX)) {
                kVarJ = h(gVar);
                enumQ = kVarJ.q(str);
            }
            return enumQ == null ? (this.f84383i == null || !gVar.t0(ro.h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) ? !gVar.t0(ro.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL) ? gVar.m0(this.f84374b, str, "not one of the values accepted for Enum class: %s", kVarJ.t()) : enumQ : this.f84383i : enumQ;
        }

        protected ip.k j(ro.g gVar) {
            ip.k kVar = this.f84382h;
            return kVar != null ? kVar : gVar.t0(ro.h.READ_ENUMS_USING_TO_STRING) ? i(gVar) : this.f84378d;
        }
    }

    /* JADX INFO: compiled from: StdKeyDeserializer.java */
    static final class c extends d0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final Constructor<?> f84384d;

        public c(Constructor<?> constructor) {
            super(-1, constructor.getDeclaringClass());
            this.f84384d = constructor;
        }

        @Override // wo.d0
        public Object b(String str, ro.g gVar) throws Exception {
            return this.f84384d.newInstance(str);
        }
    }

    /* JADX INFO: compiled from: StdKeyDeserializer.java */
    static final class d extends d0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Method f84385d;

        public d(Method method) {
            super(-1, method.getDeclaringClass());
            this.f84385d = method;
        }

        @Override // wo.d0
        public Object b(String str, ro.g gVar) throws Exception {
            return this.f84385d.invoke(null, str);
        }
    }

    protected d0(int i11, Class<?> cls) {
        this(i11, cls, null);
    }

    public static d0 g(Class<?> cls) {
        int i11;
        if (cls == String.class || cls == Object.class || cls == CharSequence.class || cls == Serializable.class) {
            return e.h(cls);
        }
        if (cls == UUID.class) {
            i11 = 12;
        } else if (cls == Integer.class) {
            i11 = 5;
        } else if (cls == Long.class) {
            i11 = 6;
        } else if (cls == Date.class) {
            i11 = 10;
        } else if (cls == Calendar.class) {
            i11 = 11;
        } else if (cls == Boolean.class) {
            i11 = 1;
        } else if (cls == Byte.class) {
            i11 = 2;
        } else if (cls == Character.class) {
            i11 = 4;
        } else if (cls == Short.class) {
            i11 = 3;
        } else if (cls == Float.class) {
            i11 = 7;
        } else if (cls == Double.class) {
            i11 = 8;
        } else if (cls == URI.class) {
            i11 = 13;
        } else if (cls == URL.class) {
            i11 = 14;
        } else if (cls == Class.class) {
            i11 = 15;
        } else {
            if (cls == Locale.class) {
                return new d0(9, cls, p.Z0(Locale.class));
            }
            if (cls == Currency.class) {
                return new d0(16, cls, p.Z0(Currency.class));
            }
            if (cls != byte[].class) {
                return null;
            }
            i11 = 17;
        }
        return new d0(i11, cls);
    }

    @Override // ro.p
    public Object a(String str, ro.g gVar) throws IOException {
        if (str == null) {
            return null;
        }
        try {
            Object objB = b(str, gVar);
            if (objB != null) {
                return objB;
            }
            if (ip.h.M(this.f84374b) && gVar.k().l0(ro.h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            return gVar.m0(this.f84374b, str, "not a valid representation", new Object[0]);
        } catch (Exception e11) {
            return gVar.m0(this.f84374b, str, "not a valid representation, problem: (%s) %s", e11.getClass().getName(), ip.h.o(e11));
        }
    }

    protected Object b(String str, ro.g gVar) throws Exception {
        switch (this.f84373a) {
            case 1:
                return "true".equals(str) ? Boolean.TRUE : "false".equals(str) ? Boolean.FALSE : gVar.m0(this.f84374b, str, "value not 'true' or 'false'", new Object[0]);
            case 2:
                int iD = d(str);
                return (iD < -128 || iD > 255) ? gVar.m0(this.f84374b, str, "overflow, value cannot be represented as 8-bit value", new Object[0]) : Byte.valueOf((byte) iD);
            case 3:
                int iD2 = d(str);
                return (iD2 < -32768 || iD2 > 32767) ? gVar.m0(this.f84374b, str, "overflow, value cannot be represented as 16-bit value", new Object[0]) : Short.valueOf((short) iD2);
            case 4:
                return str.length() == 1 ? Character.valueOf(str.charAt(0)) : gVar.m0(this.f84374b, str, "can only convert 1-character Strings", new Object[0]);
            case 5:
                return Integer.valueOf(d(str));
            case 6:
                return Long.valueOf(e(str));
            case 7:
                return Float.valueOf((float) c(str));
            case 8:
                return Double.valueOf(c(str));
            case 9:
                try {
                    return this.f84375c.T0(str, gVar);
                } catch (IllegalArgumentException e11) {
                    return f(gVar, str, e11);
                }
            case 10:
                return gVar.z0(str);
            case 11:
                return gVar.A(gVar.z0(str));
            case 12:
                try {
                    return UUID.fromString(str);
                } catch (Exception e12) {
                    return f(gVar, str, e12);
                }
            case 13:
                try {
                    return URI.create(str);
                } catch (Exception e13) {
                    return f(gVar, str, e13);
                }
            case 14:
                try {
                    return new URL(str);
                } catch (MalformedURLException e14) {
                    return f(gVar, str, e14);
                }
            case 15:
                try {
                    return gVar.F(str);
                } catch (Exception unused) {
                    return gVar.m0(this.f84374b, str, "unable to parse key as Class", new Object[0]);
                }
            case 16:
                try {
                    return this.f84375c.T0(str, gVar);
                } catch (IllegalArgumentException e15) {
                    return f(gVar, str, e15);
                }
            case 17:
                try {
                    return gVar.k().h().f(str);
                } catch (IllegalArgumentException e16) {
                    return f(gVar, str, e16);
                }
            default:
                throw new IllegalStateException("Internal error: unknown key type " + this.f84374b);
        }
    }

    protected double c(String str) throws IllegalArgumentException {
        return ko.h.h(str);
    }

    protected int d(String str) throws IllegalArgumentException {
        return ko.h.k(str);
    }

    protected long e(String str) throws IllegalArgumentException {
        return ko.h.m(str);
    }

    protected Object f(ro.g gVar, String str, Exception exc) throws IOException {
        return gVar.m0(this.f84374b, str, "problem: %s", ip.h.o(exc));
    }

    protected d0(int i11, Class<?> cls, p<?> pVar) {
        this.f84373a = i11;
        this.f84374b = cls;
        this.f84375c = pVar;
    }

    /* JADX INFO: compiled from: StdKeyDeserializer.java */
    @so.b
    static final class e extends d0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final e f84386d = new e(String.class);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final e f84387e = new e(Object.class);

        private e(Class<?> cls) {
            super(-1, cls);
        }

        public static e h(Class<?> cls) {
            return cls == String.class ? f84386d : cls == Object.class ? f84387e : new e(cls);
        }

        @Override // wo.d0, ro.p
        public Object a(String str, ro.g gVar) throws IOException {
            return str;
        }
    }
}
