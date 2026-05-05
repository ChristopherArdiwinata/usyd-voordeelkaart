package kotlin;

import com.adyen.threeds2.R;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: renamed from: ca0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\n\"\u001f\u0010\u0010\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u001c\u0010\u0013\u001a\n \f*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0012¨\u0006\u0014"}, d2 = {"j$/time/LocalDate", "b", "()Lj$/time/LocalDate;", "", "j$/time/LocalDateTime", "d", "(Ljava/lang/String;)Lj$/time/LocalDateTime;", "defaultFormat", "Ljava/util/Date;", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;", "j$/time/ZoneId", "kotlin.jvm.PlatformType", "a", "Lj$/time/ZoneId;", "()Lj$/time/ZoneId;", "ZoneIdCET", "j$/time/format/DateTimeFormatter", "Lj$/time/format/DateTimeFormatter;", "dateTimeISOFormatter", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1429j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ZoneId f12576a = ZoneId.of("Europe/Amsterdam");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final DateTimeFormatter f12577b = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ROOT);

    public static final ZoneId a() {
        return f12576a;
    }

    public static final LocalDate b() {
        LocalDate localDateNow = LocalDate.now(f12576a);
        s.h(localDateNow, "now(...)");
        return localDateNow;
    }

    public static final Date c(String str, String defaultFormat) {
        s.i(str, "<this>");
        s.i(defaultFormat, "defaultFormat");
        try {
            if (!r.q0(str)) {
                return new SimpleDateFormat(defaultFormat, Locale.getDefault()).parse(str);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final LocalDateTime d(String str) {
        s.i(str, "<this>");
        try {
            return LocalDateTime.parse(str, f12577b);
        } catch (Exception unused) {
            return null;
        }
    }
}
