package wf;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;
import yf.ExpiryDate;

/* JADX INFO: compiled from: ExpiryDateExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"", "expiryMonth", "expiryYear", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lyf/a;", "Lyf/a;", "EMPTY_DATE", "b", "INVALID_DATE", "checkout-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExpiryDate f84117a = new ExpiryDate(0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExpiryDate f84118b = new ExpiryDate(-1, -1);

    public static final String a(String expiryMonth, String expiryYear) {
        s.i(expiryMonth, "expiryMonth");
        s.i(expiryYear, "expiryYear");
        return r.z0(expiryMonth, 2, '0') + "/" + r.z0(r.s1(expiryYear, 2), 2, '0');
    }
}
