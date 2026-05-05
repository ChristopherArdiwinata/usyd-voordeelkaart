package bk;

import com.adyen.threeds2.R;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PayToValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bR\u001c\u0010\u0014\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u001c\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u001c\u0010\u0016\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u001c\u0010\u0017\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u001c\u0010\u0019\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013¨\u0006\u001a"}, d2 = {"Lbk/a;", "", "<init>", "()V", "", "phoneNumber", "", "e", "(Ljava/lang/String;)Z", "abnNumber", "a", "organizationId", "d", "bsbStateBranch", "c", "bsbAccountNumber", "b", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "PHONE_NUMBER_PATTERN", "ABN_NUMBER_PATTERN", "ORGANIZATION_ID_PATTERN", "BSB_STATE_BRANCH_PATTERN", "f", "BSB_ACCOUNT_NUMBER_PATTERN", "payto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10555a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Pattern PHONE_NUMBER_PATTERN = Pattern.compile("^[0-9]{1,30}$");

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Pattern ABN_NUMBER_PATTERN = Pattern.compile("^((\\d{9})|(\\d{11}))$");

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final Pattern ORGANIZATION_ID_PATTERN = Pattern.compile("^[!-@\\[-~][ -@\\[-~]{0,254}[!-@\\[-~]$");

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final Pattern BSB_STATE_BRANCH_PATTERN = Pattern.compile("^\\d{6}$");

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final Pattern BSB_ACCOUNT_NUMBER_PATTERN = Pattern.compile("^[ -~]{1,28}$");

    private a() {
    }

    public final boolean a(String abnNumber) {
        s.i(abnNumber, "abnNumber");
        return ABN_NUMBER_PATTERN.matcher(abnNumber).matches();
    }

    public final boolean b(String bsbAccountNumber) {
        s.i(bsbAccountNumber, "bsbAccountNumber");
        return BSB_ACCOUNT_NUMBER_PATTERN.matcher(bsbAccountNumber).matches();
    }

    public final boolean c(String bsbStateBranch) {
        s.i(bsbStateBranch, "bsbStateBranch");
        return BSB_STATE_BRANCH_PATTERN.matcher(bsbStateBranch).matches();
    }

    public final boolean d(String organizationId) {
        s.i(organizationId, "organizationId");
        return ORGANIZATION_ID_PATTERN.matcher(organizationId).matches();
    }

    public final boolean e(String phoneNumber) {
        s.i(phoneNumber, "phoneNumber");
        return PHONE_NUMBER_PATTERN.matcher(phoneNumber).matches();
    }
}
