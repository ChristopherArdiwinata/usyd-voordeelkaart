package sp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pp.m;

/* JADX INFO: compiled from: ClientMetrics.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f69268e = new C1057a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f69269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f69270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f69271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f69272d;

    /* JADX INFO: renamed from: sp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientMetrics.java */
    public static final class C1057a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f69273a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<d> f69274b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f69275c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f69276d = "";

        C1057a() {
        }

        public C1057a a(d dVar) {
            this.f69274b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f69273a, Collections.unmodifiableList(this.f69274b), this.f69275c, this.f69276d);
        }

        public C1057a c(String str) {
            this.f69276d = str;
            return this;
        }

        public C1057a d(b bVar) {
            this.f69275c = bVar;
            return this;
        }

        public C1057a e(f fVar) {
            this.f69273a = fVar;
            return this;
        }
    }

    a(f fVar, List<d> list, b bVar, String str) {
        this.f69269a = fVar;
        this.f69270b = list;
        this.f69271c = bVar;
        this.f69272d = str;
    }

    public static C1057a e() {
        return new C1057a();
    }

    @jv.d(tag = 4)
    public String a() {
        return this.f69272d;
    }

    @jv.d(tag = 3)
    public b b() {
        return this.f69271c;
    }

    @jv.d(tag = 2)
    public List<d> c() {
        return this.f69270b;
    }

    @jv.d(tag = 1)
    public f d() {
        return this.f69269a;
    }

    public byte[] f() {
        return m.a(this);
    }
}
