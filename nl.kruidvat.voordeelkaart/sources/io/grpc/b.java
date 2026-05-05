package io.grpc;

import ct.i;
import io.grpc.c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CallOptions.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f38631k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.q f38632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f38633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f38634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c30.a f38635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f38636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object[][] f38637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<c.a> f38638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Boolean f38639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Integer f38640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Integer f38641j;

    /* JADX INFO: renamed from: io.grpc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallOptions.java */
    static class C0555b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c30.q f38642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Executor f38643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f38644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c30.a f38645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f38646e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object[][] f38647f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<c.a> f38648g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Boolean f38649h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Integer f38650i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Integer f38651j;

        C0555b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b b() {
            return new b(this);
        }
    }

    /* JADX INFO: compiled from: CallOptions.java */
    public static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f38653b;

        private c(String str, T t11) {
            this.f38652a = str;
            this.f38653b = t11;
        }

        public static <T> c<T> b(String str) {
            ct.o.o(str, "debugString");
            return new c<>(str, null);
        }

        public String toString() {
            return this.f38652a;
        }
    }

    static {
        C0555b c0555b = new C0555b();
        c0555b.f38647f = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        c0555b.f38648g = Collections.EMPTY_LIST;
        f38631k = c0555b.b();
    }

    private static C0555b k(b bVar) {
        C0555b c0555b = new C0555b();
        c0555b.f38642a = bVar.f38632a;
        c0555b.f38643b = bVar.f38633b;
        c0555b.f38644c = bVar.f38634c;
        c0555b.f38645d = bVar.f38635d;
        c0555b.f38646e = bVar.f38636e;
        c0555b.f38647f = bVar.f38637f;
        c0555b.f38648g = bVar.f38638g;
        c0555b.f38649h = bVar.f38639h;
        c0555b.f38650i = bVar.f38640i;
        c0555b.f38651j = bVar.f38641j;
        return c0555b;
    }

    public String a() {
        return this.f38634c;
    }

    public String b() {
        return this.f38636e;
    }

    public c30.a c() {
        return this.f38635d;
    }

    public c30.q d() {
        return this.f38632a;
    }

    public Executor e() {
        return this.f38633b;
    }

    public Integer f() {
        return this.f38640i;
    }

    public Integer g() {
        return this.f38641j;
    }

    public <T> T h(c<T> cVar) {
        ct.o.o(cVar, "key");
        int i11 = 0;
        while (true) {
            Object[][] objArr = this.f38637f;
            if (i11 >= objArr.length) {
                return (T) ((c) cVar).f38653b;
            }
            if (cVar.equals(objArr[i11][0])) {
                return (T) this.f38637f[i11][1];
            }
            i11++;
        }
    }

    public List<c.a> i() {
        return this.f38638g;
    }

    public boolean j() {
        return Boolean.TRUE.equals(this.f38639h);
    }

    public b l(c30.a aVar) {
        C0555b c0555bK = k(this);
        c0555bK.f38645d = aVar;
        return c0555bK.b();
    }

    public b m(c30.q qVar) {
        C0555b c0555bK = k(this);
        c0555bK.f38642a = qVar;
        return c0555bK.b();
    }

    public b n(Executor executor) {
        C0555b c0555bK = k(this);
        c0555bK.f38643b = executor;
        return c0555bK.b();
    }

    public b o(int i11) {
        ct.o.h(i11 >= 0, "invalid maxsize %s", i11);
        C0555b c0555bK = k(this);
        c0555bK.f38650i = Integer.valueOf(i11);
        return c0555bK.b();
    }

    public b p(int i11) {
        ct.o.h(i11 >= 0, "invalid maxsize %s", i11);
        C0555b c0555bK = k(this);
        c0555bK.f38651j = Integer.valueOf(i11);
        return c0555bK.b();
    }

    public <T> b q(c<T> cVar, T t11) {
        ct.o.o(cVar, "key");
        ct.o.o(t11, "value");
        C0555b c0555bK = k(this);
        int i11 = 0;
        while (true) {
            Object[][] objArr = this.f38637f;
            if (i11 >= objArr.length) {
                i11 = -1;
                break;
            }
            if (cVar.equals(objArr[i11][0])) {
                break;
            }
            i11++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, this.f38637f.length + (i11 == -1 ? 1 : 0), 2);
        c0555bK.f38647f = objArr2;
        Object[][] objArr3 = this.f38637f;
        System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
        if (i11 == -1) {
            c0555bK.f38647f[this.f38637f.length] = new Object[]{cVar, t11};
        } else {
            c0555bK.f38647f[i11] = new Object[]{cVar, t11};
        }
        return c0555bK.b();
    }

    public b r(c.a aVar) {
        ArrayList arrayList = new ArrayList(this.f38638g.size() + 1);
        arrayList.addAll(this.f38638g);
        arrayList.add(aVar);
        C0555b c0555bK = k(this);
        c0555bK.f38648g = Collections.unmodifiableList(arrayList);
        return c0555bK.b();
    }

    public b s() {
        C0555b c0555bK = k(this);
        c0555bK.f38649h = Boolean.TRUE;
        return c0555bK.b();
    }

    public b t() {
        C0555b c0555bK = k(this);
        c0555bK.f38649h = Boolean.FALSE;
        return c0555bK.b();
    }

    public String toString() {
        i.b bVarD = ct.i.c(this).d("deadline", this.f38632a).d("authority", this.f38634c).d("callCredentials", this.f38635d);
        Executor executor = this.f38633b;
        return bVarD.d("executor", executor != null ? executor.getClass() : null).d("compressorName", this.f38636e).d("customOptions", Arrays.deepToString(this.f38637f)).e("waitForReady", j()).d("maxInboundMessageSize", this.f38640i).d("maxOutboundMessageSize", this.f38641j).d("streamTracerFactories", this.f38638g).toString();
    }

    private b(C0555b c0555b) {
        this.f38632a = c0555b.f38642a;
        this.f38633b = c0555b.f38643b;
        this.f38634c = c0555b.f38644c;
        this.f38635d = c0555b.f38645d;
        this.f38636e = c0555b.f38646e;
        this.f38637f = c0555b.f38647f;
        this.f38638g = c0555b.f38648g;
        this.f38639h = c0555b.f38649h;
        this.f38640i = c0555b.f38650i;
        this.f38641j = c0555b.f38651j;
    }
}
