package androidx.appcompat.app;

import androidx.core.os.LocaleListCompat;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleOverlayHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class s {
    private static LocaleListCompat a(LocaleListCompat localeListCompat, LocaleListCompat localeListCompat2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i11 = 0;
        while (i11 < localeListCompat.f() + localeListCompat2.f()) {
            Locale localeC = i11 < localeListCompat.f() ? localeListCompat.c(i11) : localeListCompat2.c(i11 - localeListCompat.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i11++;
        }
        return LocaleListCompat.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static LocaleListCompat b(LocaleListCompat localeListCompat, LocaleListCompat localeListCompat2) {
        return (localeListCompat == null || localeListCompat.e()) ? LocaleListCompat.d() : a(localeListCompat, localeListCompat2);
    }
}
