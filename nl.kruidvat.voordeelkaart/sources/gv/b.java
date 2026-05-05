package gv;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FieldDescriptor.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Object> f32980b;

    /* JADX INFO: renamed from: gv.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FieldDescriptor.java */
    public static final class C0461b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f32981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Class<?>, Object> f32982b = null;

        C0461b(String str) {
            this.f32981a = str;
        }

        @NonNull
        public b a() {
            return new b(this.f32981a, this.f32982b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f32982b)));
        }

        @NonNull
        public <T extends Annotation> C0461b b(@NonNull T t11) {
            if (this.f32982b == null) {
                this.f32982b = new HashMap();
            }
            this.f32982b.put(t11.annotationType(), t11);
            return this;
        }
    }

    @NonNull
    public static C0461b a(@NonNull String str) {
        return new C0461b(str);
    }

    @NonNull
    public static b d(@NonNull String str) {
        return new b(str, Collections.EMPTY_MAP);
    }

    @NonNull
    public String b() {
        return this.f32979a;
    }

    public <T extends Annotation> T c(@NonNull Class<T> cls) {
        return (T) this.f32980b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f32979a.equals(bVar.f32979a) && this.f32980b.equals(bVar.f32980b);
    }

    public int hashCode() {
        return (this.f32979a.hashCode() * 31) + this.f32980b.hashCode();
    }

    @NonNull
    public String toString() {
        return "FieldDescriptor{name=" + this.f32979a + ", properties=" + this.f32980b.values() + "}";
    }

    private b(String str, Map<Class<?>, Object> map) {
        this.f32979a = str;
        this.f32980b = map;
    }
}
