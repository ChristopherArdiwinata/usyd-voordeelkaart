package gk0;

import gk0.d0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.coroutines.Continuation;
import ve0.e;
import ve0.e0;

/* JADX INFO: compiled from: HttpServiceMethod.java */
/* JADX INFO: loaded from: classes6.dex */
abstract class o<ResponseT, ReturnT> extends a0<ReturnT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f32580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f32581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h<e0, ResponseT> f32582c;

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class a<ResponseT, ReturnT> extends o<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e<ResponseT, ReturnT> f32583d;

        a(x xVar, e.a aVar, h<e0, ResponseT> hVar, e<ResponseT, ReturnT> eVar) {
            super(xVar, aVar, hVar);
            this.f32583d = eVar;
        }

        @Override // gk0.o
        protected ReturnT c(d<ResponseT> dVar, Object[] objArr) {
            return this.f32583d.b(dVar);
        }
    }

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class b<ResponseT> extends o<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e<ResponseT, d<ResponseT>> f32584d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f32585e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f32586f;

        b(x xVar, e.a aVar, h<e0, ResponseT> hVar, e<ResponseT, d<ResponseT>> eVar, boolean z11, boolean z12) {
            super(xVar, aVar, hVar);
            this.f32584d = eVar;
            this.f32585e = z11;
            this.f32586f = z12;
        }

        @Override // gk0.o
        protected Object c(d<ResponseT> dVar, Object[] objArr) {
            d<ResponseT> dVarB = this.f32584d.b(dVar);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return this.f32586f ? q.d(dVarB, continuation) : this.f32585e ? q.b(dVarB, continuation) : q.a(dVarB, continuation);
            } catch (LinkageError e11) {
                throw e11;
            } catch (ThreadDeath e12) {
                throw e12;
            } catch (VirtualMachineError e13) {
                throw e13;
            } catch (Throwable th2) {
                return q.e(th2, continuation);
            }
        }
    }

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class c<ResponseT> extends o<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e<ResponseT, d<ResponseT>> f32587d;

        c(x xVar, e.a aVar, h<e0, ResponseT> hVar, e<ResponseT, d<ResponseT>> eVar) {
            super(xVar, aVar, hVar);
            this.f32587d = eVar;
        }

        @Override // gk0.o
        protected Object c(d<ResponseT> dVar, Object[] objArr) {
            d<ResponseT> dVarB = this.f32587d.b(dVar);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return q.c(dVarB, continuation);
            } catch (Exception e11) {
                return q.e(e11, continuation);
            }
        }
    }

    o(x xVar, e.a aVar, h<e0, ResponseT> hVar) {
        this.f32580a = xVar;
        this.f32581b = aVar;
        this.f32582c = hVar;
    }

    private static <ResponseT, ReturnT> e<ResponseT, ReturnT> d(z zVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (e<ResponseT, ReturnT>) zVar.a(type, annotationArr);
        } catch (RuntimeException e11) {
            throw d0.o(method, e11, "Unable to create call adapter for %s", type);
        }
    }

    private static <ResponseT> h<e0, ResponseT> e(z zVar, Method method, Type type) {
        try {
            return zVar.h(type, method.getAnnotations());
        } catch (RuntimeException e11) {
            throw d0.o(method, e11, "Unable to create converter for %s", type);
        }
    }

    static <ResponseT, ReturnT> o<ResponseT, ReturnT> f(z zVar, Method method, x xVar) {
        Type genericReturnType;
        boolean z11;
        boolean z12;
        boolean zM;
        boolean z13 = xVar.f32697l;
        Annotation[] annotations = method.getAnnotations();
        if (z13) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeF = d0.f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (d0.h(typeF) == y.class && (typeF instanceof ParameterizedType)) {
                typeF = d0.g(0, (ParameterizedType) typeF);
                zM = false;
                z11 = true;
            } else {
                if (d0.h(typeF) == d.class) {
                    throw d0.n(method, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", d0.g(0, (ParameterizedType) typeF));
                }
                zM = d0.m(typeF);
                z11 = false;
            }
            genericReturnType = new d0.b(null, d.class, typeF);
            annotations = c0.a(annotations);
            z12 = zM;
        } else {
            genericReturnType = method.getGenericReturnType();
            z11 = false;
            z12 = false;
        }
        e eVarD = d(zVar, method, genericReturnType, annotations);
        Type typeA = eVarD.a();
        if (typeA == ve0.d0.class) {
            throw d0.n(method, "'" + d0.h(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeA == y.class) {
            throw d0.n(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (xVar.f32689d.equals("HEAD") && !Void.class.equals(typeA) && !d0.m(typeA)) {
            throw d0.n(method, "HEAD method must use Void or Unit as response type.", new Object[0]);
        }
        h hVarE = e(zVar, method, typeA);
        e.a aVar = zVar.f32728b;
        return !z13 ? new a(xVar, aVar, hVarE, eVarD) : z11 ? new c(xVar, aVar, hVarE, eVarD) : new b(xVar, aVar, hVarE, eVarD, false, z12);
    }

    @Override // gk0.a0
    final ReturnT a(Object obj, Object[] objArr) {
        return c(new r(this.f32580a, obj, objArr, this.f32581b, this.f32582c), objArr);
    }

    protected abstract ReturnT c(d<ResponseT> dVar, Object[] objArr);
}
