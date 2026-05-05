package com.ovolab.asw.consumer2.network;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u001a\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u001a\u0012\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"serverDateFormat", "Ljava/text/SimpleDateFormat;", "clientDateFormat", "convertServerToClientDateString", "", "date", "convertToDate", "Ljava/util/Date;", "convertFromDate", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class UtilsKt {
    private static final SimpleDateFormat clientDateFormat;
    private static final SimpleDateFormat serverDateFormat;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        serverDateFormat = simpleDateFormat;
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd-MM-yyyy");
        simpleDateFormat2.setTimeZone(TimeZone.getDefault());
        clientDateFormat = simpleDateFormat2;
    }

    public static final String convertFromDate(Date date) {
        if (date != null) {
            return serverDateFormat.format(date);
        }
        return null;
    }

    public static final String convertServerToClientDateString(String str) throws ParseException {
        Date date;
        if (str == null || (date = serverDateFormat.parse(str)) == null) {
            return null;
        }
        return clientDateFormat.format(date);
    }

    public static final Date convertToDate(String str) throws ParseException {
        if (str != null) {
            return serverDateFormat.parse(str);
        }
        return null;
    }
}
