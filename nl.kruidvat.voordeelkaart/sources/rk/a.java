package rk;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import x60.o;

/* JADX INFO: compiled from: Iban.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0002\u0006\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0012\n\u0004\b\n\u0010\u0007\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\tR\u001d\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\u0012\n\u0004\b\u0012\u0010\u0007\u0012\u0004\b\u0014\u0010\r\u001a\u0004\b\u0013\u0010\t¨\u0006\u0017"}, d2 = {"Lrk/a;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "b", "getCountryCode", "getCountryCode$annotations", "()V", "countryCode", "c", "getCheckDigits", "checkDigits", "d", "getBban", "getBban$annotations", "bban", "e", "sepa_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, b> f65934f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String value;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String countryCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String checkDigits;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String bban;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BigInteger f65935g = new BigInteger("97");

    /* JADX INFO: renamed from: rk.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Iban.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0007J\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00118FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lrk/a$a;", "", "<init>", "()V", "", "value", "d", "(Ljava/lang/String;)Ljava/lang/String;", "normalizedIban", "", "c", "(Ljava/lang/String;)Z", "ibanValue", "a", "Lrk/a;", "e", "(Ljava/lang/String;)Lrk/a;", "", "b", "()I", "getFormattedMaxLength$annotations", "formattedMaxLength", "CHECK_DIGIT_POSITION_END", "I", "CHECK_DIGIT_POSITION_START", "COUNTRY_CODE_POSITION_END", "", "Lrk/a$b;", "COUNTRY_DETAILS", "Ljava/util/Map;", "COUNTRY_NAME_SIZE", "IBAN_BLOCK_SIZE", "Ljava/math/BigInteger;", "VALIDATION_MODULUS", "Ljava/math/BigInteger;", "sepa_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean c(String normalizedIban) {
            String strSubstring = normalizedIban.substring(4);
            s.h(strSubstring, "substring(...)");
            String strSubstring2 = normalizedIban.substring(0, 4);
            s.h(strSubstring2, "substring(...)");
            String str = strSubstring + strSubstring2;
            StringBuilder sb2 = new StringBuilder();
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                sb2.append(Character.getNumericValue(str.charAt(i11)));
            }
            return new BigInteger(sb2.toString()).mod(a.f65935g).intValue() == 1;
        }

        private final String d(String value) {
            String strK;
            String strK2;
            if (value != null && (strK = new o("[^\\a-zA-Z]&&[^\\d]").k(value, "")) != null && (strK2 = new o("\\s").k(strK, "")) != null) {
                Locale ROOT = Locale.ROOT;
                s.h(ROOT, "ROOT");
                String upperCase = strK2.toUpperCase(ROOT);
                s.h(upperCase, "toUpperCase(...)");
                if (upperCase != null) {
                    return upperCase;
                }
            }
            return "";
        }

        public final String a(String ibanValue) {
            String strK = new o("(.{4})").k(d(ibanValue), "$1 ");
            int length = strK.length() - 1;
            int i11 = 0;
            boolean z11 = false;
            while (i11 <= length) {
                boolean z12 = s.k(strK.charAt(!z11 ? i11 : length), 32) <= 0;
                if (z11) {
                    if (!z12) {
                        break;
                    }
                    length--;
                } else if (z12) {
                    i11++;
                } else {
                    z11 = true;
                }
            }
            return strK.subSequence(i11, length + 1).toString();
        }

        public final int b() {
            int length = 0;
            for (b bVar : a.f65934f.values()) {
                if (bVar.getLength() > length) {
                    length = bVar.getLength();
                }
            }
            return length + ((length / 4) - 1);
        }

        public final a e(String value) {
            b bVar;
            String strD = d(value);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (strD.length() >= 2) {
                Map map = a.f65934f;
                String strSubstring = strD.substring(0, 2);
                s.h(strSubstring, "substring(...)");
                bVar = (b) map.get(strSubstring);
            } else {
                bVar = null;
            }
            if (bVar != null && bVar.b(strD) && c(strD)) {
                return new a(strD, defaultConstructorMarker);
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        HashMap map = new HashMap();
        Pattern patternCompile = Pattern.compile("^AD\\d{10}[0-9A-Z]{12}$");
        s.h(patternCompile, "compile(...)");
        map.put("AD", new b(patternCompile, 24, false, 4, null));
        Pattern patternCompile2 = Pattern.compile("^AE\\d{21}$");
        s.h(patternCompile2, "compile(...)");
        map.put("AE", new b(patternCompile2, 23, false, 4, null));
        Pattern patternCompile3 = Pattern.compile("^AL\\d{10}[0-9A-Z]{16}$");
        s.h(patternCompile3, "compile(...)");
        map.put("AL", new b(patternCompile3, 28, false, 4, null));
        Pattern patternCompile4 = Pattern.compile("^AT\\d{18}$");
        s.h(patternCompile4, "compile(...)");
        map.put("AT", new b(patternCompile4, 20, true));
        Pattern patternCompile5 = Pattern.compile("^BA\\d{18}$");
        s.h(patternCompile5, "compile(...)");
        int i11 = 4;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z11 = false;
        map.put("BA", new b(patternCompile5, 20, z11, i11, defaultConstructorMarker));
        Pattern patternCompile6 = Pattern.compile("^BE\\d{14}$");
        s.h(patternCompile6, "compile(...)");
        map.put("BE", new b(patternCompile6, 16, true));
        Pattern patternCompile7 = Pattern.compile("^BG\\d{2}[A-Z]{4}\\d{6}[0-9A-Z]{8}$");
        s.h(patternCompile7, "compile(...)");
        map.put("BG", new b(patternCompile7, 22, true));
        Pattern patternCompile8 = Pattern.compile("^BH\\d{2}[A-Z]{4}[0-9A-Z]{14}$");
        s.h(patternCompile8, "compile(...)");
        map.put("BH", new b(patternCompile8, 22, z11, i11, defaultConstructorMarker));
        Pattern patternCompile9 = Pattern.compile("^CH\\d{7}[0-9A-Z]{12}$");
        s.h(patternCompile9, "compile(...)");
        map.put("CH", new b(patternCompile9, 21, true));
        Pattern patternCompile10 = Pattern.compile("^CY\\d{10}[0-9A-Z]{16}$");
        s.h(patternCompile10, "compile(...)");
        map.put("CY", new b(patternCompile10, 21, true));
        Pattern patternCompile11 = Pattern.compile("^CZ\\d{22}$");
        s.h(patternCompile11, "compile(...)");
        map.put("CZ", new b(patternCompile11, 24, true));
        Pattern patternCompile12 = Pattern.compile("^DE\\d{20}$");
        s.h(patternCompile12, "compile(...)");
        map.put("DE", new b(patternCompile12, 22, true));
        Pattern patternCompile13 = Pattern.compile("^DK\\d{16}$|^FO\\d{16}$|^GL\\d{16}$");
        s.h(patternCompile13, "compile(...)");
        map.put("DK", new b(patternCompile13, 18, true));
        Pattern patternCompile14 = Pattern.compile("^DO\\d{2}[0-9A-Z]{4}\\d{20}$");
        s.h(patternCompile14, "compile(...)");
        map.put("DO", new b(patternCompile14, 28, false, 4, null));
        Pattern patternCompile15 = Pattern.compile("^EE\\d{18}$");
        s.h(patternCompile15, "compile(...)");
        map.put("EE", new b(patternCompile15, 20, true));
        Pattern patternCompile16 = Pattern.compile("^ES\\d{22}$");
        s.h(patternCompile16, "compile(...)");
        map.put("ES", new b(patternCompile16, 24, true));
        Pattern patternCompile17 = Pattern.compile("^FI\\d{16}$");
        s.h(patternCompile17, "compile(...)");
        map.put("FI", new b(patternCompile17, 18, true));
        Pattern patternCompile18 = Pattern.compile("^FR\\d{12}[0-9A-Z]{11}\\d{2}$");
        s.h(patternCompile18, "compile(...)");
        map.put("FR", new b(patternCompile18, 27, true));
        Pattern patternCompile19 = Pattern.compile("^GB\\d{2}[A-Z]{4}\\d{14}$");
        s.h(patternCompile19, "compile(...)");
        map.put("GB", new b(patternCompile19, 22, true));
        Pattern patternCompile20 = Pattern.compile("^GE\\d{2}[A-Z]{2}\\d{16}$");
        s.h(patternCompile20, "compile(...)");
        map.put("GE", new b(patternCompile20, 22, false, 4, null));
        Pattern patternCompile21 = Pattern.compile("^GI\\d{2}[A-Z]{4}[0-9A-Z]{15}$");
        s.h(patternCompile21, "compile(...)");
        int i12 = 4;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        int i13 = 23;
        boolean z12 = false;
        map.put("GI", new b(patternCompile21, i13, z12, i12, defaultConstructorMarker2));
        Pattern patternCompile22 = Pattern.compile("^GR\\d{9}[0-9A-Z]{16}$");
        s.h(patternCompile22, "compile(...)");
        map.put("GR", new b(patternCompile22, 27, true));
        Pattern patternCompile23 = Pattern.compile("^HR\\d{19}$");
        s.h(patternCompile23, "compile(...)");
        map.put("HR", new b(patternCompile23, 21, true));
        Pattern patternCompile24 = Pattern.compile("^HU\\d{26}$");
        s.h(patternCompile24, "compile(...)");
        map.put("HU", new b(patternCompile24, 28, true));
        Pattern patternCompile25 = Pattern.compile("^IE\\d{2}[A-Z]{4}\\d{14}$");
        s.h(patternCompile25, "compile(...)");
        map.put("IE", new b(patternCompile25, 22, true));
        Pattern patternCompile26 = Pattern.compile("^IL\\d{21}$");
        s.h(patternCompile26, "compile(...)");
        map.put("IL", new b(patternCompile26, i13, z12, i12, defaultConstructorMarker2));
        Pattern patternCompile27 = Pattern.compile("^IS\\d{24}$");
        s.h(patternCompile27, "compile(...)");
        map.put("IS", new b(patternCompile27, 26, true));
        Pattern patternCompile28 = Pattern.compile("^IT\\d{2}[A-Z]\\d{10}[0-9A-Z]{12}$");
        s.h(patternCompile28, "compile(...)");
        map.put("IT", new b(patternCompile28, 27, true));
        Pattern patternCompile29 = Pattern.compile("^KW\\d{2}[A-Z]{4}22!$");
        s.h(patternCompile29, "compile(...)");
        map.put("KW", new b(patternCompile29, 30, z12, i12, defaultConstructorMarker2));
        Pattern patternCompile30 = Pattern.compile("^[A-Z]{2}\\d{5}[0-9A-Z]{13}$");
        s.h(patternCompile30, "compile(...)");
        map.put("KZ", new b(patternCompile30, 20, false, 4, null));
        Pattern patternCompile31 = Pattern.compile("^LB\\d{6}[0-9A-Z]{20}$");
        s.h(patternCompile31, "compile(...)");
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        map.put("LB", new b(patternCompile31, 28, false, 4, defaultConstructorMarker3));
        Pattern patternCompile32 = Pattern.compile("^LI\\d{7}[0-9A-Z]{12}$");
        s.h(patternCompile32, "compile(...)");
        map.put(i.f21761v, new b(patternCompile32, 21, true));
        Pattern patternCompile33 = Pattern.compile("^LT\\d{18}$");
        s.h(patternCompile33, "compile(...)");
        map.put("LT", new b(patternCompile33, 20, true));
        Pattern patternCompile34 = Pattern.compile("^LU\\d{5}[0-9A-Z]{13}$");
        s.h(patternCompile34, "compile(...)");
        map.put("LU", new b(patternCompile34, 20, true));
        Pattern patternCompile35 = Pattern.compile("^LV\\d{2}[A-Z]{4}[0-9A-Z]{13}$");
        s.h(patternCompile35, "compile(...)");
        map.put("LV", new b(patternCompile35, 21, true));
        Pattern patternCompile36 = Pattern.compile("^MC\\d{12}[0-9A-Z]{11}\\d{2}$");
        s.h(patternCompile36, "compile(...)");
        map.put("MC", new b(patternCompile36, 27, true));
        Pattern patternCompile37 = Pattern.compile("^ME\\d{20}$");
        s.h(patternCompile37, "compile(...)");
        map.put("ME", new b(patternCompile37, 22, false, 4, null));
        Pattern patternCompile38 = Pattern.compile("^MK\\d{5}[0-9A-Z]{10}\\d{2}$");
        s.h(patternCompile38, "compile(...)");
        map.put("MK", new b(patternCompile38, 19, false, 4, null));
        Pattern patternCompile39 = Pattern.compile("^MR13\\d{23}$");
        s.h(patternCompile39, "compile(...)");
        map.put("MR", new b(patternCompile39, 27, false, 4, defaultConstructorMarker3));
        Pattern patternCompile40 = Pattern.compile("^MT\\d{2}[A-Z]{4}\\d{5}[0-9A-Z]{18}$");
        s.h(patternCompile40, "compile(...)");
        map.put("MT", new b(patternCompile40, 31, true));
        Pattern patternCompile41 = Pattern.compile("^MU\\d{2}[A-Z]{4}\\d{19}[A-Z]{3}$");
        s.h(patternCompile41, "compile(...)");
        DefaultConstructorMarker defaultConstructorMarker4 = null;
        map.put("MU", new b(patternCompile41, 30, false, 4, defaultConstructorMarker4));
        Pattern patternCompile42 = Pattern.compile("^NL\\d{2}[A-Z]{4}\\d{10}$");
        s.h(patternCompile42, "compile(...)");
        map.put("NL", new b(patternCompile42, 18, true));
        Pattern patternCompile43 = Pattern.compile("^NO\\d{13}$");
        s.h(patternCompile43, "compile(...)");
        map.put("NO", new b(patternCompile43, 15, true));
        Pattern patternCompile44 = Pattern.compile("^PL\\d{10}[0-9A-Z]{16}$");
        s.h(patternCompile44, "compile(...)");
        map.put("PL", new b(patternCompile44, 28, true));
        Pattern patternCompile45 = Pattern.compile("^PT\\d{23}$");
        s.h(patternCompile45, "compile(...)");
        map.put("PT", new b(patternCompile45, 25, true));
        Pattern patternCompile46 = Pattern.compile("^RO\\d{2}[A-Z]{4}[0-9A-Z]{16}$");
        s.h(patternCompile46, "compile(...)");
        map.put("RO", new b(patternCompile46, 24, true));
        Pattern patternCompile47 = Pattern.compile("^RS\\d{20}$");
        s.h(patternCompile47, "compile(...)");
        map.put("RS", new b(patternCompile47, 22, false, 4, null));
        Pattern patternCompile48 = Pattern.compile("^SA\\d{4}[0-9A-Z]{18}$");
        s.h(patternCompile48, "compile(...)");
        map.put("SA", new b(patternCompile48, 24, false, 4, defaultConstructorMarker4));
        Pattern patternCompile49 = Pattern.compile("^SE\\d{22}$");
        s.h(patternCompile49, "compile(...)");
        map.put("SE", new b(patternCompile49, 24, true));
        Pattern patternCompile50 = Pattern.compile("^SI\\d{17}$");
        s.h(patternCompile50, "compile(...)");
        map.put("SI", new b(patternCompile50, 19, true));
        Pattern patternCompile51 = Pattern.compile("^SK\\d{22}$");
        s.h(patternCompile51, "compile(...)");
        map.put("SK", new b(patternCompile51, 24, true));
        Pattern patternCompile52 = Pattern.compile("^SM\\d{2}[A-Z]\\d{10}[0-9A-Z]{12}$");
        s.h(patternCompile52, "compile(...)");
        map.put("SM", new b(patternCompile52, 27, true));
        Pattern patternCompile53 = Pattern.compile("^TN59\\d{20}$");
        s.h(patternCompile53, "compile(...)");
        map.put("TN", new b(patternCompile53, 24, false, 4, null));
        Pattern patternCompile54 = Pattern.compile("^TR\\d{7}[0-9A-Z]{17}$");
        s.h(patternCompile54, "compile(...)");
        map.put(i.f21765z, new b(patternCompile54, 26, false, 4, null));
        Map<String, b> mapUnmodifiableMap = Collections.unmodifiableMap(map);
        s.h(mapUnmodifiableMap, "unmodifiableMap(...)");
        f65934f = mapUnmodifiableMap;
    }

    public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private a(String str) {
        this.value = str;
        String strSubstring = str.substring(0, 2);
        s.h(strSubstring, "substring(...)");
        this.countryCode = strSubstring;
        String strSubstring2 = str.substring(2, 4);
        s.h(strSubstring2, "substring(...)");
        this.checkDigits = strSubstring2;
        String strSubstring3 = str.substring(4);
        s.h(strSubstring3, "substring(...)");
        this.bban = strSubstring3;
    }

    /* JADX INFO: compiled from: Iban.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u000e\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, d2 = {"Lrk/a$b;", "", "Ljava/util/regex/Pattern;", "pattern", "", "length", "", "isSepa", "<init>", "(Ljava/util/regex/Pattern;IZ)V", "", "normalizedIban", "b", "(Ljava/lang/String;)Z", "a", "Ljava/util/regex/Pattern;", "I", "()I", "c", "Z", "()Z", "sepa_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Pattern pattern;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int length;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean isSepa;

        public b(Pattern pattern, int i11, boolean z11) {
            s.i(pattern, "pattern");
            this.pattern = pattern;
            this.length = i11;
            this.isSepa = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getLength() {
            return this.length;
        }

        public final boolean b(String normalizedIban) {
            s.i(normalizedIban, "normalizedIban");
            return this.length == normalizedIban.length() && this.pattern.matcher(normalizedIban).matches();
        }

        public /* synthetic */ b(Pattern pattern, int i11, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(pattern, i11, (i12 & 4) != 0 ? false : z11);
        }
    }
}
