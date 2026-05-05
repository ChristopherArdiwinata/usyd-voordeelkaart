package t4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FocusState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lt4/l0;", "Lt4/k0;", "", "<init>", "(Ljava/lang/String;I)V", "", "a", "()Z", "isFocused", "b", "hasFocus", "Active", "ActiveParent", "Captured", "Inactive", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 implements k0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ l0[] $VALUES;
    public static final l0 Active = new l0("Active", 0);
    public static final l0 ActiveParent = new l0("ActiveParent", 1);
    public static final l0 Captured = new l0("Captured", 2);
    public static final l0 Inactive = new l0("Inactive", 3);

    /* JADX INFO: compiled from: FocusState.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f70955a;

        static {
            int[] iArr = new int[l0.values().length];
            try {
                iArr[l0.Captured.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l0.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f70955a = iArr;
        }
    }

    static {
        l0[] l0VarArrC = c();
        $VALUES = l0VarArrC;
        $ENTRIES = r30.b.a(l0VarArrC);
    }

    private l0(String str, int i11) {
    }

    private static final /* synthetic */ l0[] c() {
        return new l0[]{Active, ActiveParent, Captured, Inactive};
    }

    public static l0 valueOf(String str) {
        return (l0) Enum.valueOf(l0.class, str);
    }

    public static l0[] values() {
        return (l0[]) $VALUES.clone();
    }

    @Override // t4.k0
    public boolean a() {
        int i11 = a.f70955a[ordinal()];
        if (i11 == 1 || i11 == 2) {
            return true;
        }
        if (i11 == 3 || i11 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // t4.k0
    public boolean b() {
        int i11 = a.f70955a[ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return true;
        }
        if (i11 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
