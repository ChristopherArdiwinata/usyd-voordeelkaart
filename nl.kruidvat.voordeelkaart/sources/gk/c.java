package gk;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.c0;
import ol.j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: QrCodeViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lgk/c;", "", "Lol/j;", "<init>", "(Ljava/lang/String;I)V", "Lol/c0;", "viewProvider", "Lol/c0;", "b", "()Lol/c0;", "SIMPLE_QR_CODE", "FULL_QR_CODE", "REDIRECT", "qr-code_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements j {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    private final c0 viewProvider = d.f32541a;
    public static final c SIMPLE_QR_CODE = new c("SIMPLE_QR_CODE", 0);
    public static final c FULL_QR_CODE = new c("FULL_QR_CODE", 1);
    public static final c REDIRECT = new c("REDIRECT", 2);

    static {
        c[] cVarArrD = d();
        $VALUES = cVarArrD;
        $ENTRIES = r30.b.a(cVarArrD);
    }

    private c(String str, int i11) {
    }

    private static final /* synthetic */ c[] d() {
        return new c[]{SIMPLE_QR_CODE, FULL_QR_CODE, REDIRECT};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    @Override // ol.j
    /* JADX INFO: renamed from: b, reason: from getter */
    public c0 getViewProvider() {
        return this.viewProvider;
    }
}
