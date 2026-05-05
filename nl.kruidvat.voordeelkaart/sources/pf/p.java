package pf;

import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u001c\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u001c\u0010\u0016\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0018\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012¨\u0006\u0019"}, d2 = {"Lpf/p;", "", "<init>", "()V", "", "phoneNumber", "", "c", "(Ljava/lang/String;)Z", "emailAddress", "b", "clientKey", "Lcom/adyen/checkout/core/Environment;", "environment", "a", "(Ljava/lang/String;Lcom/adyen/checkout/core/Environment;)Z", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "EMAIL_PATTERN", "PHONE_PATTERN", "d", "TEST_CLIENT_KEY_PATTERN", "e", "LIVE_CLIENT_KEY_PATTERN", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f61449a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^(([a-z0-9!#$%&'*+\\-/=?^_`{|}~]+(\\.[a-z0-9!#$%&'*+\\-/=?^_`{|}~]+)*)|(\".+\"))@((\\[((25[0-5]|(2[0-4]|1\\d|[1-9]|)\\d)\\.?\\b){4}])|((?!-)[a-z0-9-]{1,63}(?<!-)(\\.[a-z0-9-]{1,63}(?<!-))*\\.[a-z]{2,}))$", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\D*(\\d\\D*){9,14}$");

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final Pattern TEST_CLIENT_KEY_PATTERN = Pattern.compile("test_([a-zA-Z0-9]){32}");

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final Pattern LIVE_CLIENT_KEY_PATTERN = Pattern.compile("live_([a-zA-Z0-9]){32}");

    private p() {
    }

    public final boolean a(String clientKey, Environment environment) {
        s.i(clientKey, "clientKey");
        s.i(environment, "environment");
        if (s.e(environment, Environment.f13461d)) {
            return TEST_CLIENT_KEY_PATTERN.matcher(clientKey).matches();
        }
        if (s.e(environment, Environment.f13466i) ? true : s.e(environment, Environment.f13464g) ? true : s.e(environment, Environment.f13462e) ? true : s.e(environment, Environment.f13465h) ? true : s.e(environment, Environment.f13463f)) {
            return LIVE_CLIENT_KEY_PATTERN.matcher(clientKey).matches();
        }
        return false;
    }

    public final boolean b(String emailAddress) {
        s.i(emailAddress, "emailAddress");
        return EMAIL_PATTERN.matcher(emailAddress).matches();
    }

    public final boolean c(String phoneNumber) {
        s.i(phoneNumber, "phoneNumber");
        return PHONE_PATTERN.matcher(phoneNumber).matches();
    }
}
