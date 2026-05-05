package df;

import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CheckoutCurrency.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0003\b\u0096\u0001\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001¨\u0006\u0098\u0001"}, d2 = {"Ldf/j;", "", "", "fractionDigits", "<init>", "(Ljava/lang/String;II)V", "I", "c", "()I", "Companion", "a", "AED", "ALL", "AMD", "ANG", "AOA", "ARS", "AUD", "AWG", "AZN", "BAM", "BBD", "BDT", "BGN", "BHD", "BMD", "BND", "BOB", "BRL", "BSD", "BWP", "BYN", "BZD", "CAD", "CHF", "CLP", "CNY", "COP", "CRC", "CUP", "CVE", "CZK", "DJF", "DKK", "DOP", "DZD", "EGP", "ETB", "EUR", "FJD", "FKP", "GBP", "GEL", "GHS", "GIP", "GMD", "GNF", "GTQ", "GYD", "HKD", "HNL", "HRK", "HTG", "HUF", "IDR", "ILS", "INR", "IQD", "ISK", "JMD", "JOD", "JPY", "KES", "KGS", "KHR", "KMF", "KRW", "KWD", "KYD", "KZT", "LAK", "LBP", "LKR", "LYD", "MAD", "MDL", "MKD", "MMK", "MNT", "MOP", "MRU", "MUR", "MVR", "MWK", "MXN", "MYR", "MZN", "NAD", "NGN", "NIO", "NOK", "NPR", "NZD", "OMR", "PAB", "PEN", "PGK", "PHP", "PKR", "PLN", "PYG", "QAR", "RON", "RSD", "RUB", "RWF", "SAR", "SBD", "SCR", "SEK", "SGD", "SHP", "SLL", "SLE", "SOS", "SRD", "STN", "SVC", "SZL", "THB", "TND", "TOP", "TRY", "TTD", "TWD", "TZS", "UAH", "UGX", "USD", "UYU", "UZS", "VEF", "VND", "VUV", "WST", "XAF", "XCD", "XOF", "XPF", "YER", "ZAR", "ZMW", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    private static final Map<String, j> CURRENCIES_HASHMAP;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int fractionDigits;
    public static final j AED = new j("AED", 0, 2);
    public static final j ALL = new j("ALL", 1, 2);
    public static final j AMD = new j("AMD", 2, 2);
    public static final j ANG = new j("ANG", 3, 2);
    public static final j AOA = new j("AOA", 4, 2);
    public static final j ARS = new j("ARS", 5, 2);
    public static final j AUD = new j("AUD", 6, 2);
    public static final j AWG = new j("AWG", 7, 2);
    public static final j AZN = new j("AZN", 8, 2);
    public static final j BAM = new j("BAM", 9, 2);
    public static final j BBD = new j("BBD", 10, 2);
    public static final j BDT = new j("BDT", 11, 2);
    public static final j BGN = new j("BGN", 12, 2);
    public static final j BHD = new j("BHD", 13, 3);
    public static final j BMD = new j("BMD", 14, 2);
    public static final j BND = new j("BND", 15, 2);
    public static final j BOB = new j("BOB", 16, 2);
    public static final j BRL = new j("BRL", 17, 2);
    public static final j BSD = new j("BSD", 18, 2);
    public static final j BWP = new j("BWP", 19, 2);
    public static final j BYN = new j("BYN", 20, 2);
    public static final j BZD = new j("BZD", 21, 2);
    public static final j CAD = new j("CAD", 22, 2);
    public static final j CHF = new j("CHF", 23, 2);
    public static final j CLP = new j("CLP", 24, 2);
    public static final j CNY = new j("CNY", 25, 2);
    public static final j COP = new j("COP", 26, 2);
    public static final j CRC = new j("CRC", 27, 2);
    public static final j CUP = new j("CUP", 28, 2);
    public static final j CVE = new j("CVE", 29, 0);
    public static final j CZK = new j("CZK", 30, 2);
    public static final j DJF = new j("DJF", 31, 0);
    public static final j DKK = new j("DKK", 32, 2);
    public static final j DOP = new j("DOP", 33, 2);
    public static final j DZD = new j("DZD", 34, 2);
    public static final j EGP = new j("EGP", 35, 2);
    public static final j ETB = new j("ETB", 36, 2);
    public static final j EUR = new j("EUR", 37, 2);
    public static final j FJD = new j("FJD", 38, 2);
    public static final j FKP = new j("FKP", 39, 2);
    public static final j GBP = new j("GBP", 40, 2);
    public static final j GEL = new j("GEL", 41, 2);
    public static final j GHS = new j("GHS", 42, 2);
    public static final j GIP = new j("GIP", 43, 2);
    public static final j GMD = new j("GMD", 44, 2);
    public static final j GNF = new j("GNF", 45, 0);
    public static final j GTQ = new j("GTQ", 46, 2);
    public static final j GYD = new j("GYD", 47, 2);
    public static final j HKD = new j("HKD", 48, 2);
    public static final j HNL = new j("HNL", 49, 2);
    public static final j HRK = new j("HRK", 50, 2);
    public static final j HTG = new j("HTG", 51, 2);
    public static final j HUF = new j("HUF", 52, 2);
    public static final j IDR = new j("IDR", 53, 0);
    public static final j ILS = new j("ILS", 54, 2);
    public static final j INR = new j("INR", 55, 2);
    public static final j IQD = new j("IQD", 56, 3);
    public static final j ISK = new j("ISK", 57, 2);
    public static final j JMD = new j("JMD", 58, 2);
    public static final j JOD = new j("JOD", 59, 3);
    public static final j JPY = new j("JPY", 60, 0);
    public static final j KES = new j("KES", 61, 2);
    public static final j KGS = new j("KGS", 62, 2);
    public static final j KHR = new j("KHR", 63, 2);
    public static final j KMF = new j("KMF", 64, 0);
    public static final j KRW = new j("KRW", 65, 0);
    public static final j KWD = new j("KWD", 66, 3);
    public static final j KYD = new j("KYD", 67, 2);
    public static final j KZT = new j("KZT", 68, 2);
    public static final j LAK = new j("LAK", 69, 2);
    public static final j LBP = new j("LBP", 70, 2);
    public static final j LKR = new j("LKR", 71, 2);
    public static final j LYD = new j("LYD", 72, 3);
    public static final j MAD = new j("MAD", 73, 2);
    public static final j MDL = new j("MDL", 74, 2);
    public static final j MKD = new j("MKD", 75, 2);
    public static final j MMK = new j("MMK", 76, 2);
    public static final j MNT = new j("MNT", 77, 2);
    public static final j MOP = new j("MOP", 78, 2);
    public static final j MRU = new j("MRU", 79, 2);
    public static final j MUR = new j("MUR", 80, 2);
    public static final j MVR = new j("MVR", 81, 2);
    public static final j MWK = new j("MWK", 82, 2);
    public static final j MXN = new j("MXN", 83, 2);
    public static final j MYR = new j("MYR", 84, 2);
    public static final j MZN = new j("MZN", 85, 2);
    public static final j NAD = new j("NAD", 86, 2);
    public static final j NGN = new j("NGN", 87, 2);
    public static final j NIO = new j("NIO", 88, 2);
    public static final j NOK = new j("NOK", 89, 2);
    public static final j NPR = new j("NPR", 90, 2);
    public static final j NZD = new j("NZD", 91, 2);
    public static final j OMR = new j("OMR", 92, 3);
    public static final j PAB = new j("PAB", 93, 2);
    public static final j PEN = new j("PEN", 94, 2);
    public static final j PGK = new j("PGK", 95, 2);
    public static final j PHP = new j("PHP", 96, 2);
    public static final j PKR = new j("PKR", 97, 2);
    public static final j PLN = new j("PLN", 98, 2);
    public static final j PYG = new j("PYG", 99, 0);
    public static final j QAR = new j("QAR", 100, 2);
    public static final j RON = new j("RON", 101, 2);
    public static final j RSD = new j("RSD", 102, 2);
    public static final j RUB = new j("RUB", 103, 2);
    public static final j RWF = new j("RWF", 104, 0);
    public static final j SAR = new j("SAR", 105, 2);
    public static final j SBD = new j("SBD", 106, 2);
    public static final j SCR = new j("SCR", 107, 2);
    public static final j SEK = new j("SEK", 108, 2);
    public static final j SGD = new j("SGD", 109, 2);
    public static final j SHP = new j("SHP", 110, 2);
    public static final j SLL = new j("SLL", 111, 2);
    public static final j SLE = new j("SLE", R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 2);
    public static final j SOS = new j("SOS", R.styleable.AppCompatTheme_toolbarStyle, 2);
    public static final j SRD = new j("SRD", R.styleable.AppCompatTheme_tooltipForegroundColor, 2);
    public static final j STN = new j("STN", R.styleable.AppCompatTheme_tooltipFrameBackground, 2);
    public static final j SVC = new j("SVC", R.styleable.AppCompatTheme_viewInflaterClass, 2);
    public static final j SZL = new j("SZL", R.styleable.AppCompatTheme_windowActionBar, 2);
    public static final j THB = new j("THB", R.styleable.AppCompatTheme_windowActionBarOverlay, 2);
    public static final j TND = new j("TND", R.styleable.AppCompatTheme_windowActionModeOverlay, 3);
    public static final j TOP = new j("TOP", R.styleable.AppCompatTheme_windowFixedHeightMajor, 2);
    public static final j TRY = new j("TRY", R.styleable.AppCompatTheme_windowFixedHeightMinor, 2);
    public static final j TTD = new j("TTD", R.styleable.AppCompatTheme_windowFixedWidthMajor, 2);
    public static final j TWD = new j("TWD", R.styleable.AppCompatTheme_windowFixedWidthMinor, 2);
    public static final j TZS = new j("TZS", R.styleable.AppCompatTheme_windowMinWidthMajor, 2);
    public static final j UAH = new j("UAH", R.styleable.AppCompatTheme_windowMinWidthMinor, 2);
    public static final j UGX = new j("UGX", R.styleable.AppCompatTheme_windowNoTitle, 0);
    public static final j USD = new j("USD", 127, 2);
    public static final j UYU = new j("UYU", 128, 2);
    public static final j UZS = new j("UZS", 129, 2);
    public static final j VEF = new j("VEF", 130, 2);
    public static final j VND = new j("VND", 131, 0);
    public static final j VUV = new j("VUV", 132, 0);
    public static final j WST = new j("WST", 133, 2);
    public static final j XAF = new j("XAF", 134, 0);
    public static final j XCD = new j("XCD", 135, 2);
    public static final j XOF = new j("XOF", 136, 0);
    public static final j XPF = new j("XPF", 137, 0);
    public static final j YER = new j("YER", 138, 2);
    public static final j ZAR = new j("ZAR", 139, 2);
    public static final j ZMW = new j("ZMW", 140, 2);

    /* JADX INFO: renamed from: df.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CheckoutCurrency.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ldf/j$a;", "", "<init>", "()V", "", "currency", "", "b", "(Ljava/lang/String;)Z", "Ldf/j;", "a", "(Ljava/lang/String;)Ldf/j;", "", "CURRENCIES_HASHMAP", "Ljava/util/Map;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a(String currency) {
            s.i(currency, "currency");
            pf.i.f61442a.a(currency);
            j jVar = (j) j.CURRENCIES_HASHMAP.get(currency);
            if (jVar != null) {
                return jVar;
            }
            throw new CheckoutException("Currency not found.", null, 2, null);
        }

        public final boolean b(String currency) {
            return currency != null && currency.length() > 0 && j.CURRENCIES_HASHMAP.containsKey(currency);
        }

        private Companion() {
        }
    }

    static {
        j[] jVarArrA = a();
        $VALUES = jVarArrA;
        $ENTRIES = r30.b.a(jVarArrA);
        INSTANCE = new Companion(null);
        HashMap map = new HashMap();
        for (j jVar : values()) {
            map.put(jVar.name(), jVar);
        }
        Map<String, j> mapUnmodifiableMap = Collections.unmodifiableMap(map);
        s.h(mapUnmodifiableMap, "let(...)");
        CURRENCIES_HASHMAP = mapUnmodifiableMap;
    }

    private j(String str, int i11, int i12) {
        this.fractionDigits = i12;
    }

    private static final /* synthetic */ j[] a() {
        return new j[]{AED, ALL, AMD, ANG, AOA, ARS, AUD, AWG, AZN, BAM, BBD, BDT, BGN, BHD, BMD, BND, BOB, BRL, BSD, BWP, BYN, BZD, CAD, CHF, CLP, CNY, COP, CRC, CUP, CVE, CZK, DJF, DKK, DOP, DZD, EGP, ETB, EUR, FJD, FKP, GBP, GEL, GHS, GIP, GMD, GNF, GTQ, GYD, HKD, HNL, HRK, HTG, HUF, IDR, ILS, INR, IQD, ISK, JMD, JOD, JPY, KES, KGS, KHR, KMF, KRW, KWD, KYD, KZT, LAK, LBP, LKR, LYD, MAD, MDL, MKD, MMK, MNT, MOP, MRU, MUR, MVR, MWK, MXN, MYR, MZN, NAD, NGN, NIO, NOK, NPR, NZD, OMR, PAB, PEN, PGK, PHP, PKR, PLN, PYG, QAR, RON, RSD, RUB, RWF, SAR, SBD, SCR, SEK, SGD, SHP, SLL, SLE, SOS, SRD, STN, SVC, SZL, THB, TND, TOP, TRY, TTD, TWD, TZS, UAH, UGX, USD, UYU, UZS, VEF, VND, VUV, WST, XAF, XCD, XOF, XPF, YER, ZAR, ZMW};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getFractionDigits() {
        return this.fractionDigits;
    }
}
