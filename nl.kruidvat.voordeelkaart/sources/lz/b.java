package lz;

import android.os.Build;
import com.adyen.threeds2.R;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.format.DateTimeFormatter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.o;

/* JADX INFO: compiled from: DateExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001c\u0010\u000b\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\n\"\u001c\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\r¨\u0006\u000f"}, d2 = {"", "", "b", "(Ljava/lang/String;)J", "dateString", "pattern", "a", "(Ljava/lang/String;Ljava/lang/String;)J", "j$/time/ZoneId", "kotlin.jvm.PlatformType", "Lj$/time/ZoneId;", "ZoneIdUTC", "j$/time/format/DateTimeFormatter", "Lj$/time/format/DateTimeFormatter;", "gandalfDateFormatter", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ZoneId f48880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final DateTimeFormatter f48881b;

    static {
        ZoneId zoneIdOf = ZoneId.of("UTC");
        f48880a = zoneIdOf;
        f48881b = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ROOT).withZone(zoneIdOf);
    }

    public static final long a(String dateString, String pattern) throws ParseException {
        s.i(dateString, "dateString");
        s.i(pattern, "pattern");
        Date date = new SimpleDateFormat(pattern, Locale.getDefault()).parse(dateString);
        if (date != null) {
            return date.getTime();
        }
        throw new IllegalArgumentException("Invalid date format");
    }

    public static final long b(String str) {
        s.i(str, "<this>");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return ZonedDateTime.parse(str, DateTimeFormatter.ISO_DATE_TIME).toInstant().toEpochMilli();
            }
            Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(new o("([+-]\\d{2}):(\\d{2})$").k(str, "$1$2"));
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }
}
