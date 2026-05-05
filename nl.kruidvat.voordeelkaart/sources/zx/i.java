package zx;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: MatcherInput.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class i {

    /* JADX INFO: compiled from: MatcherInput.java */
    enum a {
        UTF_16,
        UTF_8
    }

    /* JADX INFO: compiled from: MatcherInput.java */
    static class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f93757a;

        public b(CharSequence charSequence) {
            this.f93757a = charSequence;
        }

        @Override // zx.i
        public byte[] a() {
            return this.f93757a.toString().getBytes(Charset.forName("UTF-16"));
        }

        @Override // zx.i
        public CharSequence b() {
            return this.f93757a;
        }

        @Override // zx.i
        public a c() {
            return a.UTF_16;
        }

        @Override // zx.i
        public int d() {
            return this.f93757a.length();
        }
    }

    i() {
    }

    static i e(CharSequence charSequence) {
        return new b(charSequence);
    }

    abstract byte[] a();

    abstract CharSequence b();

    abstract a c();

    abstract int d();
}
