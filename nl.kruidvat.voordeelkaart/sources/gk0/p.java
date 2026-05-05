package gk0;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Invocation.java */
/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f32588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f32589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f32590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<?> f32591d;

    p(Class<?> cls, Object obj, Method method, List<?> list) {
        this.f32588a = cls;
        this.f32589b = obj;
        this.f32590c = method;
        this.f32591d = Collections.unmodifiableList(list);
    }

    public Method a() {
        return this.f32590c;
    }

    public Class<?> b() {
        return this.f32588a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f32588a.getName(), this.f32590c.getName(), this.f32591d);
    }
}
