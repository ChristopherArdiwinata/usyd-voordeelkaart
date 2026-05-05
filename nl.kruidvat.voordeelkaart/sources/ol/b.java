package ol;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import pl.g;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AddressFormUIState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lol/b;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "NONE", "POSTAL_CODE", "FULL_ADDRESS", "LOOKUP", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final b NONE = new b("NONE", 0);
    public static final b POSTAL_CODE = new b("POSTAL_CODE", 1);
    public static final b FULL_ADDRESS = new b("FULL_ADDRESS", 2);
    public static final b LOOKUP = new b("LOOKUP", 3);

    /* JADX INFO: renamed from: ol.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AddressFormUIState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lol/b$a;", "", "<init>", "()V", "Lpl/g;", "addressParams", "Lol/b;", "a", "(Lpl/g;)Lol/b;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(pl.g addressParams) {
            kotlin.jvm.internal.s.i(addressParams, "addressParams");
            if (addressParams instanceof g.FullAddress) {
                return b.FULL_ADDRESS;
            }
            if (addressParams instanceof g.PostalCode) {
                return b.POSTAL_CODE;
            }
            if (addressParams instanceof g.c) {
                return b.NONE;
            }
            if (addressParams instanceof g.b) {
                return b.LOOKUP;
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
        }
    }

    static {
        b[] bVarArrA = a();
        $VALUES = bVarArrA;
        $ENTRIES = r30.b.a(bVarArrA);
        INSTANCE = new Companion(null);
    }

    private b(String str, int i11) {
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{NONE, POSTAL_CODE, FULL_ADDRESS, LOOKUP};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
