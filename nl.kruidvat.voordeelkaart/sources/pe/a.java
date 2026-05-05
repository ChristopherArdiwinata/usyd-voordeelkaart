package pe;

import com.adyen.threeds2.R;
import ff.a;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CardEvents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, d2 = {"Lpe/a;", "", "<init>", "()V", "", "component", "Lff/a$c;", "a", "(Ljava/lang/String;)Lff/a$c;", "f", "d", "b", "e", "c", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f61402a = new a();

    private a() {
    }

    public final a.Log a(String component) {
        s.i(component, "component");
        return new a.Log(null, 0L, false, component, a.Log.EnumC0417a.CARD_SCANNER, "CardScannerAvailable", null, null, null, 455, null);
    }

    public final a.Log b(String component) {
        s.i(component, "component");
        return new a.Log(null, 0L, false, component, a.Log.EnumC0417a.CARD_SCANNER, "CardScannerCancelled", null, null, null, 455, null);
    }

    public final a.Log c(String component) {
        s.i(component, "component");
        return new a.Log(null, 0L, false, component, a.Log.EnumC0417a.CARD_SCANNER, "CardScannerFailure", null, null, null, 455, null);
    }

    public final a.Log d(String component) {
        s.i(component, "component");
        return new a.Log(null, 0L, false, component, a.Log.EnumC0417a.CARD_SCANNER, "CardScannerPresented", null, null, null, 455, null);
    }

    public final a.Log e(String component) {
        s.i(component, "component");
        return new a.Log(null, 0L, false, component, a.Log.EnumC0417a.CARD_SCANNER, "CardScannerSuccess", null, null, null, 455, null);
    }

    public final a.Log f(String component) {
        s.i(component, "component");
        return new a.Log(null, 0L, false, component, a.Log.EnumC0417a.CARD_SCANNER, "CardScannerUnavailable", null, null, null, 455, null);
    }
}
