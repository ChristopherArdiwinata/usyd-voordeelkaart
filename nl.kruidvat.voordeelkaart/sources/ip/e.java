package ip;

import io.r;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: BeanUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static String a(ro.k kVar) {
        String str;
        String str2;
        String name = kVar.q().getName();
        if (c(name)) {
            if (name.indexOf(46, 10) >= 0) {
                return null;
            }
            str = "Java 8 date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-jsr310";
        } else {
            if (!d(name)) {
                return null;
            }
            str = "Joda date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-joda";
        }
        return String.format("%s type %s not supported by default: add Module \"%s\" to enable handling", str, h.G(kVar), str2);
    }

    public static Object b(ro.k kVar) {
        Class<?> clsQ = kVar.q();
        Class<?> clsC0 = h.c0(clsQ);
        if (clsC0 != null) {
            return h.m(clsC0);
        }
        if (kVar.E() || kVar.d()) {
            return r.a.NON_EMPTY;
        }
        if (clsQ == String.class) {
            return "";
        }
        if (kVar.O(Date.class)) {
            return new Date(0L);
        }
        if (!kVar.O(Calendar.class)) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(0L);
        return gregorianCalendar;
    }

    private static boolean c(String str) {
        return str.startsWith("java.time.");
    }

    private static boolean d(String str) {
        return str.startsWith("org.joda.time.");
    }
}
