package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class LocaleListCompat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final LocaleListCompat f6467b = a(new Locale[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.core.os.a f6468a;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Locale[] f6469a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    static class b {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    private LocaleListCompat(androidx.core.os.a aVar) {
        this.f6468a = aVar;
    }

    public static LocaleListCompat a(Locale... localeArr) {
        return h(b.a(localeArr));
    }

    public static LocaleListCompat b(String str) {
        if (str == null || str.isEmpty()) {
            return d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i11 = 0; i11 < length; i11++) {
            localeArr[i11] = a.a(strArrSplit[i11]);
        }
        return a(localeArr);
    }

    public static LocaleListCompat d() {
        return f6467b;
    }

    public static LocaleListCompat h(LocaleList localeList) {
        return new LocaleListCompat(new androidx.core.os.b(localeList));
    }

    public Locale c(int i11) {
        return this.f6468a.get(i11);
    }

    public boolean e() {
        return this.f6468a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof LocaleListCompat) && this.f6468a.equals(((LocaleListCompat) obj).f6468a);
    }

    public int f() {
        return this.f6468a.size();
    }

    public String g() {
        return this.f6468a.a();
    }

    public int hashCode() {
        return this.f6468a.hashCode();
    }

    public String toString() {
        return this.f6468a.toString();
    }
}
