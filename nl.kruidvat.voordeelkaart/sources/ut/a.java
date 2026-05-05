package ut;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MonitoringAnnotations.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f76478b = a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f76479a;

    /* JADX INFO: compiled from: MonitoringAnnotations.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap<String, String> f76480a = new HashMap<>();

        public a a() {
            if (this.f76480a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            a aVar = new a(Collections.unmodifiableMap(this.f76480a));
            this.f76480a = null;
            return aVar;
        }
    }

    public static b a() {
        return new b();
    }

    public Map<String, String> b() {
        return this.f76479a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f76479a.equals(((a) obj).f76479a);
        }
        return false;
    }

    public int hashCode() {
        return this.f76479a.hashCode();
    }

    public String toString() {
        return this.f76479a.toString();
    }

    private a(Map<String, String> map) {
        this.f76479a = map;
    }
}
