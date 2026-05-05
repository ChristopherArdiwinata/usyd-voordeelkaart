package ba;

import android.os.Bundle;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SavedStateWriter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0001\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u000b\"\b\b\u0000\u0010\u001d*\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\"¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\"¢\u0006\u0004\b%\u0010$J-\u0010&\u001a\u00020\u000b\"\b\b\u0000\u0010\u001d*\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\"¢\u0006\u0004\b&\u0010$J\u001d\u0010(\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020*¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u000200¢\u0006\u0004\b1\u00102J\u001d\u00104\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u000203¢\u0006\u0004\b4\u00105J#\u00107\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000706¢\u0006\u0004\b7\u00108J!\u00109\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\u000b2\n\u0010;\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b>\u0010\u001b\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006?"}, d2 = {"Lba/i;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "source", "a", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "", "key", "", "value", "Ll30/j0;", "c", "(Landroid/os/Bundle;Ljava/lang/String;Z)V", "", "e", "(Landroid/os/Bundle;Ljava/lang/String;D)V", "", "g", "(Landroid/os/Bundle;Ljava/lang/String;F)V", "", "i", "(Landroid/os/Bundle;Ljava/lang/String;I)V", "", "k", "(Landroid/os/Bundle;Ljava/lang/String;J)V", "m", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Landroid/os/Parcelable;", "T", "n", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Parcelable;)V", "r", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "", "q", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "t", "o", "", "d", "(Landroid/os/Bundle;Ljava/lang/String;[Z)V", "", "f", "(Landroid/os/Bundle;Ljava/lang/String;[D)V", "", "h", "(Landroid/os/Bundle;Ljava/lang/String;[F)V", "", "j", "(Landroid/os/Bundle;Ljava/lang/String;[I)V", "", "l", "(Landroid/os/Bundle;Ljava/lang/String;[J)V", "", "s", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V", "p", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V", "from", "b", "(Landroid/os/Bundle;Landroid/os/Bundle;)V", "u", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class i {
    public static Bundle a(Bundle source) {
        s.i(source, "source");
        return source;
    }

    public static final void b(Bundle bundle, Bundle from) {
        s.i(from, "from");
        bundle.putAll(from);
    }

    public static final void c(Bundle bundle, String key, boolean z11) {
        s.i(key, "key");
        bundle.putBoolean(key, z11);
    }

    public static final void d(Bundle bundle, String key, boolean[] value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putBooleanArray(key, value);
    }

    public static final void e(Bundle bundle, String key, double d11) {
        s.i(key, "key");
        bundle.putDouble(key, d11);
    }

    public static final void f(Bundle bundle, String key, double[] value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putDoubleArray(key, value);
    }

    public static final void g(Bundle bundle, String key, float f11) {
        s.i(key, "key");
        bundle.putFloat(key, f11);
    }

    public static final void h(Bundle bundle, String key, float[] value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putFloatArray(key, value);
    }

    public static final void i(Bundle bundle, String key, int i11) {
        s.i(key, "key");
        bundle.putInt(key, i11);
    }

    public static final void j(Bundle bundle, String key, int[] value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putIntArray(key, value);
    }

    public static final void k(Bundle bundle, String key, long j11) {
        s.i(key, "key");
        bundle.putLong(key, j11);
    }

    public static final void l(Bundle bundle, String key, long[] value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putLongArray(key, value);
    }

    public static final void m(Bundle bundle, String key) {
        s.i(key, "key");
        bundle.putString(key, null);
    }

    public static final <T extends Parcelable> void n(Bundle bundle, String key, T value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putParcelable(key, value);
    }

    public static final <T extends Parcelable> void o(Bundle bundle, String key, List<? extends T> value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putParcelableArrayList(key, j.a(value));
    }

    public static final void p(Bundle bundle, String key, Bundle value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putBundle(key, value);
    }

    public static final void q(Bundle bundle, String key, List<Bundle> value) {
        s.i(key, "key");
        s.i(value, "value");
        o(bundle, key, value);
    }

    public static final void r(Bundle bundle, String key, String value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putString(key, value);
    }

    public static final void s(Bundle bundle, String key, String[] value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putStringArray(key, value);
    }

    public static final void t(Bundle bundle, String key, List<String> value) {
        s.i(key, "key");
        s.i(value, "value");
        bundle.putStringArrayList(key, j.a(value));
    }

    public static final void u(Bundle bundle, String key) {
        s.i(key, "key");
        bundle.remove(key);
    }
}
