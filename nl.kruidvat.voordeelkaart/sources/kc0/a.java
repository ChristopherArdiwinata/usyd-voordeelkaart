package kc0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FieldPosition.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lkc0/a;", "", "", "titleRes", "subtitleRes", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;)V", "I", "d", "()I", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "SUGGESTED_ADDRESS", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a SUGGESTED_ADDRESS = new a("SUGGESTED_ADDRESS", 0, nl.kruidvat.voordeelkaart.R.string.edit_address_error_title, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.edit_address_error_subtitle));
    private final Integer subtitleRes;
    private final int titleRes;

    static {
        a[] aVarArrA = a();
        $VALUES = aVarArrA;
        $ENTRIES = r30.b.a(aVarArrA);
    }

    private a(String str, int i11, int i12, Integer num) {
        this.titleRes = i12;
        this.subtitleRes = num;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{SUGGESTED_ADDRESS};
    }

    public static r30.a<a> b() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getSubtitleRes() {
        return this.subtitleRes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTitleRes() {
        return this.titleRes;
    }
}
