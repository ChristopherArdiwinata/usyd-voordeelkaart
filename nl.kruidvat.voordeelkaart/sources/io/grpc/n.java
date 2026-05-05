package io.grpc;

import c30.h0;
import c30.n0;
import io.grpc.a;
import io.grpc.c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: LoadBalancer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a.c<Map<String, ?>> f39661b = a.c.a("internal:health-checking-config");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b.C0563b<k> f39662c = b.C0563b.b("internal:health-check-consumer-listener");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a.c<Boolean> f39663d = a.c.a("internal:has-health-check-producer-listener");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a.c<Boolean> f39664e = a.c.a("io.grpc.IS_PETIOLE_POLICY");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public static final j f39665f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f39666a;

    /* JADX INFO: compiled from: LoadBalancer.java */
    class a extends j {
        a() {
        }

        @Override // io.grpc.n.j
        public f a(g gVar) {
            return f.g();
        }

        public String toString() {
            return "EMPTY_PICKER";
        }
    }

    /* JADX INFO: compiled from: LoadBalancer.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<io.grpc.e> f39667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.grpc.a f39668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object[][] f39669c;

        /* JADX INFO: compiled from: LoadBalancer.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private List<io.grpc.e> f39670a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private io.grpc.a f39671b = io.grpc.a.f38626c;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Object[][] f39672c = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public a d(Object[][] objArr) {
                Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
                this.f39672c = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                return this;
            }

            public <T> a b(C0563b<T> c0563b, T t11) {
                ct.o.o(c0563b, "key");
                ct.o.o(t11, "value");
                int length = 0;
                while (true) {
                    Object[][] objArr = this.f39672c;
                    if (length >= objArr.length) {
                        length = -1;
                        break;
                    }
                    if (c0563b.equals(objArr[length][0])) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, this.f39672c.length + 1, 2);
                    Object[][] objArr3 = this.f39672c;
                    System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
                    this.f39672c = objArr2;
                    length = objArr2.length - 1;
                }
                this.f39672c[length] = new Object[]{c0563b, t11};
                return this;
            }

            public b c() {
                return new b(this.f39670a, this.f39671b, this.f39672c, null);
            }

            public a e(List<io.grpc.e> list) {
                ct.o.e(!list.isEmpty(), "addrs is empty");
                this.f39670a = Collections.unmodifiableList(new ArrayList(list));
                return this;
            }

            public a f(io.grpc.a aVar) {
                this.f39671b = (io.grpc.a) ct.o.o(aVar, "attrs");
                return this;
            }
        }

        /* JADX INFO: renamed from: io.grpc.n$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LoadBalancer.java */
        public static final class C0563b<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f39673a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final T f39674b;

            private C0563b(String str, T t11) {
                this.f39673a = str;
                this.f39674b = t11;
            }

            public static <T> C0563b<T> b(String str) {
                ct.o.o(str, "debugString");
                return new C0563b<>(str, null);
            }

            public String toString() {
                return this.f39673a;
            }
        }

        /* synthetic */ b(List list, io.grpc.a aVar, Object[][] objArr, a aVar2) {
            this(list, aVar, objArr);
        }

        public static a d() {
            return new a();
        }

        public List<io.grpc.e> a() {
            return this.f39667a;
        }

        public io.grpc.a b() {
            return this.f39668b;
        }

        public <T> T c(C0563b<T> c0563b) {
            ct.o.o(c0563b, "key");
            int i11 = 0;
            while (true) {
                Object[][] objArr = this.f39669c;
                if (i11 >= objArr.length) {
                    return (T) ((C0563b) c0563b).f39674b;
                }
                if (c0563b.equals(objArr[i11][0])) {
                    return (T) this.f39669c[i11][1];
                }
                i11++;
            }
        }

        public a e() {
            return d().e(this.f39667a).f(this.f39668b).d(this.f39669c);
        }

        public String toString() {
            return ct.i.c(this).d("addrs", this.f39667a).d("attrs", this.f39668b).d("customOptions", Arrays.deepToString(this.f39669c)).toString();
        }

        private b(List<io.grpc.e> list, io.grpc.a aVar, Object[][] objArr) {
            this.f39667a = (List) ct.o.o(list, "addresses are not set");
            this.f39668b = (io.grpc.a) ct.o.o(aVar, "attrs");
            this.f39669c = (Object[][]) ct.o.o(objArr, "customOptions");
        }
    }

    /* JADX INFO: compiled from: LoadBalancer.java */
    public static abstract class c {
        public abstract n a(e eVar);
    }

    /* JADX INFO: compiled from: LoadBalancer.java */
    public static final class d extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f39675a;

        public d(f fVar) {
            this.f39675a = (f) ct.o.o(fVar, "result");
        }

        @Override // io.grpc.n.j
        public f a(g gVar) {
            return this.f39675a;
        }

        public String toString() {
            return "FixedResultPicker(" + this.f39675a + ")";
        }
    }

    /* JADX INFO: compiled from: LoadBalancer.java */
    public static abstract class e {
        public i a(b bVar) {
            throw new UnsupportedOperationException();
        }

        public c30.d b() {
            throw new UnsupportedOperationException();
        }

        public ScheduledExecutorService c() {
            throw new UnsupportedOperationException();
        }

        public n0 d() {
            throw new UnsupportedOperationException();
        }

        public void e() {
            throw new UnsupportedOperationException();
        }

        public abstract void f(c30.n nVar, j jVar);
    }

    /* JADX INFO: compiled from: LoadBalancer.java */
    public static final class f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final f f39676e = new f(null, null, x.f39796e, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f39677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c.a f39678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final x f39679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f39680d;

        private f(i iVar, c.a aVar, x xVar, boolean z11) {
            this.f39677a = iVar;
            this.f39678b = aVar;
            this.f39679c = (x) ct.o.o(xVar, "status");
            this.f39680d = z11;
        }

        public static f e(x xVar) {
            ct.o.e(!xVar.o(), "drop status shouldn't be OK");
            return new f(null, null, xVar, true);
        }

        public static f f(x xVar) {
            ct.o.e(!xVar.o(), "error status shouldn't be OK");
            return new f(null, null, xVar, false);
        }

        public static f g() {
            return f39676e;
        }

        public static f h(i iVar) {
            return i(iVar, null);
        }

        public static f i(i iVar, c.a aVar) {
            return new f((i) ct.o.o(iVar, "subchannel"), aVar, x.f39796e, false);
        }

        public x a() {
            return this.f39679c;
        }

        public c.a b() {
            return this.f39678b;
        }

        public i c() {
            return this.f39677a;
        }

        public boolean d() {
            return this.f39680d;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return ct.k.a(this.f39677a, fVar.f39677a) && ct.k.a(this.f39679c, fVar.f39679c) && ct.k.a(this.f39678b, fVar.f39678b) && this.f39680d == fVar.f39680d;
        }

        public int hashCode() {
            return ct.k.b(this.f39677a, this.f39679c, this.f39678b, Boolean.valueOf(this.f39680d));
        }

        public String toString() {
            return ct.i.c(this).d("subchannel", this.f39677a).d("streamTracerFactory", this.f39678b).d("status", this.f39679c).e("drop", this.f39680d).toString();
        }
    }

    /* JADX INFO: compiled from: LoadBalancer.java */
    public static abstract class g {
        public abstract io.grpc.b a();

        public abstract r b();

        public abstract h0<?, ?> c();
    }

    /* JADX INFO: compiled from: LoadBalancer.java */
    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<io.grpc.e> f39681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.grpc.a f39682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f39683c;

        /* JADX INFO: compiled from: LoadBalancer.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private List<io.grpc.e> f39684a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private io.grpc.a f39685b = io.grpc.a.f38626c;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Object f39686c;

            a() {
            }

            public h a() {
                return new h(this.f39684a, this.f39685b, this.f39686c, null);
            }

            public a b(List<io.grpc.e> list) {
                this.f39684a = list;
                return this;
            }

            public a c(io.grpc.a aVar) {
                this.f39685b = aVar;
                return this;
            }

            public a d(Object obj) {
                this.f39686c = obj;
                return this;
            }
        }

        /* synthetic */ h(List list, io.grpc.a aVar, Object obj, a aVar2) {
            this(list, aVar, obj);
        }

        public static a d() {
            return new a();
        }

        public List<io.grpc.e> a() {
            return this.f39681a;
        }

        public io.grpc.a b() {
            return this.f39682b;
        }

        public Object c() {
            return this.f39683c;
        }

        public a e() {
            return d().b(this.f39681a).c(this.f39682b).d(this.f39683c);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return ct.k.a(this.f39681a, hVar.f39681a) && ct.k.a(this.f39682b, hVar.f39682b) && ct.k.a(this.f39683c, hVar.f39683c);
        }

        public int hashCode() {
            return ct.k.b(this.f39681a, this.f39682b, this.f39683c);
        }

        public String toString() {
            return ct.i.c(this).d("addresses", this.f39681a).d("attributes", this.f39682b).d("loadBalancingPolicyConfig", this.f39683c).toString();
        }

        private h(List<io.grpc.e> list, io.grpc.a aVar, Object obj) {
            this.f39681a = Collections.unmodifiableList(new ArrayList((Collection) ct.o.o(list, "addresses")));
            this.f39682b = (io.grpc.a) ct.o.o(aVar, "attributes");
            this.f39683c = obj;
        }
    }

    /* JADX INFO: compiled from: LoadBalancer.java */
    public static abstract class i {
        /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final io.grpc.e a() {
            /*
                r4 = this;
                java.util.List r0 = r4.b()
                r1 = 0
                if (r0 == 0) goto Lf
                int r2 = r0.size()
                r3 = 1
                if (r2 != r3) goto Lf
                goto L10
            Lf:
                r3 = r1
            L10:
                java.lang.String r2 = "%s does not have exactly one group"
                ct.o.w(r3, r2, r0)
                java.lang.Object r0 = r0.get(r1)
                io.grpc.e r0 = (io.grpc.e) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.n.i.a():io.grpc.e");
        }

        public List<io.grpc.e> b() {
            throw new UnsupportedOperationException();
        }

        public abstract io.grpc.a c();

        public c30.d d() {
            throw new UnsupportedOperationException();
        }

        public Object e() {
            throw new UnsupportedOperationException();
        }

        public abstract void f();

        public abstract void g();

        public void h(k kVar) {
            throw new UnsupportedOperationException("Not implemented");
        }

        public void i(List<io.grpc.e> list) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: LoadBalancer.java */
    public interface k {
        void a(c30.o oVar);
    }

    public x a(h hVar) {
        if (!hVar.a().isEmpty() || b()) {
            int i11 = this.f39666a;
            this.f39666a = i11 + 1;
            if (i11 == 0) {
                d(hVar);
            }
            this.f39666a = 0;
            return x.f39796e;
        }
        x xVarQ = x.f39811t.q("NameResolver returned no usable address. addrs=" + hVar.a() + ", attrs=" + hVar.b());
        c(xVarQ);
        return xVarQ;
    }

    public boolean b() {
        return false;
    }

    public abstract void c(x xVar);

    public void d(h hVar) {
        int i11 = this.f39666a;
        this.f39666a = i11 + 1;
        if (i11 == 0) {
            a(hVar);
        }
        this.f39666a = 0;
    }

    public abstract void f();

    /* JADX INFO: compiled from: LoadBalancer.java */
    public static abstract class j {
        public abstract f a(g gVar);

        @Deprecated
        public void b() {
        }
    }

    public void e() {
    }
}
