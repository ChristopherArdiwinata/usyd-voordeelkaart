package gk0;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import ve0.y;

/* JADX INFO: compiled from: ParameterHandler.java */
/* JADX INFO: loaded from: classes6.dex */
abstract class t<T> {

    /* JADX INFO: compiled from: ParameterHandler.java */
    class a extends t<Iterable<T>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // gk0.t
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                t.this.a(wVar, it.next());
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    class b extends t<Object> {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gk0.t
        void a(w wVar, Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i11 = 0; i11 < length; i11++) {
                t.this.a(wVar, Array.get(obj, i11));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class c<T> extends t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f32623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final gk0.h<T, ve0.c0> f32625c;

        c(Method method, int i11, gk0.h<T, ve0.c0> hVar) {
            this.f32623a = method;
            this.f32624b = i11;
            this.f32625c = hVar;
        }

        @Override // gk0.t
        void a(w wVar, T t11) {
            if (t11 == null) {
                throw d0.p(this.f32623a, this.f32624b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                wVar.l(this.f32625c.convert(t11));
            } catch (IOException e11) {
                throw d0.q(this.f32623a, e11, this.f32624b, "Unable to convert " + t11 + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class d<T> extends t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f32626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final gk0.h<T, String> f32627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f32628c;

        d(String str, gk0.h<T, String> hVar, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f32626a = str;
            this.f32627b = hVar;
            this.f32628c = z11;
        }

        @Override // gk0.t
        void a(w wVar, T t11) throws IOException {
            String strConvert;
            if (t11 == null || (strConvert = this.f32627b.convert(t11)) == null) {
                return;
            }
            wVar.a(this.f32626a, strConvert, this.f32628c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class e<T> extends t<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f32629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final gk0.h<T, String> f32631c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f32632d;

        e(Method method, int i11, gk0.h<T, String> hVar, boolean z11) {
            this.f32629a = method;
            this.f32630b = i11;
            this.f32631c = hVar;
            this.f32632d = z11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // gk0.t
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw d0.p(this.f32629a, this.f32630b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw d0.p(this.f32629a, this.f32630b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw d0.p(this.f32629a, this.f32630b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.f32631c.convert(value);
                if (strConvert == null) {
                    throw d0.p(this.f32629a, this.f32630b, "Field map value '" + value + "' converted to null by " + this.f32631c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                wVar.a(key, strConvert, this.f32632d);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class f<T> extends t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f32633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final gk0.h<T, String> f32634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f32635c;

        f(String str, gk0.h<T, String> hVar, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f32633a = str;
            this.f32634b = hVar;
            this.f32635c = z11;
        }

        @Override // gk0.t
        void a(w wVar, T t11) throws IOException {
            String strConvert;
            if (t11 == null || (strConvert = this.f32634b.convert(t11)) == null) {
                return;
            }
            wVar.b(this.f32633a, strConvert, this.f32635c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class g<T> extends t<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f32636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final gk0.h<T, String> f32638c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f32639d;

        g(Method method, int i11, gk0.h<T, String> hVar, boolean z11) {
            this.f32636a = method;
            this.f32637b = i11;
            this.f32638c = hVar;
            this.f32639d = z11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // gk0.t
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw d0.p(this.f32636a, this.f32637b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw d0.p(this.f32636a, this.f32637b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw d0.p(this.f32636a, this.f32637b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                wVar.b(key, this.f32638c.convert(value), this.f32639d);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class h extends t<ve0.u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f32640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32641b;

        h(Method method, int i11) {
            this.f32640a = method;
            this.f32641b = i11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // gk0.t
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, ve0.u uVar) {
            if (uVar == null) {
                throw d0.p(this.f32640a, this.f32641b, "Headers parameter must not be null.", new Object[0]);
            }
            wVar.c(uVar);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class i<T> extends t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f32642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ve0.u f32644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final gk0.h<T, ve0.c0> f32645d;

        i(Method method, int i11, ve0.u uVar, gk0.h<T, ve0.c0> hVar) {
            this.f32642a = method;
            this.f32643b = i11;
            this.f32644c = uVar;
            this.f32645d = hVar;
        }

        @Override // gk0.t
        void a(w wVar, T t11) {
            if (t11 == null) {
                return;
            }
            try {
                wVar.d(this.f32644c, this.f32645d.convert(t11));
            } catch (IOException e11) {
                throw d0.p(this.f32642a, this.f32643b, "Unable to convert " + t11 + " to RequestBody", e11);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class j<T> extends t<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f32646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final gk0.h<T, ve0.c0> f32648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f32649d;

        j(Method method, int i11, gk0.h<T, ve0.c0> hVar, String str) {
            this.f32646a = method;
            this.f32647b = i11;
            this.f32648c = hVar;
            this.f32649d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // gk0.t
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw d0.p(this.f32646a, this.f32647b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw d0.p(this.f32646a, this.f32647b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw d0.p(this.f32646a, this.f32647b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                wVar.d(ve0.u.f("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f32649d), this.f32648c.convert(value));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class k<T> extends t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f32650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f32652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final gk0.h<T, String> f32653d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f32654e;

        k(Method method, int i11, String str, gk0.h<T, String> hVar, boolean z11) {
            this.f32650a = method;
            this.f32651b = i11;
            Objects.requireNonNull(str, "name == null");
            this.f32652c = str;
            this.f32653d = hVar;
            this.f32654e = z11;
        }

        @Override // gk0.t
        void a(w wVar, T t11) throws IOException {
            if (t11 != null) {
                wVar.f(this.f32652c, this.f32653d.convert(t11), this.f32654e);
                return;
            }
            throw d0.p(this.f32650a, this.f32651b, "Path parameter \"" + this.f32652c + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class l<T> extends t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f32655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final gk0.h<T, String> f32656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f32657c;

        l(String str, gk0.h<T, String> hVar, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f32655a = str;
            this.f32656b = hVar;
            this.f32657c = z11;
        }

        @Override // gk0.t
        void a(w wVar, T t11) throws IOException {
            String strConvert;
            if (t11 == null || (strConvert = this.f32656b.convert(t11)) == null) {
                return;
            }
            wVar.g(this.f32655a, strConvert, this.f32657c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class m<T> extends t<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f32658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final gk0.h<T, String> f32660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f32661d;

        m(Method method, int i11, gk0.h<T, String> hVar, boolean z11) {
            this.f32658a = method;
            this.f32659b = i11;
            this.f32660c = hVar;
            this.f32661d = z11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // gk0.t
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw d0.p(this.f32658a, this.f32659b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw d0.p(this.f32658a, this.f32659b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw d0.p(this.f32658a, this.f32659b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.f32660c.convert(value);
                if (strConvert == null) {
                    throw d0.p(this.f32658a, this.f32659b, "Query map value '" + value + "' converted to null by " + this.f32660c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                wVar.g(key, strConvert, this.f32661d);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class n<T> extends t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final gk0.h<T, String> f32662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f32663b;

        n(gk0.h<T, String> hVar, boolean z11) {
            this.f32662a = hVar;
            this.f32663b = z11;
        }

        @Override // gk0.t
        void a(w wVar, T t11) throws IOException {
            if (t11 == null) {
                return;
            }
            wVar.g(this.f32662a.convert(t11), null, this.f32663b);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class o extends t<y.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f32664a = new o();

        private o() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // gk0.t
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, y.c cVar) {
            if (cVar != null) {
                wVar.e(cVar);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class p extends t<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f32665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f32666b;

        p(Method method, int i11) {
            this.f32665a = method;
            this.f32666b = i11;
        }

        @Override // gk0.t
        void a(w wVar, Object obj) {
            if (obj == null) {
                throw d0.p(this.f32665a, this.f32666b, "@Url parameter is null.", new Object[0]);
            }
            wVar.m(obj);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class q<T> extends t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<T> f32667a;

        q(Class<T> cls) {
            this.f32667a = cls;
        }

        @Override // gk0.t
        void a(w wVar, T t11) {
            wVar.h(this.f32667a, t11);
        }
    }

    t() {
    }

    abstract void a(w wVar, T t11) throws IOException;

    final t<Object> b() {
        return new b();
    }

    final t<Iterable<T>> c() {
        return new a();
    }
}
