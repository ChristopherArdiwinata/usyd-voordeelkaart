package rl;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.z;
import of.FieldState;
import of.t;
import x60.r;

/* JADX INFO: compiled from: SocialSecurityNumberUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0019\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00118\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u000e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lrl/l;", "", "<init>", "()V", "", "socialSecurityNumber", "Lof/l;", "c", "(Ljava/lang/String;)Lof/l;", "inputString", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "b", "Ljava/util/regex/Pattern;", "CPF_PATTERN", "", "", "Ljava/util/List;", "CPF_MASK_GROUPING", "", "d", "CPF_MASK_SEPARATORS", "e", "CNPJ_PATTERN", "f", "CNPJ_MASK_GROUPING", "g", "()Ljava/util/List;", "CNPJ_MASK_SEPARATORS", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f66002a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Pattern CPF_PATTERN = Pattern.compile("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}");

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final List<Integer> CPF_MASK_GROUPING = u.q(3, 3, 3, 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final List<Character> CPF_MASK_SEPARATORS;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final Pattern CNPJ_PATTERN;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final List<Integer> CNPJ_MASK_GROUPING;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final List<Character> CNPJ_MASK_SEPARATORS;

    static {
        Character chValueOf = Character.valueOf(com.modiface.mfecommon.utils.h.f20778d);
        CPF_MASK_SEPARATORS = u.q(chValueOf, chValueOf, '-');
        CNPJ_PATTERN = Pattern.compile("\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2}");
        CNPJ_MASK_GROUPING = u.q(2, 3, 3, 4, 2);
        CNPJ_MASK_SEPARATORS = u.q(chValueOf, chValueOf, '/', '-');
    }

    private l() {
    }

    public final String a(String inputString) throws IOException {
        s.i(inputString, "inputString");
        StringBuilder sb2 = new StringBuilder();
        int length = inputString.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = inputString.charAt(i12);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        s.h(string, "toString(...)");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb3 = new StringBuilder();
        l30.s sVarA = string.length() <= 11 ? z.a(CPF_MASK_GROUPING, CPF_MASK_SEPARATORS) : z.a(CNPJ_MASK_GROUPING, CNPJ_MASK_SEPARATORS);
        List list = (List) sVarA.a();
        List list2 = (List) sVarA.b();
        int size = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                break;
            }
            if (string.length() < ((Number) list.get(i13)).intValue()) {
                if (string.length() > 0) {
                    arrayList.add(string);
                    break;
                }
            } else {
                arrayList.add(r.r1(string, ((Number) list.get(i13)).intValue()));
                string = string.substring(((Number) list.get(i13)).intValue());
                s.h(string, "substring(...)");
            }
            i13++;
        }
        for (Object obj : arrayList) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            sb3.append((String) obj);
            if (i11 != u.p(arrayList)) {
                sb3.append(((Character) list2.get(i11)).charValue());
            }
            i11 = i14;
        }
        String string2 = sb3.toString();
        s.h(string2, "toString(...)");
        return string2;
    }

    public final List<Character> b() {
        return CNPJ_MASK_SEPARATORS;
    }

    public final FieldState<String> c(String socialSecurityNumber) throws IOException {
        s.i(socialSecurityNumber, "socialSecurityNumber");
        StringBuilder sb2 = new StringBuilder();
        int length = socialSecurityNumber.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = socialSecurityNumber.charAt(i11);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        s.h(string, "toString(...)");
        int length2 = string.length();
        t invalid = (length2 == 11 && CPF_PATTERN.matcher(socialSecurityNumber).matches()) ? t.b.f58004a : (length2 == 14 && CNPJ_PATTERN.matcher(socialSecurityNumber).matches()) ? t.b.f58004a : new t.Invalid(kl.h.f44851e, false, 2, null);
        StringBuilder sb3 = new StringBuilder();
        int length3 = socialSecurityNumber.length();
        for (int i12 = 0; i12 < length3; i12++) {
            char cCharAt2 = socialSecurityNumber.charAt(i12);
            if (Character.isDigit(cCharAt2)) {
                sb3.append(cCharAt2);
            }
        }
        String string2 = sb3.toString();
        s.h(string2, "toString(...)");
        return new FieldState<>(string2, invalid);
    }
}
