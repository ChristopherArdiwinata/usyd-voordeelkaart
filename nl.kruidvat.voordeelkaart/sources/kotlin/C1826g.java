package kotlin;

import android.os.Bundle;
import ba.b;
import ba.i;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e9.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Le9/g;", "Le9/y1;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;Z)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", "l", "(Ljava/lang/String;)Ljava/lang/Boolean;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1826g extends AbstractC1895y1<Boolean> {
    public C1826g() {
        super(false);
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: b */
    public String getName() {
        return "boolean";
    }

    @Override // kotlin.AbstractC1895y1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Boolean bool) {
        m(bundle, str, bool.booleanValue());
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Boolean a(Bundle bundle, String key) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        Bundle bundleA = b.a(bundle);
        if (!b.b(bundleA, key) || b.y(bundleA, key)) {
            return null;
        }
        return Boolean.valueOf(b.e(bundleA, key));
    }

    @Override // kotlin.AbstractC1895y1
    public Boolean l(String value) {
        boolean z11;
        s.i(value, "value");
        if (s.e(value, "true")) {
            z11 = true;
        } else {
            if (!s.e(value, "false")) {
                throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
            }
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    public void m(Bundle bundle, String key, boolean value) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        i.c(i.a(bundle), key, value);
    }
}
