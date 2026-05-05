package a80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MouseWheelZoom.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"La80/c;", "", "<init>", "(Ljava/lang/String;I)V", "Lh5/l0;", "keyboardModifiers", "", "b", "(I)Z", "Disabled", "Enabled", "EnabledWithCtrlKey", "EnabledWithShiftKey", "EnabledWithAltKey", "EnabledWithMetaKey", "zoomable"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c Disabled = new c("Disabled", 0);
    public static final c Enabled = new c("Enabled", 1);
    public static final c EnabledWithCtrlKey = new c("EnabledWithCtrlKey", 2);
    public static final c EnabledWithShiftKey = new c("EnabledWithShiftKey", 3);
    public static final c EnabledWithAltKey = new c("EnabledWithAltKey", 4);
    public static final c EnabledWithMetaKey = new c("EnabledWithMetaKey", 5);

    /* JADX INFO: compiled from: MouseWheelZoom.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1097a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.Disabled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.Enabled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.EnabledWithCtrlKey.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.EnabledWithShiftKey.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.EnabledWithAltKey.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.EnabledWithMetaKey.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f1097a = iArr;
        }
    }

    static {
        c[] cVarArrA = a();
        $VALUES = cVarArrA;
        $ENTRIES = r30.b.a(cVarArrA);
    }

    private c(String str, int i11) {
    }

    private static final /* synthetic */ c[] a() {
        return new c[]{Disabled, Enabled, EnabledWithCtrlKey, EnabledWithShiftKey, EnabledWithAltKey, EnabledWithMetaKey};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final boolean b(int keyboardModifiers) {
        switch (a.f1097a[ordinal()]) {
            case 1:
                return false;
            case 2:
                return true;
            case 3:
                return h5.r.c(keyboardModifiers);
            case 4:
                return h5.r.g(keyboardModifiers);
            case 5:
                return h5.r.b(keyboardModifiers);
            case 6:
                return h5.r.d(keyboardModifiers);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
