package b1;

import android.util.Rational;

/* JADX INFO: compiled from: ViewPort.java */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rational f9371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9373d;

    /* JADX INFO: compiled from: ViewPort.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rational f9375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9376c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9374a = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f9377d = 0;

        public a(Rational rational, int i11) {
            this.f9375b = rational;
            this.f9376c = i11;
        }

        public b2 a() {
            n7.g.h(this.f9375b, "The crop aspect ratio must be set.");
            return new b2(this.f9374a, this.f9375b, this.f9376c, this.f9377d);
        }

        public a b(int i11) {
            this.f9377d = i11;
            return this;
        }

        public a c(int i11) {
            this.f9374a = i11;
            return this;
        }
    }

    b2(int i11, Rational rational, int i12, int i13) {
        this.f9370a = i11;
        this.f9371b = rational;
        this.f9372c = i12;
        this.f9373d = i13;
    }

    public Rational a() {
        return this.f9371b;
    }

    public int b() {
        return this.f9373d;
    }

    public int c() {
        return this.f9372c;
    }

    public int d() {
        return this.f9370a;
    }
}
