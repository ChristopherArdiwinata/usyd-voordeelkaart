package zf;

import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.b;
import x60.r;
import yf.ExpiryDate;
import zf.a;

/* JADX INFO: compiled from: CardExpiryDateValidator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u0017"}, d2 = {"Lzf/b;", "", "<init>", "()V", "Ljava/util/Calendar;", "expiryDateCalendar", "calendar", "", "b", "(Ljava/util/Calendar;Ljava/util/Calendar;)Z", "c", "", "expiryDate", "a", "(Ljava/lang/String;)Z", "Lzf/a;", "d", "(Ljava/lang/String;)Lzf/a;", "e", "(Ljava/lang/String;Ljava/util/Calendar;)Lzf/a;", "Ljava/text/SimpleDateFormat;", "Ljava/text/SimpleDateFormat;", "dateFormat", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f93366a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final SimpleDateFormat dateFormat;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/yy", Locale.ROOT);
        dateFormat = simpleDateFormat;
        simpleDateFormat.setLenient(false);
    }

    private b() {
    }

    private final boolean a(String expiryDate) {
        try {
            return dateFormat.parse(expiryDate) != null;
        } catch (ParseException unused) {
            sf.a aVar = sf.a.WARN;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "Invalid expiry date: " + expiryDate, null);
            }
            return false;
        }
    }

    private final boolean b(Calendar expiryDateCalendar, Calendar calendar) {
        Object objClone = calendar.clone();
        s.g(objClone, "null cannot be cast to non-null type java.util.GregorianCalendar");
        GregorianCalendar gregorianCalendar = (GregorianCalendar) objClone;
        gregorianCalendar.add(1, 30);
        return expiryDateCalendar.get(1) <= gregorianCalendar.get(1);
    }

    private final boolean c(Calendar expiryDateCalendar, Calendar calendar) {
        Object objClone = calendar.clone();
        s.g(objClone, "null cannot be cast to non-null type java.util.GregorianCalendar");
        GregorianCalendar gregorianCalendar = (GregorianCalendar) objClone;
        gregorianCalendar.add(2, -3);
        return expiryDateCalendar.compareTo((Calendar) gregorianCalendar) >= 0;
    }

    public final a d(String expiryDate) {
        s.i(expiryDate, "expiryDate");
        Calendar calendar = Calendar.getInstance();
        s.h(calendar, "getInstance(...)");
        return e(expiryDate, calendar);
    }

    public final a e(String expiryDate, Calendar calendar) throws ParseException {
        s.i(expiryDate, "expiryDate");
        s.i(calendar, "calendar");
        if (!a(expiryDate)) {
            return new a.InterfaceC1354a.C1355a();
        }
        Calendar calendarC = ExpiryDate.INSTANCE.c(expiryDate);
        boolean zB = b(calendarC, calendar);
        return (c(calendarC, calendar) && zB) ? new a.b() : !zB ? new a.InterfaceC1354a.b() : new a.InterfaceC1354a.c();
    }
}
