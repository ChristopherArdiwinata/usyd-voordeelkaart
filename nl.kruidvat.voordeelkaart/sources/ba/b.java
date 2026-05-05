package ba;

import android.os.Bundle;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SavedStateReader.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0001\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u001c2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001c2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b \u0010\u001eJ3\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\b\b\u0000\u0010\"*\u00020!2\u0006\u0010\b\u001a\u00020\u00072\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020'2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020-2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u0002002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u0002032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b4\u00105J\u001b\u00107\u001a\b\u0012\u0004\u0012\u00020\u0007062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b;\u0010:J\r\u0010<\u001a\u00020\u0014¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\t¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b@\u0010\u000bJ\u0018\u0010A\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\bA\u0010\u000bJ\u0019\u0010C\u001a\u00020\t2\n\u0010B\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0014¢\u0006\u0004\bE\u0010=J\u001b\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010F¢\u0006\u0004\bG\u0010H\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006I"}, d2 = {"Lba/b;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "source", "a", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "", "key", "", "e", "(Landroid/os/Bundle;Ljava/lang/String;)Z", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", "", "h", "(Landroid/os/Bundle;Ljava/lang/String;)D", "", "j", "(Landroid/os/Bundle;Ljava/lang/String;)F", "", "l", "(Landroid/os/Bundle;Ljava/lang/String;)I", "", "n", "(Landroid/os/Bundle;Ljava/lang/String;)J", "t", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "", "r", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "v", "w", "Landroid/os/Parcelable;", "T", "Lg40/d;", "parcelableClass", "p", "(Landroid/os/Bundle;Ljava/lang/String;Lg40/d;)Ljava/util/List;", "", "f", "(Landroid/os/Bundle;Ljava/lang/String;)[Z", "", "i", "(Landroid/os/Bundle;Ljava/lang/String;)[D", "", "k", "(Landroid/os/Bundle;Ljava/lang/String;)[F", "", "m", "(Landroid/os/Bundle;Ljava/lang/String;)[I", "", "o", "(Landroid/os/Bundle;Ljava/lang/String;)[J", "", "u", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/String;", "q", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;", "s", "z", "(Landroid/os/Bundle;)I", "x", "(Landroid/os/Bundle;)Z", "y", "b", "other", "c", "(Landroid/os/Bundle;Landroid/os/Bundle;)Z", "d", "", "A", "(Landroid/os/Bundle;)Ljava/util/Map;", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class b {
    public static final Map<String, Object> A(Bundle bundle) {
        Map mapD = r0.d(bundle.size());
        for (String str : bundle.keySet()) {
            s.f(str);
            mapD.put(str, bundle.get(str));
        }
        return r0.b(mapD);
    }

    public static Bundle a(Bundle source) {
        s.i(source, "source");
        return source;
    }

    public static final boolean b(Bundle bundle, String key) {
        s.i(key, "key");
        return bundle.containsKey(key);
    }

    public static final boolean c(Bundle bundle, Bundle other) {
        s.i(other, "other");
        return e.c(bundle, other);
    }

    public static final int d(Bundle bundle) {
        return e.d(bundle);
    }

    public static final boolean e(Bundle bundle, String key) {
        s.i(key, "key");
        boolean z11 = bundle.getBoolean(key, false);
        if (z11 || !bundle.getBoolean(key, true)) {
            return z11;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final boolean[] f(Bundle bundle, String key) {
        s.i(key, "key");
        boolean[] booleanArray = bundle.getBooleanArray(key);
        if (booleanArray != null) {
            return booleanArray;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final Boolean g(Bundle bundle, String key) {
        s.i(key, "key");
        boolean z11 = bundle.getBoolean(key, false);
        if (z11 || !bundle.getBoolean(key, true)) {
            return Boolean.valueOf(z11);
        }
        return null;
    }

    public static final double h(Bundle bundle, String key) {
        s.i(key, "key");
        double d11 = bundle.getDouble(key, Double.MIN_VALUE);
        if (d11 != Double.MIN_VALUE || bundle.getDouble(key, Double.MAX_VALUE) != Double.MAX_VALUE) {
            return d11;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final double[] i(Bundle bundle, String key) {
        s.i(key, "key");
        double[] doubleArray = bundle.getDoubleArray(key);
        if (doubleArray != null) {
            return doubleArray;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final float j(Bundle bundle, String key) {
        s.i(key, "key");
        float f11 = bundle.getFloat(key, Float.MIN_VALUE);
        if (f11 != Float.MIN_VALUE || bundle.getFloat(key, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return f11;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final float[] k(Bundle bundle, String key) {
        s.i(key, "key");
        float[] floatArray = bundle.getFloatArray(key);
        if (floatArray != null) {
            return floatArray;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final int l(Bundle bundle, String key) {
        s.i(key, "key");
        int i11 = bundle.getInt(key, Integer.MIN_VALUE);
        if (i11 != Integer.MIN_VALUE || bundle.getInt(key, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i11;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final int[] m(Bundle bundle, String key) {
        s.i(key, "key");
        int[] intArray = bundle.getIntArray(key);
        if (intArray != null) {
            return intArray;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final long n(Bundle bundle, String key) {
        s.i(key, "key");
        long j11 = bundle.getLong(key, Long.MIN_VALUE);
        if (j11 != Long.MIN_VALUE || bundle.getLong(key, Long.MAX_VALUE) != Long.MAX_VALUE) {
            return j11;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final long[] o(Bundle bundle, String key) {
        s.i(key, "key");
        long[] longArray = bundle.getLongArray(key);
        if (longArray != null) {
            return longArray;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final <T extends Parcelable> List<T> p(Bundle bundle, String key, g40.d<T> parcelableClass) {
        s.i(key, "key");
        s.i(parcelableClass, "parcelableClass");
        ArrayList arrayListB = j7.b.b(bundle, key, y30.a.b(parcelableClass));
        if (arrayListB != null) {
            return arrayListB;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final Bundle q(Bundle bundle, String key) {
        s.i(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final List<Bundle> r(Bundle bundle, String key) {
        s.i(key, "key");
        return p(bundle, key, o0.c(Bundle.class));
    }

    public static final Bundle s(Bundle bundle, String key) {
        s.i(key, "key");
        return bundle.getBundle(key);
    }

    public static final String t(Bundle bundle, String key) {
        s.i(key, "key");
        String string = bundle.getString(key);
        if (string != null) {
            return string;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final String[] u(Bundle bundle, String key) {
        s.i(key, "key");
        String[] stringArray = bundle.getStringArray(key);
        if (stringArray != null) {
            return stringArray;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final List<String> v(Bundle bundle, String key) {
        s.i(key, "key");
        ArrayList<String> stringArrayList = bundle.getStringArrayList(key);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        c.a(key);
        throw new KotlinNothingValueException();
    }

    public static final List<String> w(Bundle bundle, String key) {
        s.i(key, "key");
        return bundle.getStringArrayList(key);
    }

    public static final boolean x(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final boolean y(Bundle bundle, String key) {
        s.i(key, "key");
        return b(bundle, key) && bundle.get(key) == null;
    }

    public static final int z(Bundle bundle) {
        return bundle.size();
    }
}
