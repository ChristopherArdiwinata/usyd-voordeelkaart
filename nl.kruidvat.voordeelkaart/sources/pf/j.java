package pf;

import com.adyen.threeds2.R;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.b;
import x60.r;

/* JADX INFO: compiled from: DateUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lpf/j;", "", "<init>", "()V", "", "month", "year", "f", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "date", "format", "", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "Ljava/util/Locale;", "shopperLocale", "inputFormat", "c", "(Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Calendar;", "calendar", "pattern", "a", "(Ljava/util/Calendar;Ljava/lang/String;)Ljava/lang/String;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f61443a = new j();

    private j() {
    }

    public static /* synthetic */ String b(j jVar, Calendar calendar, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "yyyy-MM-dd'T'HH:mm:ss";
        }
        return jVar.a(calendar, str);
    }

    public static /* synthetic */ String d(j jVar, String str, Locale locale, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = "yyyy-MM-dd'T'HH:mm:ss";
        }
        return jVar.c(str, locale, str2);
    }

    public static final String f(String month, String year) {
        s.i(month, "month");
        s.i(year, "year");
        return month + "/" + r.s1(year, 2);
    }

    public final String a(Calendar calendar, String pattern) {
        s.i(calendar, "calendar");
        s.i(pattern, "pattern");
        try {
            return new SimpleDateFormat(pattern, Locale.US).format(calendar.getTime());
        } catch (IllegalArgumentException e11) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = j.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "Provided pattern " + pattern + " is invalid", e11);
            }
            return null;
        }
    }

    public final String c(String date, Locale shopperLocale, String inputFormat) {
        s.i(date, "date");
        s.i(shopperLocale, "shopperLocale");
        s.i(inputFormat, "inputFormat");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(inputFormat, shopperLocale);
            DateFormat dateInstance = DateFormat.getDateInstance(3, shopperLocale);
            Date date2 = simpleDateFormat.parse(date);
            if (date2 != null) {
                return dateInstance.format(date2);
            }
            return null;
        } catch (ParseException e11) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = j.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "Provided date " + date + " does not match the given format " + inputFormat, e11);
            }
            return null;
        }
    }

    public final boolean e(String date, String format) {
        s.i(date, "date");
        s.i(format, "format");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format, Locale.US);
        simpleDateFormat.setLenient(false);
        try {
            simpleDateFormat.parse(date);
            return true;
        } catch (ParseException unused) {
            sf.a aVar = sf.a.ERROR;
            if (sf.b.INSTANCE.a().b(aVar)) {
                String name = j.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = sf.b.INSTANCE.a();
                bVarA.a(aVar, "CO." + name, "Provided date " + date + " does not match the given format " + format, null);
            }
            return false;
        }
    }
}
