package sp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LogSourceMetrics.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f69285c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f69287b;

    /* JADX INFO: compiled from: LogSourceMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f69288a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<c> f69289b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f69288a, Collections.unmodifiableList(this.f69289b));
        }

        public a b(List<c> list) {
            this.f69289b = list;
            return this;
        }

        public a c(String str) {
            this.f69288a = str;
            return this;
        }
    }

    d(String str, List<c> list) {
        this.f69286a = str;
        this.f69287b = list;
    }

    public static a c() {
        return new a();
    }

    @jv.d(tag = 2)
    public List<c> a() {
        return this.f69287b;
    }

    @jv.d(tag = 1)
    public String b() {
        return this.f69286a;
    }
}
