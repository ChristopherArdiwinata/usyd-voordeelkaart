package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import fp.k;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: compiled from: StdKeySerializers.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final ro.o<Object> f32852a = new g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final ro.o<Object> f32853b = new d();

    /* JADX INFO: compiled from: StdKeySerializers.java */
    public static class a extends j0<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final int f32854c;

        public a(int i11, Class<?> cls) {
            super(cls, false);
            this.f32854c = i11;
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            String strValueOf;
            switch (this.f32854c) {
                case 1:
                    a0Var.D((Date) obj, eVar);
                    break;
                case 2:
                    a0Var.C(((Calendar) obj).getTimeInMillis(), eVar);
                    break;
                case 3:
                    eVar.U1(((Class) obj).getName());
                    break;
                case 4:
                    if (a0Var.n0(ro.z.WRITE_ENUMS_USING_TO_STRING)) {
                        strValueOf = obj.toString();
                    } else {
                        Enum r32 = (Enum) obj;
                        strValueOf = a0Var.n0(ro.z.WRITE_ENUM_KEYS_USING_INDEX) ? String.valueOf(r32.ordinal()) : r32.name();
                    }
                    eVar.U1(strValueOf);
                    break;
                case 5:
                case 6:
                    eVar.S1(((Number) obj).longValue());
                    break;
                case 7:
                    eVar.U1(a0Var.k().h().h((byte[]) obj));
                    break;
                default:
                    eVar.U1(obj.toString());
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: StdKeySerializers.java */
    public static class b extends j0<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected transient fp.k f32855c;

        public b() {
            super(String.class, false);
            this.f32855c = fp.k.c();
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            Class<?> cls = obj.getClass();
            fp.k kVar = this.f32855c;
            ro.o<Object> oVarJ = kVar.j(cls);
            if (oVarJ == null) {
                oVarJ = v(kVar, cls, a0Var);
            }
            oVarJ.f(obj, eVar, a0Var);
        }

        protected ro.o<Object> v(fp.k kVar, Class<?> cls, ro.a0 a0Var) throws JsonMappingException {
            if (cls == Object.class) {
                a aVar = new a(8, cls);
                this.f32855c = kVar.i(cls, aVar);
                return aVar;
            }
            k.d dVarD = kVar.d(cls, a0Var, null);
            fp.k kVar2 = dVarD.f30596b;
            if (kVar != kVar2) {
                this.f32855c = kVar2;
            }
            return dVarD.f30595a;
        }
    }

    /* JADX INFO: compiled from: StdKeySerializers.java */
    public static class c extends j0<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final ip.l f32856c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final ip.l f32857d;

        protected c(Class<?> cls, ip.l lVar, ip.l lVar2) {
            super(cls, false);
            this.f32856c = lVar;
            this.f32857d = lVar2;
        }

        public static c v(Class<?> cls, ip.l lVar, ip.l lVar2) {
            return new c(cls, lVar, lVar2);
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            if (a0Var.n0(ro.z.WRITE_ENUMS_USING_TO_STRING)) {
                eVar.U1(obj.toString());
                return;
            }
            Enum<?> r22 = (Enum) obj;
            ip.l lVar = this.f32857d;
            if (lVar != null) {
                eVar.T1(lVar.f(r22));
            } else if (a0Var.n0(ro.z.WRITE_ENUM_KEYS_USING_INDEX)) {
                eVar.U1(String.valueOf(r22.ordinal()));
            } else {
                eVar.T1(this.f32856c.f(r22));
            }
        }
    }

    /* JADX INFO: compiled from: StdKeySerializers.java */
    public static class d extends j0<Object> {
        public d() {
            super(String.class, false);
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.U1((String) obj);
        }
    }

    public static ro.o<Object> a(ro.y yVar, Class<?> cls, yo.d dVar) {
        if (cls != null) {
            if (cls == Enum.class) {
                return new b();
            }
            if (ip.h.M(cls)) {
                return c.v(cls, ip.l.c(yVar, cls), m.z(yVar, cls, dVar));
            }
        }
        return new a(8, cls);
    }

    public static ro.o<Object> b(ro.y yVar, Class<?> cls, boolean z11) {
        if (cls == null || cls == Object.class) {
            return new b();
        }
        if (cls == String.class) {
            return f32853b;
        }
        if (cls.isPrimitive()) {
            cls = ip.h.p0(cls);
        }
        if (cls == Integer.class) {
            return new a(5, cls);
        }
        if (cls == Long.class) {
            return new a(6, cls);
        }
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls)) {
            return new a(8, cls);
        }
        if (cls == Class.class) {
            return new a(3, cls);
        }
        if (Date.class.isAssignableFrom(cls)) {
            return new a(1, cls);
        }
        if (Calendar.class.isAssignableFrom(cls)) {
            return new a(2, cls);
        }
        if (cls == UUID.class) {
            return new a(8, cls);
        }
        if (cls == byte[].class) {
            return new a(7, cls);
        }
        if (z11) {
            return new a(8, cls);
        }
        return null;
    }
}
