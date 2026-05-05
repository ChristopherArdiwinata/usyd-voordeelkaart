package kotlin;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ca0.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProductDetailsExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lca0/s;", "", "<init>", "(Ljava/lang/String;I)V", "", "", "b", "()Ljava/util/List;", "Size", "Color", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC1438s {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ EnumC1438s[] $VALUES;
    public static final EnumC1438s Size = new EnumC1438s("Size", 0);
    public static final EnumC1438s Color = new EnumC1438s("Color", 1);

    /* JADX INFO: renamed from: ca0.s$a */
    /* JADX INFO: compiled from: ProductDetailsExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12584a;

        static {
            int[] iArr = new int[EnumC1438s.values().length];
            try {
                iArr[EnumC1438s.Size.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1438s.Color.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12584a = iArr;
        }
    }

    static {
        EnumC1438s[] enumC1438sArrA = a();
        $VALUES = enumC1438sArrA;
        $ENTRIES = b.a(enumC1438sArrA);
    }

    private EnumC1438s(String str, int i11) {
    }

    private static final /* synthetic */ EnumC1438s[] a() {
        return new EnumC1438s[]{Size, Color};
    }

    public static EnumC1438s valueOf(String str) {
        return (EnumC1438s) Enum.valueOf(EnumC1438s.class, str);
    }

    public static EnumC1438s[] values() {
        return (EnumC1438s[]) $VALUES.clone();
    }

    public final List<String> b() {
        int i11 = a.f12584a[ordinal()];
        if (i11 == 1) {
            return u.q("Maat", "Size", "Taille", "Pointure");
        }
        if (i11 == 2) {
            return u.q("Kleur", "Color", "Colour", "Couleur", "Peinture");
        }
        throw new NoWhenBranchMatchedException();
    }
}
