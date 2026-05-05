package gk0;

import gk0.t;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import ve0.u;
import ve0.y;

/* JADX INFO: compiled from: RequestFactory.java */
/* JADX INFO: loaded from: classes6.dex */
final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f32686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f32687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ve0.v f32688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f32689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f32690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ve0.u f32691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ve0.x f32692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f32693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f32694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f32695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t<?>[] f32696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f32697l;

    /* JADX INFO: compiled from: RequestFactory.java */
    static final class a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final Pattern f32698y = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final Pattern f32699z = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final z f32700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<?> f32701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Method f32702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Annotation[] f32703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Annotation[][] f32704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Type[] f32705f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f32706g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f32707h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f32708i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f32709j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f32710k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f32711l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f32712m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f32713n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f32714o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f32715p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f32716q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f32717r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        String f32718s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        ve0.u f32719t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        ve0.x f32720u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Set<String> f32721v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        t<?>[] f32722w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f32723x;

        a(z zVar, Class<?> cls, Method method) {
            this.f32700a = zVar;
            this.f32701b = cls;
            this.f32702c = method;
            this.f32703d = method.getAnnotations();
            this.f32705f = method.getGenericParameterTypes();
            this.f32704e = method.getParameterAnnotations();
        }

        private static Class<?> a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        private ve0.u c(String[] strArr, boolean z11) {
            u.a aVar = new u.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw d0.n(this.f32702c, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f32720u = ve0.x.e(strTrim);
                    } catch (IllegalArgumentException e11) {
                        throw d0.o(this.f32702c, e11, "Malformed content type: %s", strTrim);
                    }
                } else if (z11) {
                    aVar.e(strSubstring, strTrim);
                } else {
                    aVar.a(strSubstring, strTrim);
                }
            }
            return aVar.f();
        }

        private void d(String str, String str2, boolean z11) {
            String str3 = this.f32714o;
            if (str3 != null) {
                throw d0.n(this.f32702c, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f32714o = str;
            this.f32715p = z11;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f32698y.matcher(strSubstring).find()) {
                    throw d0.n(this.f32702c, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f32718s = str2;
            this.f32721v = h(str2);
        }

        private void e(Annotation annotation) {
            if (annotation instanceof jk0.b) {
                d("DELETE", ((jk0.b) annotation).value(), false);
                return;
            }
            if (annotation instanceof jk0.f) {
                d("GET", ((jk0.f) annotation).value(), false);
                return;
            }
            if (annotation instanceof jk0.g) {
                d("HEAD", ((jk0.g) annotation).value(), false);
                return;
            }
            if (annotation instanceof jk0.n) {
                d("PATCH", ((jk0.n) annotation).value(), true);
                return;
            }
            if (annotation instanceof jk0.o) {
                d("POST", ((jk0.o) annotation).value(), true);
                return;
            }
            if (annotation instanceof jk0.p) {
                d("PUT", ((jk0.p) annotation).value(), true);
                return;
            }
            if (annotation instanceof jk0.m) {
                d("OPTIONS", ((jk0.m) annotation).value(), false);
                return;
            }
            if (annotation instanceof jk0.h) {
                jk0.h hVar = (jk0.h) annotation;
                d(hVar.method(), hVar.path(), hVar.hasBody());
                return;
            }
            if (annotation instanceof jk0.k) {
                jk0.k kVar = (jk0.k) annotation;
                String[] strArrValue = kVar.value();
                if (strArrValue.length == 0) {
                    throw d0.n(this.f32702c, "@Headers annotation is empty.", new Object[0]);
                }
                this.f32719t = c(strArrValue, kVar.allowUnsafeNonAsciiValues());
                return;
            }
            if (annotation instanceof jk0.l) {
                if (this.f32716q) {
                    throw d0.n(this.f32702c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f32717r = true;
            } else if (annotation instanceof jk0.e) {
                if (this.f32717r) {
                    throw d0.n(this.f32702c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f32716q = true;
            }
        }

        private t<?> f(int i11, Type type, Annotation[] annotationArr, boolean z11) {
            t<?> tVar;
            if (annotationArr != null) {
                tVar = null;
                for (Annotation annotation : annotationArr) {
                    t<?> tVarG = g(i11, type, annotationArr, annotation);
                    if (tVarG != null) {
                        if (tVar != null) {
                            throw d0.p(this.f32702c, i11, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        tVar = tVarG;
                    }
                }
            } else {
                tVar = null;
            }
            if (tVar != null) {
                return tVar;
            }
            if (z11) {
                try {
                    if (d0.h(type) == Continuation.class) {
                        this.f32723x = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw d0.p(this.f32702c, i11, "No Retrofit annotation found.", new Object[0]);
        }

        private t<?> g(int i11, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof jk0.y) {
                j(i11, type);
                if (this.f32713n) {
                    throw d0.p(this.f32702c, i11, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f32709j) {
                    throw d0.p(this.f32702c, i11, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f32710k) {
                    throw d0.p(this.f32702c, i11, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f32711l) {
                    throw d0.p(this.f32702c, i11, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f32712m) {
                    throw d0.p(this.f32702c, i11, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f32718s != null) {
                    throw d0.p(this.f32702c, i11, "@Url cannot be used with @%s URL", this.f32714o);
                }
                this.f32713n = true;
                if (type == ve0.v.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new t.p(this.f32702c, i11);
                }
                throw d0.p(this.f32702c, i11, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof jk0.s) {
                j(i11, type);
                if (this.f32710k) {
                    throw d0.p(this.f32702c, i11, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f32711l) {
                    throw d0.p(this.f32702c, i11, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f32712m) {
                    throw d0.p(this.f32702c, i11, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f32713n) {
                    throw d0.p(this.f32702c, i11, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f32718s == null) {
                    throw d0.p(this.f32702c, i11, "@Path can only be used with relative url on @%s", this.f32714o);
                }
                this.f32709j = true;
                jk0.s sVar = (jk0.s) annotation;
                String strValue = sVar.value();
                i(i11, strValue);
                return new t.k(this.f32702c, i11, strValue, this.f32700a.i(type, annotationArr), sVar.encoded());
            }
            if (annotation instanceof jk0.t) {
                j(i11, type);
                jk0.t tVar = (jk0.t) annotation;
                String strValue2 = tVar.value();
                boolean zEncoded = tVar.encoded();
                Class<?> clsH = d0.h(type);
                this.f32710k = true;
                if (!Iterable.class.isAssignableFrom(clsH)) {
                    if (!clsH.isArray()) {
                        return new t.l(strValue2, this.f32700a.i(type, annotationArr), zEncoded);
                    }
                    return new t.l(strValue2, this.f32700a.i(a(clsH.getComponentType()), annotationArr), zEncoded).b();
                }
                if (type instanceof ParameterizedType) {
                    return new t.l(strValue2, this.f32700a.i(d0.g(0, (ParameterizedType) type), annotationArr), zEncoded).c();
                }
                throw d0.p(this.f32702c, i11, clsH.getSimpleName() + " must include generic type (e.g., " + clsH.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof jk0.v) {
                j(i11, type);
                boolean zEncoded2 = ((jk0.v) annotation).encoded();
                Class<?> clsH2 = d0.h(type);
                this.f32711l = true;
                if (!Iterable.class.isAssignableFrom(clsH2)) {
                    if (!clsH2.isArray()) {
                        return new t.n(this.f32700a.i(type, annotationArr), zEncoded2);
                    }
                    return new t.n(this.f32700a.i(a(clsH2.getComponentType()), annotationArr), zEncoded2).b();
                }
                if (type instanceof ParameterizedType) {
                    return new t.n(this.f32700a.i(d0.g(0, (ParameterizedType) type), annotationArr), zEncoded2).c();
                }
                throw d0.p(this.f32702c, i11, clsH2.getSimpleName() + " must include generic type (e.g., " + clsH2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof jk0.u) {
                j(i11, type);
                Class<?> clsH3 = d0.h(type);
                this.f32712m = true;
                if (!Map.class.isAssignableFrom(clsH3)) {
                    throw d0.p(this.f32702c, i11, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeI = d0.i(type, clsH3, Map.class);
                if (!(typeI instanceof ParameterizedType)) {
                    throw d0.p(this.f32702c, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeI;
                Type typeG = d0.g(0, parameterizedType);
                if (String.class == typeG) {
                    return new t.m(this.f32702c, i11, this.f32700a.i(d0.g(1, parameterizedType), annotationArr), ((jk0.u) annotation).encoded());
                }
                throw d0.p(this.f32702c, i11, "@QueryMap keys must be of type String: " + typeG, new Object[0]);
            }
            if (annotation instanceof jk0.i) {
                j(i11, type);
                jk0.i iVar = (jk0.i) annotation;
                String strValue3 = iVar.value();
                Class<?> clsH4 = d0.h(type);
                if (!Iterable.class.isAssignableFrom(clsH4)) {
                    if (!clsH4.isArray()) {
                        return new t.f(strValue3, this.f32700a.i(type, annotationArr), iVar.allowUnsafeNonAsciiValues());
                    }
                    return new t.f(strValue3, this.f32700a.i(a(clsH4.getComponentType()), annotationArr), iVar.allowUnsafeNonAsciiValues()).b();
                }
                if (type instanceof ParameterizedType) {
                    return new t.f(strValue3, this.f32700a.i(d0.g(0, (ParameterizedType) type), annotationArr), iVar.allowUnsafeNonAsciiValues()).c();
                }
                throw d0.p(this.f32702c, i11, clsH4.getSimpleName() + " must include generic type (e.g., " + clsH4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof jk0.j) {
                if (type == ve0.u.class) {
                    return new t.h(this.f32702c, i11);
                }
                j(i11, type);
                Class<?> clsH5 = d0.h(type);
                if (!Map.class.isAssignableFrom(clsH5)) {
                    throw d0.p(this.f32702c, i11, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                }
                Type typeI2 = d0.i(type, clsH5, Map.class);
                if (!(typeI2 instanceof ParameterizedType)) {
                    throw d0.p(this.f32702c, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeI2;
                Type typeG2 = d0.g(0, parameterizedType2);
                if (String.class == typeG2) {
                    return new t.g(this.f32702c, i11, this.f32700a.i(d0.g(1, parameterizedType2), annotationArr), ((jk0.j) annotation).allowUnsafeNonAsciiValues());
                }
                throw d0.p(this.f32702c, i11, "@HeaderMap keys must be of type String: " + typeG2, new Object[0]);
            }
            if (annotation instanceof jk0.c) {
                j(i11, type);
                if (!this.f32716q) {
                    throw d0.p(this.f32702c, i11, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                jk0.c cVar = (jk0.c) annotation;
                String strValue4 = cVar.value();
                boolean zEncoded3 = cVar.encoded();
                this.f32706g = true;
                Class<?> clsH6 = d0.h(type);
                if (!Iterable.class.isAssignableFrom(clsH6)) {
                    if (!clsH6.isArray()) {
                        return new t.d(strValue4, this.f32700a.i(type, annotationArr), zEncoded3);
                    }
                    return new t.d(strValue4, this.f32700a.i(a(clsH6.getComponentType()), annotationArr), zEncoded3).b();
                }
                if (type instanceof ParameterizedType) {
                    return new t.d(strValue4, this.f32700a.i(d0.g(0, (ParameterizedType) type), annotationArr), zEncoded3).c();
                }
                throw d0.p(this.f32702c, i11, clsH6.getSimpleName() + " must include generic type (e.g., " + clsH6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof jk0.d) {
                j(i11, type);
                if (!this.f32716q) {
                    throw d0.p(this.f32702c, i11, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsH7 = d0.h(type);
                if (!Map.class.isAssignableFrom(clsH7)) {
                    throw d0.p(this.f32702c, i11, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeI3 = d0.i(type, clsH7, Map.class);
                if (!(typeI3 instanceof ParameterizedType)) {
                    throw d0.p(this.f32702c, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeI3;
                Type typeG3 = d0.g(0, parameterizedType3);
                if (String.class == typeG3) {
                    h hVarI = this.f32700a.i(d0.g(1, parameterizedType3), annotationArr);
                    this.f32706g = true;
                    return new t.e(this.f32702c, i11, hVarI, ((jk0.d) annotation).encoded());
                }
                throw d0.p(this.f32702c, i11, "@FieldMap keys must be of type String: " + typeG3, new Object[0]);
            }
            if (!(annotation instanceof jk0.q)) {
                if (annotation instanceof jk0.r) {
                    j(i11, type);
                    if (!this.f32717r) {
                        throw d0.p(this.f32702c, i11, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                    }
                    this.f32707h = true;
                    Class<?> clsH8 = d0.h(type);
                    if (!Map.class.isAssignableFrom(clsH8)) {
                        throw d0.p(this.f32702c, i11, "@PartMap parameter type must be Map.", new Object[0]);
                    }
                    Type typeI4 = d0.i(type, clsH8, Map.class);
                    if (!(typeI4 instanceof ParameterizedType)) {
                        throw d0.p(this.f32702c, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    ParameterizedType parameterizedType4 = (ParameterizedType) typeI4;
                    Type typeG4 = d0.g(0, parameterizedType4);
                    if (String.class == typeG4) {
                        Type typeG5 = d0.g(1, parameterizedType4);
                        if (y.c.class.isAssignableFrom(d0.h(typeG5))) {
                            throw d0.p(this.f32702c, i11, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                        }
                        return new t.j(this.f32702c, i11, this.f32700a.g(typeG5, annotationArr, this.f32703d), ((jk0.r) annotation).encoding());
                    }
                    throw d0.p(this.f32702c, i11, "@PartMap keys must be of type String: " + typeG4, new Object[0]);
                }
                if (annotation instanceof jk0.a) {
                    j(i11, type);
                    if (this.f32716q || this.f32717r) {
                        throw d0.p(this.f32702c, i11, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                    }
                    if (this.f32708i) {
                        throw d0.p(this.f32702c, i11, "Multiple @Body method annotations found.", new Object[0]);
                    }
                    try {
                        h hVarG = this.f32700a.g(type, annotationArr, this.f32703d);
                        this.f32708i = true;
                        return new t.c(this.f32702c, i11, hVarG);
                    } catch (RuntimeException e11) {
                        throw d0.q(this.f32702c, e11, i11, "Unable to create @Body converter for %s", type);
                    }
                }
                if (!(annotation instanceof jk0.x)) {
                    return null;
                }
                j(i11, type);
                Class<?> clsA = a(d0.h(type));
                for (int i12 = i11 - 1; i12 >= 0; i12--) {
                    t<?> tVar2 = this.f32722w[i12];
                    if ((tVar2 instanceof t.q) && ((t.q) tVar2).f32667a.equals(clsA)) {
                        throw d0.p(this.f32702c, i11, "@Tag type " + clsA.getName() + " is duplicate of " + u.f32669b.a(this.f32702c, i12) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new t.q(clsA);
            }
            j(i11, type);
            if (!this.f32717r) {
                throw d0.p(this.f32702c, i11, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            jk0.q qVar = (jk0.q) annotation;
            this.f32707h = true;
            String strValue5 = qVar.value();
            Class<?> clsH9 = d0.h(type);
            if (strValue5.isEmpty()) {
                if (!Iterable.class.isAssignableFrom(clsH9)) {
                    if (clsH9.isArray()) {
                        if (y.c.class.isAssignableFrom(clsH9.getComponentType())) {
                            return t.o.f32664a.b();
                        }
                        throw d0.p(this.f32702c, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (y.c.class.isAssignableFrom(clsH9)) {
                        return t.o.f32664a;
                    }
                    throw d0.p(this.f32702c, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                if (type instanceof ParameterizedType) {
                    if (y.c.class.isAssignableFrom(d0.h(d0.g(0, (ParameterizedType) type)))) {
                        return t.o.f32664a.c();
                    }
                    throw d0.p(this.f32702c, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                throw d0.p(this.f32702c, i11, clsH9.getSimpleName() + " must include generic type (e.g., " + clsH9.getSimpleName() + "<String>)", new Object[0]);
            }
            ve0.u uVarF = ve0.u.f("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", qVar.encoding());
            if (!Iterable.class.isAssignableFrom(clsH9)) {
                if (!clsH9.isArray()) {
                    if (y.c.class.isAssignableFrom(clsH9)) {
                        throw d0.p(this.f32702c, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new t.i(this.f32702c, i11, uVarF, this.f32700a.g(type, annotationArr, this.f32703d));
                }
                Class<?> clsA2 = a(clsH9.getComponentType());
                if (y.c.class.isAssignableFrom(clsA2)) {
                    throw d0.p(this.f32702c, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new t.i(this.f32702c, i11, uVarF, this.f32700a.g(clsA2, annotationArr, this.f32703d)).b();
            }
            if (type instanceof ParameterizedType) {
                Type typeG6 = d0.g(0, (ParameterizedType) type);
                if (y.c.class.isAssignableFrom(d0.h(typeG6))) {
                    throw d0.p(this.f32702c, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new t.i(this.f32702c, i11, uVarF, this.f32700a.g(typeG6, annotationArr, this.f32703d)).c();
            }
            throw d0.p(this.f32702c, i11, clsH9.getSimpleName() + " must include generic type (e.g., " + clsH9.getSimpleName() + "<String>)", new Object[0]);
        }

        static Set<String> h(String str) {
            Matcher matcher = f32698y.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private void i(int i11, String str) {
            if (!f32699z.matcher(str).matches()) {
                throw d0.p(this.f32702c, i11, "@Path parameter name must match %s. Found: %s", f32698y.pattern(), str);
            }
            if (!this.f32721v.contains(str)) {
                throw d0.p(this.f32702c, i11, "URL \"%s\" does not contain \"{%s}\".", this.f32718s, str);
            }
        }

        private void j(int i11, Type type) {
            if (d0.j(type)) {
                throw d0.p(this.f32702c, i11, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        x b() {
            for (Annotation annotation : this.f32703d) {
                e(annotation);
            }
            if (this.f32714o == null) {
                throw d0.n(this.f32702c, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f32715p) {
                if (this.f32717r) {
                    throw d0.n(this.f32702c, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f32716q) {
                    throw d0.n(this.f32702c, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f32704e.length;
            this.f32722w = new t[length];
            int i11 = length - 1;
            int i12 = 0;
            while (i12 < length) {
                this.f32722w[i12] = f(i12, this.f32705f[i12], this.f32704e[i12], i12 == i11);
                i12++;
            }
            if (this.f32718s == null && !this.f32713n) {
                throw d0.n(this.f32702c, "Missing either @%s URL or @Url parameter.", this.f32714o);
            }
            boolean z11 = this.f32716q;
            if (!z11 && !this.f32717r && !this.f32715p && this.f32708i) {
                throw d0.n(this.f32702c, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z11 && !this.f32706g) {
                throw d0.n(this.f32702c, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f32717r || this.f32707h) {
                return new x(this);
            }
            throw d0.n(this.f32702c, "Multipart method must contain at least one @Part.", new Object[0]);
        }
    }

    x(a aVar) {
        this.f32686a = aVar.f32701b;
        this.f32687b = aVar.f32702c;
        this.f32688c = aVar.f32700a.f32729c;
        this.f32689d = aVar.f32714o;
        this.f32690e = aVar.f32718s;
        this.f32691f = aVar.f32719t;
        this.f32692g = aVar.f32720u;
        this.f32693h = aVar.f32715p;
        this.f32694i = aVar.f32716q;
        this.f32695j = aVar.f32717r;
        this.f32696k = aVar.f32722w;
        this.f32697l = aVar.f32723x;
    }

    static x b(z zVar, Class<?> cls, Method method) {
        return new a(zVar, cls, method).b();
    }

    ve0.b0 a(Object obj, Object[] objArr) throws IOException {
        t<?>[] tVarArr = this.f32696k;
        int length = objArr.length;
        if (length != tVarArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + tVarArr.length + ")");
        }
        w wVar = new w(this.f32689d, this.f32688c, this.f32690e, this.f32691f, this.f32692g, this.f32693h, this.f32694i, this.f32695j);
        if (this.f32697l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            arrayList.add(objArr[i11]);
            tVarArr[i11].a(wVar, objArr[i11]);
        }
        return wVar.k().j(p.class, new p(this.f32686a, obj, this.f32687b, arrayList)).b();
    }
}
