package kotlin;

import android.os.Bundle;
import ba.b;
import ba.i;
import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e9.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u0004\u0018\u00010\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Le9/q2;", "Le9/y1;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "l", "(Ljava/lang/String;)Ljava/lang/String;", "n", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1869q2 extends AbstractC1895y1<String> {
    public C1869q2() {
        super(true);
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: b */
    public String getName() {
        return "string";
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public String a(Bundle bundle, String key) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        Bundle bundleA = b.a(bundle);
        if (!b.b(bundleA, key) || b.y(bundleA, key)) {
            return null;
        }
        return b.t(bundleA, key);
    }

    @Override // kotlin.AbstractC1895y1
    public String l(String value) {
        s.i(value, "value");
        if (s.e(value, Address.ADDRESS_NULL_PLACEHOLDER)) {
            return null;
        }
        return value;
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String key, String value) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        Bundle bundleA = i.a(bundle);
        if (value != null) {
            i.r(bundleA, key, value);
        } else {
            i.m(bundleA, key);
        }
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public String i(String value) {
        String strC;
        return (value == null || (strC = C1809b2.c(C1809b2.f25062a, value, null, 2, null)) == null) ? Address.ADDRESS_NULL_PLACEHOLDER : strC;
    }
}
