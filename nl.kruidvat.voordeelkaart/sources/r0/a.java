package r0;

import android.os.Bundle;

/* JADX INFO: compiled from: CustomTabColorSchemeParams.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f64250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f64251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f64252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f64253d;

    /* JADX INFO: renamed from: r0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomTabColorSchemeParams.java */
    public static final class C0996a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f64254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f64255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f64256c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f64257d;

        public a a() {
            return new a(this.f64254a, this.f64255b, this.f64256c, this.f64257d);
        }

        public C0996a b(int i11) {
            this.f64256c = Integer.valueOf(i11 | (-16777216));
            return this;
        }

        public C0996a c(int i11) {
            this.f64257d = Integer.valueOf(i11);
            return this;
        }

        public C0996a d(int i11) {
            this.f64255b = Integer.valueOf(i11);
            return this;
        }

        public C0996a e(int i11) {
            this.f64254a = Integer.valueOf(i11 | (-16777216));
            return this;
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f64250a = num;
        this.f64251b = num2;
        this.f64252c = num3;
        this.f64253d = num4;
    }

    Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f64250a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f64251b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f64252c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f64253d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
