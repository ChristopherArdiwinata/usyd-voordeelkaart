package k40;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class d implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f43107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f43108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l30.m f43109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l30.m f43110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f43111e;

    public d(Class cls, Map map, l30.m mVar, l30.m mVar2, List list) {
        this.f43107a = cls;
        this.f43108b = map;
        this.f43109c = mVar;
        this.f43110d = mVar2;
        this.f43111e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return f.o(this.f43107a, this.f43108b, this.f43109c, this.f43110d, this.f43111e, obj, method, objArr);
    }
}
