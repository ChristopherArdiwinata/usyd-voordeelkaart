package yf;

import com.adyen.threeds2.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: yf.a, reason: from toString */
/* JADX INFO: compiled from: ExpiryDate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lyf/a;", "", "", "expiryMonth", "expiryYear", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "c", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ExpiryDate {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SimpleDateFormat f90765d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int expiryMonth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int expiryYear;

    /* JADX INFO: renamed from: yf.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ExpiryDate.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lyf/a$a;", "", "<init>", "()V", "Ljava/util/Calendar;", "calendar", "Ll30/j0;", "a", "(Ljava/util/Calendar;)V", "", "expiryDate", "Lyf/a;", "b", "(Ljava/lang/String;)Lyf/a;", "c", "(Ljava/lang/String;)Ljava/util/Calendar;", "DATE_FORMAT", "Ljava/lang/String;", "", "MAXIMUM_EXPIRED_MONTHS", "I", "MAXIMUM_YEARS_IN_FUTURE", "YEARS_IN_CENTURY", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(Calendar calendar) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 30);
            if (calendar.get(1) / 100 < calendar2.get(1) / 100) {
                calendar.add(1, 100);
            }
        }

        public final ExpiryDate b(String expiryDate) {
            s.i(expiryDate, "expiryDate");
            try {
                Calendar calendarC = c(expiryDate);
                return new ExpiryDate(calendarC.get(2) + 1, calendarC.get(1));
            } catch (ParseException unused) {
                return wf.a.f84118b;
            }
        }

        public final Calendar c(String expiryDate) throws ParseException {
            s.i(expiryDate, "expiryDate");
            Date date = ExpiryDate.f90765d.parse(expiryDate);
            if (date == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            s.f(calendar);
            a(calendar);
            calendar.add(2, 1);
            calendar.add(5, -1);
            return calendar;
        }

        private Companion() {
        }
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/yy", Locale.ROOT);
        f90765d = simpleDateFormat;
        simpleDateFormat.setLenient(false);
    }

    public ExpiryDate(int i11, int i12) {
        this.expiryMonth = i11;
        this.expiryYear = i12;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getExpiryMonth() {
        return this.expiryMonth;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getExpiryYear() {
        return this.expiryYear;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiryDate)) {
            return false;
        }
        ExpiryDate expiryDate = (ExpiryDate) other;
        return this.expiryMonth == expiryDate.expiryMonth && this.expiryYear == expiryDate.expiryYear;
    }

    public int hashCode() {
        return (Integer.hashCode(this.expiryMonth) * 31) + Integer.hashCode(this.expiryYear);
    }

    public String toString() {
        return "ExpiryDate(expiryMonth=" + this.expiryMonth + ", expiryYear=" + this.expiryYear + ")";
    }
}
