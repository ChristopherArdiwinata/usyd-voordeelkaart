package kotlin;

import android.os.Bundle;
import ba.b;
import ba.i;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.a;
import x60.r;

/* JADX INFO: renamed from: e9.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000e\u001a\u00020\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Le9/o;", "Le9/y1;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;I)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "l", "(Ljava/lang/String;)Ljava/lang/Integer;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1858o extends AbstractC1895y1<Integer> {
    public C1858o() {
        super(false);
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: b */
    public String getName() {
        return "integer";
    }

    @Override // kotlin.AbstractC1895y1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Integer num) {
        m(bundle, str, num.intValue());
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer a(Bundle bundle, String key) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        return Integer.valueOf(b.l(b.a(bundle), key));
    }

    @Override // kotlin.AbstractC1895y1
    public Integer l(String value) {
        int i11;
        s.i(value, "value");
        if (r.V(value, "0x", false, 2, null)) {
            String strSubstring = value.substring(2);
            s.h(strSubstring, "substring(...)");
            i11 = Integer.parseInt(strSubstring, a.a(16));
        } else {
            i11 = Integer.parseInt(value);
        }
        return Integer.valueOf(i11);
    }

    public void m(Bundle bundle, String key, int value) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        i.i(i.a(bundle), key, value);
    }
}
