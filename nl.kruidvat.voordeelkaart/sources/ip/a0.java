package ip;

import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: StdDateFormat.java */
/* JADX INFO: loaded from: classes4.dex */
public class a0 extends DateFormat {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final Pattern f39850g = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final Pattern f39851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final String[] f39852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static final TimeZone f39853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final Locale f39854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final DateFormat f39855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a0 f39856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final Calendar f39857n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient TimeZone f39858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Locale f39859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Boolean f39860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Calendar f39861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient DateFormat f39862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f39863f;

    static {
        try {
            f39851h = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
            f39852i = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSX", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
            TimeZone timeZone = DesugarTimeZone.getTimeZone("UTC");
            f39853j = timeZone;
            Locale locale = Locale.US;
            f39854k = locale;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
            f39855l = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            f39856m = new a0();
            f39857n = new GregorianCalendar(timeZone, locale);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    public a0() {
        this.f39863f = true;
        this.f39859b = f39854k;
    }

    private static final DateFormat b(DateFormat dateFormat, String str, TimeZone timeZone, Locale locale, Boolean bool) {
        DateFormat simpleDateFormat;
        if (locale.equals(f39854k)) {
            simpleDateFormat = (DateFormat) dateFormat.clone();
            if (timeZone != null) {
                simpleDateFormat.setTimeZone(timeZone);
            }
        } else {
            simpleDateFormat = new SimpleDateFormat(str, locale);
            if (timeZone == null) {
                timeZone = f39853j;
            }
            simpleDateFormat.setTimeZone(timeZone);
        }
        if (bool != null) {
            simpleDateFormat.setLenient(bool.booleanValue());
        }
        return simpleDateFormat;
    }

    protected static <T> boolean c(T t11, T t12) {
        if (t11 == t12) {
            return true;
        }
        return t11 != null && t11.equals(t12);
    }

    private static int j(String str, int i11) {
        return ((str.charAt(i11) - '0') * 10) + (str.charAt(i11 + 1) - '0');
    }

    private static int k(String str, int i11) {
        return ((str.charAt(i11) - '0') * 1000) + ((str.charAt(i11 + 1) - '0') * 100) + ((str.charAt(i11 + 2) - '0') * 10) + (str.charAt(i11 + 3) - '0');
    }

    private Date n(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return new Date(ko.h.m(str));
        } catch (NumberFormatException unused) {
            throw new ParseException(String.format("Timestamp value %s out of 64-bit value range", str), parsePosition.getErrorIndex());
        }
    }

    private static void q(StringBuffer stringBuffer, int i11) {
        int i12 = i11 / 10;
        if (i12 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i12 + 48));
            i11 -= i12 * 10;
        }
        stringBuffer.append((char) (i11 + 48));
    }

    private static void r(StringBuffer stringBuffer, int i11) {
        int i12 = i11 / 100;
        if (i12 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i12 + 48));
            i11 -= i12 * 100;
        }
        q(stringBuffer, i11);
    }

    private static void s(StringBuffer stringBuffer, int i11) {
        int i12 = i11 / 100;
        if (i12 == 0) {
            stringBuffer.append('0');
            stringBuffer.append('0');
        } else {
            if (i12 > 99) {
                stringBuffer.append(i12);
            } else {
                q(stringBuffer, i12);
            }
            i11 -= i12 * 100;
        }
        q(stringBuffer, i11);
    }

    protected void a() {
        this.f39862e = null;
    }

    protected void d(TimeZone timeZone, Locale locale, Date date, StringBuffer stringBuffer) {
        Calendar calendarI = i(timeZone);
        calendarI.setTime(date);
        int i11 = calendarI.get(1);
        if (calendarI.get(0) == 0) {
            e(stringBuffer, i11);
        } else {
            if (i11 > 9999) {
                stringBuffer.append('+');
            }
            s(stringBuffer, i11);
        }
        stringBuffer.append('-');
        q(stringBuffer, calendarI.get(2) + 1);
        stringBuffer.append('-');
        q(stringBuffer, calendarI.get(5));
        stringBuffer.append('T');
        q(stringBuffer, calendarI.get(11));
        stringBuffer.append(':');
        q(stringBuffer, calendarI.get(12));
        stringBuffer.append(':');
        q(stringBuffer, calendarI.get(13));
        stringBuffer.append(com.modiface.mfecommon.utils.h.f20778d);
        r(stringBuffer, calendarI.get(14));
        int offset = timeZone.getOffset(calendarI.getTimeInMillis());
        if (offset == 0) {
            if (this.f39863f) {
                stringBuffer.append("+00:00");
                return;
            } else {
                stringBuffer.append("+0000");
                return;
            }
        }
        int i12 = offset / 60000;
        int iAbs = Math.abs(i12 / 60);
        int iAbs2 = Math.abs(i12 % 60);
        stringBuffer.append(offset < 0 ? '-' : '+');
        q(stringBuffer, iAbs);
        if (this.f39863f) {
            stringBuffer.append(':');
        }
        q(stringBuffer, iAbs2);
    }

    protected void e(StringBuffer stringBuffer, int i11) {
        if (i11 == 1) {
            stringBuffer.append("+0000");
        } else {
            stringBuffer.append('-');
            s(stringBuffer, i11 - 1);
        }
    }

    @Override // java.text.DateFormat
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        TimeZone timeZone = this.f39858a;
        if (timeZone == null) {
            timeZone = f39853j;
        }
        d(timeZone, this.f39859b, date, stringBuffer);
        return stringBuffer;
    }

    @Override // java.text.DateFormat
    public TimeZone getTimeZone() {
        return this.f39858a;
    }

    @Override // java.text.DateFormat
    public int hashCode() {
        return System.identityHashCode(this);
    }

    protected Calendar i(TimeZone timeZone) {
        Calendar calendar = this.f39861d;
        if (calendar == null) {
            calendar = (Calendar) f39857n.clone();
            this.f39861d = calendar;
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(isLenient());
        return calendar;
    }

    @Override // java.text.DateFormat
    public boolean isLenient() {
        Boolean bool = this.f39860c;
        return bool == null || bool.booleanValue();
    }

    protected Date l(String str, ParsePosition parsePosition) throws ParseException, IllegalArgumentException {
        String str2;
        int i11;
        int i12;
        int i13;
        int iJ;
        int length = str.length();
        TimeZone timeZone = f39853j;
        if (this.f39858a != null && 'Z' != str.charAt(length - 1)) {
            timeZone = this.f39858a;
        }
        Calendar calendarI = i(timeZone);
        calendarI.clear();
        int iCharAt = 0;
        if (length > 10) {
            Matcher matcher = f39851h.matcher(str);
            if (matcher.matches()) {
                int iStart = matcher.start(2);
                int iEnd = matcher.end(2);
                int i14 = iEnd - iStart;
                if (i14 > 1) {
                    i11 = 2;
                    int iJ2 = j(str, iStart + 1) * 3600;
                    if (i14 >= 5) {
                        iJ2 += j(str, iEnd - 2) * 60;
                    }
                    calendarI.set(15, str.charAt(iStart) == '-' ? iJ2 * (-1000) : iJ2 * 1000);
                    calendarI.set(16, 0);
                } else {
                    i11 = 2;
                }
                int iK = k(str, 0);
                int iJ3 = j(str, 5) - 1;
                int iJ4 = j(str, 8);
                int iJ5 = j(str, 11);
                int iJ6 = j(str, 14);
                if (length <= 16 || str.charAt(16) != ':') {
                    i12 = iJ3;
                    i13 = iK;
                    iJ = 0;
                } else {
                    i12 = iJ3;
                    i13 = iK;
                    iJ = j(str, 17);
                }
                int i15 = i11;
                calendarI.set(i13, i12, iJ4, iJ5, iJ6, iJ);
                int iStart2 = matcher.start(1);
                int i16 = iStart2 + 1;
                int iEnd2 = matcher.end(1);
                if (i16 >= iEnd2) {
                    calendarI.set(14, 0);
                } else {
                    int i17 = iEnd2 - i16;
                    if (i17 != 0) {
                        if (i17 != 1) {
                            if (i17 != i15) {
                                if (i17 != 3 && i17 > 9) {
                                    throw new ParseException(String.format("Cannot parse date \"%s\": invalid fractional seconds '%s'; can use at most 9 digits", str, matcher.group(1).substring(1)), i16);
                                }
                                iCharAt = str.charAt(iStart2 + 3) - '0';
                            }
                            iCharAt += (str.charAt(iStart2 + i15) - '0') * 10;
                        }
                        iCharAt += (str.charAt(i16) - '0') * 100;
                    }
                    calendarI.set(14, iCharAt);
                }
                return calendarI.getTime();
            }
            str2 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
        } else {
            if (f39850g.matcher(str).matches()) {
                calendarI.set(k(str, 0), j(str, 5) - 1, j(str, 8), 0, 0, 0);
                calendarI.set(14, 0);
                return calendarI.getTime();
            }
            str2 = "yyyy-MM-dd";
        }
        throw new ParseException(String.format("Cannot parse date \"%s\": while it seems to fit format '%s', parsing fails (leniency? %s)", str, str2, this.f39860c), 0);
    }

    protected Date m(String str, ParsePosition parsePosition) throws ParseException {
        if (p(str)) {
            return t(str, parsePosition);
        }
        int length = str.length();
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt < '0' || cCharAt > '9') {
                if (length > 0 || cCharAt != '-') {
                    break;
                }
            }
        }
        return (length >= 0 || !(str.charAt(0) == '-' || ko.h.a(str, false))) ? u(str, parsePosition) : n(str, parsePosition);
    }

    @Override // java.text.DateFormat, java.text.Format
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a0 clone() {
        return new a0(this.f39858a, this.f39859b, this.f39860c, this.f39863f);
    }

    protected boolean p(String str) {
        return str.length() >= 7 && Character.isDigit(str.charAt(0)) && Character.isDigit(str.charAt(3)) && str.charAt(4) == '-' && Character.isDigit(str.charAt(5));
    }

    @Override // java.text.DateFormat
    public Date parse(String str) throws ParseException {
        String strTrim = str.trim();
        ParsePosition parsePosition = new ParsePosition(0);
        Date dateM = m(strTrim, parsePosition);
        if (dateM != null) {
            return dateM;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f39852i) {
            if (sb2.length() > 0) {
                sb2.append("\", \"");
            } else {
                sb2.append('\"');
            }
            sb2.append(str2);
        }
        sb2.append('\"');
        throw new ParseException(String.format("Cannot parse date \"%s\": not compatible with any of standard forms (%s)", strTrim, sb2.toString()), parsePosition.getErrorIndex());
    }

    @Override // java.text.DateFormat
    public void setLenient(boolean z11) {
        Boolean boolValueOf = Boolean.valueOf(z11);
        if (c(boolValueOf, this.f39860c)) {
            return;
        }
        this.f39860c = boolValueOf;
        a();
    }

    @Override // java.text.DateFormat
    public void setTimeZone(TimeZone timeZone) {
        if (timeZone.equals(this.f39858a)) {
            return;
        }
        a();
        this.f39858a = timeZone;
    }

    protected Date t(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return l(str, parsePosition);
        } catch (IllegalArgumentException e11) {
            throw new ParseException(String.format("Cannot parse date \"%s\", problem: %s", str, e11.getMessage()), parsePosition.getErrorIndex());
        }
    }

    public String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", getClass().getName(), this.f39858a, this.f39859b, this.f39860c);
    }

    protected Date u(String str, ParsePosition parsePosition) {
        if (this.f39862e == null) {
            this.f39862e = b(f39855l, "EEE, dd MMM yyyy HH:mm:ss zzz", this.f39858a, this.f39859b, this.f39860c);
        }
        return this.f39862e.parse(str, parsePosition);
    }

    public String v() {
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("[one of: '");
        sb2.append("yyyy-MM-dd'T'HH:mm:ss.SSSX");
        sb2.append("', '");
        sb2.append("EEE, dd MMM yyyy HH:mm:ss zzz");
        sb2.append("' (");
        sb2.append(Boolean.FALSE.equals(this.f39860c) ? "strict" : "lenient");
        sb2.append(")]");
        return sb2.toString();
    }

    public a0 x(Boolean bool) {
        return c(bool, this.f39860c) ? this : new a0(this.f39858a, this.f39859b, bool, this.f39863f);
    }

    public a0 y(Locale locale) {
        return locale.equals(this.f39859b) ? this : new a0(this.f39858a, locale, this.f39860c, this.f39863f);
    }

    public a0 z(TimeZone timeZone) {
        if (timeZone == null) {
            timeZone = f39853j;
        }
        TimeZone timeZone2 = this.f39858a;
        return (timeZone == timeZone2 || timeZone.equals(timeZone2)) ? this : new a0(timeZone, this.f39859b, this.f39860c, this.f39863f);
    }

    protected a0(TimeZone timeZone, Locale locale, Boolean bool, boolean z11) {
        this.f39858a = timeZone;
        this.f39859b = locale;
        this.f39860c = bool;
        this.f39863f = z11;
    }

    @Override // java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        try {
            return m(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }
}
