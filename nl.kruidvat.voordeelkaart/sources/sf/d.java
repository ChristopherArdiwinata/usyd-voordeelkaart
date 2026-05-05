package sf;

import com.adyen.threeds2.R;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.o;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CardType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b*\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2¨\u00063"}, d2 = {"Lsf/d;", "", "", "txVariant", "Ljava/util/regex/Pattern;", "pattern", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/regex/Pattern;)V", "cardNumber", "", "c", "(Ljava/lang/String;)Z", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/regex/Pattern;", "Companion", "a", "AMERICAN_EXPRESS", "ARGENCARD", "BCMC", "BIJENKORF_CARD", "CABAL", "CARTEBANCAIRE", "CODENSA", "CUP", "DANKORT", "DINERS", "DISCOVER", "ELO", "FORBRUGSFORENINGEN", "VISAALPHABANKBONUS", "MCALPHABANKBONUS", "HIPER", "HIPERCARD", "JCB", "OASIS", "KARENMILLER", "WAREHOUSE", "LASER", "MAESTRO", "MAESTRO_UK", "MASTERCARD", "MIR", "NARANJA", "SHOPPING", "SOLO", "TROY", "UATP", "VISA", "VISADANKORT", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d AMERICAN_EXPRESS;
    public static final d ARGENCARD;
    public static final d BCMC;
    public static final d BIJENKORF_CARD;
    public static final d CABAL;
    public static final d CARTEBANCAIRE;
    public static final d CODENSA;
    public static final d CUP;
    public static final d DANKORT;
    public static final d DINERS;
    public static final d DISCOVER;
    public static final d ELO;
    public static final d FORBRUGSFORENINGEN;
    public static final d HIPER;
    public static final d HIPERCARD;
    public static final d JCB;
    public static final d KARENMILLER;
    public static final d LASER;
    public static final d MAESTRO;
    public static final d MAESTRO_UK;
    public static final d MASTERCARD;
    public static final d MCALPHABANKBONUS;
    public static final d MIR;
    public static final d NARANJA;
    public static final d OASIS;
    public static final d SHOPPING;
    public static final d SOLO;
    public static final d TROY;
    public static final d UATP;
    public static final d VISA;
    public static final d VISAALPHABANKBONUS;
    public static final d VISADANKORT;
    public static final d WAREHOUSE;
    private final Pattern pattern;
    private final String txVariant;

    static {
        Pattern patternCompile = Pattern.compile("^3[47][0-9]{0,13}$");
        s.h(patternCompile, "compile(...)");
        AMERICAN_EXPRESS = new d("AMERICAN_EXPRESS", 0, "amex", patternCompile);
        Pattern patternCompile2 = Pattern.compile("^(50)(1)\\d*$");
        s.h(patternCompile2, "compile(...)");
        ARGENCARD = new d("ARGENCARD", 1, "argencard", patternCompile2);
        Pattern patternCompile3 = Pattern.compile("^((6703)[0-9]{0,15}|(479658|606005)[0-9]{0,13})$");
        s.h(patternCompile3, "compile(...)");
        BCMC = new d("BCMC", 2, "bcmc", patternCompile3);
        Pattern patternCompile4 = Pattern.compile("^(5100081)[0-9]{0,9}$");
        s.h(patternCompile4, "compile(...)");
        BIJENKORF_CARD = new d("BIJENKORF_CARD", 3, "bijcard", patternCompile4);
        Pattern patternCompile5 = Pattern.compile("^(58|6[03])([03469])\\d*$");
        s.h(patternCompile5, "compile(...)");
        CABAL = new d("CABAL", 4, "cabal", patternCompile5);
        Pattern patternCompile6 = Pattern.compile("^[4-6][0-9]{0,15}$");
        s.h(patternCompile6, "compile(...)");
        CARTEBANCAIRE = new d("CARTEBANCAIRE", 5, "cartebancaire", patternCompile6);
        Pattern patternCompile7 = Pattern.compile("^(590712)[0-9]{0,10}$");
        s.h(patternCompile7, "compile(...)");
        CODENSA = new d("CODENSA", 6, "codensa", patternCompile7);
        Pattern patternCompile8 = Pattern.compile("^(62|81)[0-9]{0,17}$");
        s.h(patternCompile8, "compile(...)");
        CUP = new d("CUP", 7, "cup", patternCompile8);
        Pattern patternCompile9 = Pattern.compile("^(5019)[0-9]{0,12}$");
        s.h(patternCompile9, "compile(...)");
        DANKORT = new d("DANKORT", 8, "dankort", patternCompile9);
        Pattern patternCompile10 = Pattern.compile("^(36)[0-9]{0,12}$");
        s.h(patternCompile10, "compile(...)");
        DINERS = new d("DINERS", 9, "diners", patternCompile10);
        Pattern patternCompile11 = Pattern.compile("^(6011[0-9]{0,12}|(644|645|646|647|648|649)[0-9]{0,13}|65[0-9]{0,14})$");
        s.h(patternCompile11, "compile(...)");
        DISCOVER = new d("DISCOVER", 10, "discover", patternCompile11);
        Pattern patternCompile12 = Pattern.compile("^((((506699)|(506770)|(506771)|(506772)|(506773)|(506774)|(506775)|(506776)|(506777)|(506778)|(401178)|(438935)|(451416)|(457631)|(457632)|(504175)|(627780)|(636368)|(636297))[0-9]{0,10})|((50676)|(50675)|(50674)|(50673)|(50672)|(50671)|(50670))[0-9]{0,11})$");
        s.h(patternCompile12, "compile(...)");
        ELO = new d("ELO", 11, "elo", patternCompile12);
        Pattern patternCompile13 = Pattern.compile("^(60)(0)\\d*$");
        s.h(patternCompile13, "compile(...)");
        FORBRUGSFORENINGEN = new d("FORBRUGSFORENINGEN", 12, "forbrugsforeningen", patternCompile13);
        Pattern patternCompile14 = Pattern.compile("^(450903)[0-9]{0,10}$");
        s.h(patternCompile14, "compile(...)");
        VISAALPHABANKBONUS = new d("VISAALPHABANKBONUS", 13, "visaalphabankbonus", patternCompile14);
        Pattern patternCompile15 = Pattern.compile("^(510099)[0-9]{0,10}$");
        s.h(patternCompile15, "compile(...)");
        MCALPHABANKBONUS = new d("MCALPHABANKBONUS", 14, "mcalphabankbonus", patternCompile15);
        Pattern patternCompile16 = Pattern.compile("^(637095|637599|637609|637612)[0-9]{0,10}$");
        s.h(patternCompile16, "compile(...)");
        HIPER = new d("HIPER", 15, "hiper", patternCompile16);
        Pattern patternCompile17 = Pattern.compile("^(606282)[0-9]{0,10}$");
        s.h(patternCompile17, "compile(...)");
        HIPERCARD = new d("HIPERCARD", 16, "hipercard", patternCompile17);
        Pattern patternCompile18 = Pattern.compile("^(352[8,9]{1}[0-9]{0,15}|35[4-8]{1}[0-9]{0,16})$");
        s.h(patternCompile18, "compile(...)");
        JCB = new d("JCB", 17, "jcb", patternCompile18);
        Pattern patternCompile19 = Pattern.compile("^(982616)[0-9]{0,10}$");
        s.h(patternCompile19, "compile(...)");
        OASIS = new d("OASIS", 18, "oasis", patternCompile19);
        Pattern patternCompile20 = Pattern.compile("^(98261465)[0-9]{0,8}$");
        s.h(patternCompile20, "compile(...)");
        KARENMILLER = new d("KARENMILLER", 19, "karenmillen", patternCompile20);
        Pattern patternCompile21 = Pattern.compile("^(982633)[0-9]{0,10}$");
        s.h(patternCompile21, "compile(...)");
        WAREHOUSE = new d("WAREHOUSE", 20, "warehouse", patternCompile21);
        Pattern patternCompile22 = Pattern.compile("^(6304|6706|6709|6771)[0-9]{0,15}$");
        s.h(patternCompile22, "compile(...)");
        LASER = new d("LASER", 21, "laser", patternCompile22);
        Pattern patternCompile23 = Pattern.compile("^(5[0|6-8][0-9]{0,17}|6[0-9]{0,18})$");
        s.h(patternCompile23, "compile(...)");
        MAESTRO = new d("MAESTRO", 22, "maestro", patternCompile23);
        Pattern patternCompile24 = Pattern.compile("^(6759)[0-9]{0,15}$");
        s.h(patternCompile24, "compile(...)");
        MAESTRO_UK = new d("MAESTRO_UK", 23, "maestrouk", patternCompile24);
        Pattern patternCompile25 = Pattern.compile("^(5[1-5][0-9]{0,14}|2[2-7][0-9]{0,14})$");
        s.h(patternCompile25, "compile(...)");
        MASTERCARD = new d("MASTERCARD", 24, "mc", patternCompile25);
        Pattern patternCompile26 = Pattern.compile("^(220)[0-9]{0,16}$");
        s.h(patternCompile26, "compile(...)");
        MIR = new d("MIR", 25, "mir", patternCompile26);
        Pattern patternCompile27 = Pattern.compile("^(37|40|5[28])([279])\\d*$");
        s.h(patternCompile27, "compile(...)");
        NARANJA = new d("NARANJA", 26, "naranja", patternCompile27);
        Pattern patternCompile28 = Pattern.compile("^(27|58|60)([39])\\d*$");
        s.h(patternCompile28, "compile(...)");
        SHOPPING = new d("SHOPPING", 27, "shopping", patternCompile28);
        Pattern patternCompile29 = Pattern.compile("^(6767)[0-9]{0,15}$");
        s.h(patternCompile29, "compile(...)");
        SOLO = new d("SOLO", 28, "solo", patternCompile29);
        Pattern patternCompile30 = Pattern.compile("^(97)(9)\\d*$");
        s.h(patternCompile30, "compile(...)");
        TROY = new d("TROY", 29, "troy", patternCompile30);
        Pattern patternCompile31 = Pattern.compile("^1[0-9]{0,14}$");
        s.h(patternCompile31, "compile(...)");
        UATP = new d("UATP", 30, "uatp", patternCompile31);
        Pattern patternCompile32 = Pattern.compile("^4[0-9]{0,18}$");
        s.h(patternCompile32, "compile(...)");
        VISA = new d("VISA", 31, "visa", patternCompile32);
        Pattern patternCompile33 = Pattern.compile("^(4571)[0-9]{0,12}$");
        s.h(patternCompile33, "compile(...)");
        VISADANKORT = new d("VISADANKORT", 32, "visadankort", patternCompile33);
        d[] dVarArrA = a();
        $VALUES = dVarArrA;
        $ENTRIES = r30.b.a(dVarArrA);
        INSTANCE = new Companion(null);
    }

    private d(String str, int i11, String str2, Pattern pattern) {
        this.txVariant = str2;
        this.pattern = pattern;
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{AMERICAN_EXPRESS, ARGENCARD, BCMC, BIJENKORF_CARD, CABAL, CARTEBANCAIRE, CODENSA, CUP, DANKORT, DINERS, DISCOVER, ELO, FORBRUGSFORENINGEN, VISAALPHABANKBONUS, MCALPHABANKBONUS, HIPER, HIPERCARD, JCB, OASIS, KARENMILLER, WAREHOUSE, LASER, MAESTRO, MAESTRO_UK, MASTERCARD, MIR, NARANJA, SHOPPING, SOLO, TROY, UATP, VISA, VISADANKORT};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTxVariant() {
        return this.txVariant;
    }

    public final boolean c(String cardNumber) {
        s.i(cardNumber, "cardNumber");
        Matcher matcher = this.pattern.matcher(new o("\\s").k(cardNumber, ""));
        return matcher.matches() || matcher.hitEnd();
    }
}
