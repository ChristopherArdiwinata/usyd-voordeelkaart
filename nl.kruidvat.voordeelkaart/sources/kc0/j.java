package kc0;

import com.adyen.threeds2.R;
import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.format.DateTimeFormatter;
import j$.time.format.ResolverStyle;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: FormDateHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0017\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lkc0/j;", "", "<init>", "()V", "", "year", "month", "day", "j$/time/LocalDate", "f", "(III)Lj$/time/LocalDate;", "", "date", "g", "(Ljava/lang/String;)Lj$/time/LocalDate;", "j$/time/format/DateTimeFormatter", "formatter", "c", "(Lj$/time/LocalDate;Lj$/time/format/DateTimeFormatter;)Ljava/lang/String;", "a", "Ll30/m;", "e", "()Lj$/time/format/DateTimeFormatter;", "dtf", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l30.m dtf = l30.n.b(new z30.a() { // from class: kc0.i
        @Override // z30.a
        public final Object invoke() {
            return j.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeFormatter b() {
        return DateTimeFormatter.ofPattern("uuuu-MM-dd", Locale.ROOT).withResolverStyle(ResolverStyle.STRICT);
    }

    public static /* synthetic */ String d(j jVar, LocalDate localDate, DateTimeFormatter dateTimeFormatter, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            dateTimeFormatter = jVar.e();
        }
        return jVar.c(localDate, dateTimeFormatter);
    }

    private final DateTimeFormatter e() {
        Object value = this.dtf.getValue();
        kotlin.jvm.internal.s.h(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    public final String c(LocalDate date, DateTimeFormatter formatter) {
        kotlin.jvm.internal.s.i(date, "date");
        kotlin.jvm.internal.s.i(formatter, "formatter");
        try {
            return date.format(formatter);
        } catch (Exception unused) {
            return null;
        }
    }

    public final LocalDate f(int year, int month, int day) {
        Object objValueOf;
        Object objValueOf2;
        try {
            if (month < 10) {
                objValueOf = com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 + month;
            } else {
                objValueOf = Integer.valueOf(month);
            }
            if (day < 10) {
                objValueOf2 = com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 + day;
            } else {
                objValueOf2 = Integer.valueOf(day);
            }
            return LocalDate.parse(year + "-" + objValueOf + "-" + objValueOf2, e());
        } catch (DateTimeException unused) {
            return null;
        }
    }

    public final LocalDate g(String date) {
        kotlin.jvm.internal.s.i(date, "date");
        try {
            return LocalDate.parse(date, e());
        } catch (Exception unused) {
            return null;
        }
    }
}
