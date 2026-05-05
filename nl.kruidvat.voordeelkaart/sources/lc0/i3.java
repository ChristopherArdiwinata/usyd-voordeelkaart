package lc0;

import com.adyen.threeds2.R;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: GandalfUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006\"\u001c\u0010\t\u001a\n \u0004*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b\"\u001c\u0010\f\u001a\n \u0004*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u000b¨\u0006\r"}, d2 = {"", "j$/time/LocalDateTime", "b", "(Ljava/lang/String;)Lj$/time/LocalDateTime;", "kotlin.jvm.PlatformType", "a", "()Lj$/time/LocalDateTime;", "j$/time/ZoneId", "Lj$/time/ZoneId;", "ZoneIdUTC", "j$/time/format/DateTimeFormatter", "Lj$/time/format/DateTimeFormatter;", "gandalfDateFormatter", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ZoneId f47705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final DateTimeFormatter f47706b;

    static {
        ZoneId zoneIdOf = ZoneId.of("UTC");
        f47705a = zoneIdOf;
        f47706b = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ROOT).withZone(zoneIdOf);
    }

    public static final LocalDateTime a() {
        return LocalDateTime.now(f47705a);
    }

    public static final LocalDateTime b(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        try {
            return LocalDateTime.parse(str, f47706b);
        } catch (Exception unused) {
            return null;
        }
    }
}
