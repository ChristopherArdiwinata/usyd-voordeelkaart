package xf;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.s;
import x60.o;

/* JADX INFO: compiled from: StringUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00020\u0006\"\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u000b\u001a\u00020\u0006\"\u00020\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lxf/g;", "", "<init>", "()V", "", "value", "", "", "additionalCharsToReplace", "b", "(Ljava/lang/String;[C)Ljava/lang/String;", "separators", "", "a", "(Ljava/lang/String;[C)Z", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f87353a = new g();

    private g() {
    }

    public static final String b(String value, char... additionalCharsToReplace) {
        s.i(value, "value");
        s.i(additionalCharsToReplace, "additionalCharsToReplace");
        return new o("[\\s" + new String(additionalCharsToReplace) + "]").k(value, "");
    }

    public final boolean a(String value, char... separators) {
        s.i(value, "value");
        s.i(separators, "separators");
        int length = value.length();
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                return true;
            }
            char cCharAt = value.charAt(i11);
            if (!Character.isDigit(cCharAt)) {
                if ((separators.length == 0) || !n.a0(separators, cCharAt)) {
                    break;
                }
            }
            i11++;
        }
        return false;
    }
}
