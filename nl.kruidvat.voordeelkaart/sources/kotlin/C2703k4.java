package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import o70.a;
import o70.g;

/* JADX INFO: renamed from: p3.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R/\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lp3/k4;", "", "<init>", "()V", "Lo70/a;", "a", "Lo70/a;", "mutex", "Lp3/x3;", "<set-?>", "b", "Lz3/i2;", "()Lp3/x3;", "setCurrentSnackbarData", "(Lp3/x3;)V", "currentSnackbarData", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2703k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a mutex = g.b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentSnackbarData = C3886n5.e(null, null, 2, null);

    public final InterfaceC2787x3 a() {
        return (InterfaceC2787x3) this.currentSnackbarData.getValue();
    }
}
