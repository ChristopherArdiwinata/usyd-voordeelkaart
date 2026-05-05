package bm;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.c0;
import ol.j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: VoucherViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lbm/b;", "", "Lol/j;", "<init>", "(Ljava/lang/String;I)V", "Lol/c0;", "viewProvider", "Lol/c0;", "b", "()Lol/c0;", "SIMPLE_VOUCHER", "FULL_VOUCHER", "voucher_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements j {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    private final c0 viewProvider = d.f10599a;
    public static final b SIMPLE_VOUCHER = new b("SIMPLE_VOUCHER", 0);
    public static final b FULL_VOUCHER = new b("FULL_VOUCHER", 1);

    static {
        b[] bVarArrD = d();
        $VALUES = bVarArrD;
        $ENTRIES = r30.b.a(bVarArrD);
    }

    private b(String str, int i11) {
    }

    private static final /* synthetic */ b[] d() {
        return new b[]{SIMPLE_VOUCHER, FULL_VOUCHER};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    @Override // ol.j
    /* JADX INFO: renamed from: b, reason: from getter */
    public c0 getViewProvider() {
        return this.viewProvider;
    }
}
