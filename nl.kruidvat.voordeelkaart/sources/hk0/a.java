package hk0;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import gk0.h;
import gk0.z;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import ve0.c0;
import ve0.e0;

/* JADX INFO: compiled from: GsonConverterFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public final class a extends h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f35322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35323b;

    private a(Gson gson, boolean z11) {
        this.f35322a = gson;
        this.f35323b = z11;
    }

    public static a f(Gson gson) {
        if (gson != null) {
            return new a(gson, false);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // gk0.h.a
    public h<?, c0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, z zVar) {
        return new b(this.f35322a, this.f35322a.getAdapter(TypeToken.get(type)), this.f35323b);
    }

    @Override // gk0.h.a
    public h<e0, ?> d(Type type, Annotation[] annotationArr, z zVar) {
        return new c(this.f35322a, this.f35322a.getAdapter(TypeToken.get(type)));
    }
}
