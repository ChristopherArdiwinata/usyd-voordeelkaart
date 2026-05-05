package gp;

import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

/* JADX INFO: compiled from: NumberSerializers.java */
/* JADX INFO: loaded from: classes4.dex */
public class x {

    /* JADX INFO: compiled from: NumberSerializers.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32910a;

        static {
            int[] iArr = new int[k.c.values().length];
            f32910a = iArr;
            try {
                iArr[k.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: NumberSerializers.java */
    public static abstract class b<T> extends i0<T> implements ep.i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final g.b f32911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final String f32912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final boolean f32913e;

        protected b(Class<?> cls, g.b bVar, String str) {
            super(cls, false);
            this.f32911c = bVar;
            this.f32912d = str;
            this.f32913e = bVar == g.b.INT || bVar == g.b.LONG || bVar == g.b.BIG_INTEGER;
        }

        @Override // ep.i
        public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
            k.d dVarP = p(a0Var, dVar, c());
            return (dVarP == null || a.f32910a[dVarP.i().ordinal()] != 1) ? this : c() == BigDecimal.class ? w.v() : n0.f32867c;
        }
    }

    /* JADX INFO: compiled from: NumberSerializers.java */
    @so.b
    public static class c extends b<Object> {
        public c(Class<?> cls) {
            super(cls, g.b.DOUBLE, "number");
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.W1(((Double) obj).doubleValue());
        }

        @Override // gp.i0, ro.o
        public void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
            Double d11 = (Double) obj;
            if (!ko.i.h(d11.doubleValue())) {
                eVar.W1(d11.doubleValue());
                return;
            }
            po.b bVarG = hVar.g(eVar, hVar.d(obj, com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT));
            eVar.W1(d11.doubleValue());
            hVar.h(eVar, bVarG);
        }
    }

    /* JADX INFO: compiled from: NumberSerializers.java */
    @so.b
    public static class d extends b<Object> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final d f32914f = new d();

        public d() {
            super(Float.class, g.b.FLOAT, "number");
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.X1(((Float) obj).floatValue());
        }
    }

    /* JADX INFO: compiled from: NumberSerializers.java */
    @so.b
    public static class e extends b<Object> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final e f32915f = new e();

        public e() {
            super(Number.class, g.b.INT, "integer");
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.Y1(((Number) obj).intValue());
        }
    }

    /* JADX INFO: compiled from: NumberSerializers.java */
    @so.b
    public static class f extends b<Object> {
        public f(Class<?> cls) {
            super(cls, g.b.INT, "integer");
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.Y1(((Integer) obj).intValue());
        }

        @Override // gp.i0, ro.o
        public void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
            f(obj, eVar, a0Var);
        }
    }

    /* JADX INFO: compiled from: NumberSerializers.java */
    @so.b
    public static class g extends b<Object> {
        public g(Class<?> cls) {
            super(cls, g.b.LONG, "integer");
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.Z1(((Long) obj).longValue());
        }
    }

    /* JADX INFO: compiled from: NumberSerializers.java */
    @so.b
    public static class h extends b<Object> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final h f32916f = new h();

        public h() {
            super(Short.class, g.b.INT, "integer");
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.d2(((Short) obj).shortValue());
        }
    }

    public static void a(Map<String, ro.o<?>> map) {
        map.put(Integer.class.getName(), new f(Integer.class));
        Class cls = Integer.TYPE;
        map.put(cls.getName(), new f(cls));
        map.put(Long.class.getName(), new g(Long.class));
        Class cls2 = Long.TYPE;
        map.put(cls2.getName(), new g(cls2));
        String name = Byte.class.getName();
        e eVar = e.f32915f;
        map.put(name, eVar);
        map.put(Byte.TYPE.getName(), eVar);
        String name2 = Short.class.getName();
        h hVar = h.f32916f;
        map.put(name2, hVar);
        map.put(Short.TYPE.getName(), hVar);
        map.put(Double.class.getName(), new c(Double.class));
        Class cls3 = Double.TYPE;
        map.put(cls3.getName(), new c(cls3));
        String name3 = Float.class.getName();
        d dVar = d.f32914f;
        map.put(name3, dVar);
        map.put(Float.TYPE.getName(), dVar);
    }
}
