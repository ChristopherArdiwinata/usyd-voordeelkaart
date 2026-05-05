package com.ovolab.asw.consumer2.forms.utils;

import com.adyen.threeds2.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.z;

/* JADX INFO: compiled from: OVODate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\u0014\u001a\u00020\u000f*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0012\u0010\u0015\u001a\u00020\u000f*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0016"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/utils/OVODate;", "", "<init>", "()V", "parseIsoDate", "Ljava/util/Date;", "date", "", "getYearDifference", "", "startDateString", "endDateString", "startDate", "endDate", "isDateBeforeMonth", "", "dateString", "month", "pastOrPresentDate", "dateIsAfter", "isAfter", "isBefore", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OVODate {
    public static final OVODate INSTANCE = new OVODate();

    private OVODate() {
    }

    public final boolean dateIsAfter(String startDateString, String endDateString) {
        s.i(startDateString, "startDateString");
        if (endDateString == null) {
            return false;
        }
        l30.s sVarA = z.a(parseIsoDate(startDateString), parseIsoDate(endDateString));
        Date date = (Date) sVarA.a();
        Date date2 = (Date) sVarA.b();
        if (date == null || date2 == null) {
            return false;
        }
        return isAfter(date, date2);
    }

    public final int getYearDifference(String startDateString) {
        s.i(startDateString, "startDateString");
        Date isoDate = parseIsoDate(startDateString);
        if (isoDate != null) {
            return getYearDifference(isoDate, new Date());
        }
        return -1;
    }

    public final boolean isAfter(Date date, Date date2) {
        s.i(date, "<this>");
        s.i(date2, "date");
        return date.getTime() > date2.getTime();
    }

    public final boolean isBefore(Date date, Date date2) {
        s.i(date, "<this>");
        s.i(date2, "date");
        return date.getTime() < date2.getTime();
    }

    public final boolean isDateBeforeMonth(String dateString, int month) {
        s.i(dateString, "dateString");
        Date isoDate = parseIsoDate(dateString);
        if (isoDate == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(isoDate);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date());
        calendar2.add(2, month);
        return calendar.before(calendar2) && isAfter(isoDate, new Date());
    }

    public final Date parseIsoDate(String date) {
        s.i(date, "date");
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(date);
    }

    public final boolean pastOrPresentDate(String date) {
        s.i(date, "date");
        l30.s sVarA = z.a(parseIsoDate(date), new Date());
        Date date2 = (Date) sVarA.a();
        Date date3 = (Date) sVarA.b();
        if (date2 != null) {
            return isBefore(date2, date3);
        }
        return false;
    }

    public final int getYearDifference(String startDateString, String endDateString) {
        s.i(startDateString, "startDateString");
        s.i(endDateString, "endDateString");
        l30.s sVarA = z.a(parseIsoDate(startDateString), parseIsoDate(endDateString));
        Date date = (Date) sVarA.a();
        Date date2 = (Date) sVarA.b();
        if (date == null || date2 == null) {
            return -1;
        }
        return getYearDifference(date, date2);
    }

    public final int getYearDifference(Date startDate, Date endDate) {
        s.i(startDate, "startDate");
        s.i(endDate, "endDate");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(startDate);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(endDate);
        int i11 = calendar2.get(1) - calendar.get(1);
        return (calendar.get(2) > calendar2.get(2) || (calendar.get(2) == calendar.get(2) && calendar.get(5) > calendar2.get(5))) ? i11 - 1 : i11;
    }
}
