package org.jsoup.select;

import java.util.regex.Pattern;
import org.jsoup.nodes.m;
import org.jsoup.nodes.s;
import org.jsoup.nodes.t;

/* JADX INFO: compiled from: NodeEvaluator.java */
/* JADX INFO: loaded from: classes6.dex */
abstract class e extends org.jsoup.select.d {

    /* JADX INFO: compiled from: NodeEvaluator.java */
    static class a extends e {
        a() {
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 4;
        }

        @Override // org.jsoup.select.e
        boolean k(t tVar) {
            return aj0.t.j(tVar.M());
        }

        public String toString() {
            return ":blank";
        }
    }

    /* JADX INFO: compiled from: NodeEvaluator.java */
    static class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58986a;

        public b(String str) {
            this.f58986a = aj0.f.a(aj0.t.t(str));
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 6;
        }

        @Override // org.jsoup.select.e
        boolean k(t tVar) {
            return aj0.f.a(tVar.M()).contains(this.f58986a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.f58986a);
        }
    }

    /* JADX INFO: compiled from: NodeEvaluator.java */
    static class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<? extends t> f58987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f58988b;

        c(Class<? extends t> cls, String str) {
            this.f58987a = cls;
            this.f58988b = "::" + str;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 1;
        }

        @Override // org.jsoup.select.e
        boolean k(t tVar) {
            return this.f58987a.isInstance(tVar);
        }

        public String toString() {
            return this.f58988b;
        }
    }

    /* JADX INFO: compiled from: NodeEvaluator.java */
    static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f58989a;

        protected d(Pattern pattern) {
            this.f58989a = pattern;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.e
        boolean k(t tVar) {
            return this.f58989a.matcher(tVar.M()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.f58989a);
        }
    }

    e() {
    }

    @Override // org.jsoup.select.d
    public boolean f(m mVar, m mVar2) {
        return k(mVar2);
    }

    @Override // org.jsoup.select.d
    boolean g(m mVar, s sVar) {
        return k(sVar);
    }

    @Override // org.jsoup.select.d
    boolean j() {
        return true;
    }

    abstract boolean k(t tVar);
}
