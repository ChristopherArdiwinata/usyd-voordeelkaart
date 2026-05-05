package hk;

import com.adyen.checkout.components.core.action.Action;
import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import y60.b;
import y60.d;
import y60.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: QRCodePaymentMethodConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\b\u0080\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B-\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lhk/b;", "", "", Action.PAYMENT_METHOD_TYPE, "", "maxPollingDurationMillis", "Lgk/c;", "viewType", "", "messageTextResource", "<init>", "(Ljava/lang/String;ILjava/lang/String;JLgk/c;Ljava/lang/Integer;)V", "Ljava/lang/String;", "J", "d", "()J", "Lgk/c;", "i", "()Lgk/c;", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "Companion", "a", "DEFAULT", "DUIT_NOW", "PAY_NOW", "PROMPT_PAY", "UPI_QR", "qr-code_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final b DEFAULT;
    public static final b DUIT_NOW;
    public static final b PAY_NOW;
    public static final b PROMPT_PAY;
    public static final b UPI_QR;
    private final long maxPollingDurationMillis;
    private final Integer messageTextResource;
    private final String paymentMethodType;
    private final gk.c viewType;

    /* JADX INFO: renamed from: hk.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: QRCodePaymentMethodConfig.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lhk/b$a;", "", "<init>", "()V", "", Action.PAYMENT_METHOD_TYPE, "Lhk/b;", "a", "(Ljava/lang/String;)Lhk/b;", "qr-code_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(String paymentMethodType) {
            b next;
            s.i(paymentMethodType, "paymentMethodType");
            Iterator<b> it = b.c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(next.paymentMethodType, paymentMethodType)) {
                    break;
                }
            }
            b bVar = next;
            return bVar == null ? b.DEFAULT : bVar;
        }

        private Companion() {
        }
    }

    static {
        b.Companion companion = y60.b.INSTANCE;
        e eVar = e.MINUTES;
        DEFAULT = new b("DEFAULT", 0, "", y60.b.w(d.C(15, eVar)), gk.c.SIMPLE_QR_CODE, null);
        e eVar2 = e.SECONDS;
        long jW = y60.b.w(d.C(90, eVar2));
        gk.c cVar = gk.c.FULL_QR_CODE;
        DUIT_NOW = new b("DUIT_NOW", 1, "duitnow", jW, cVar, Integer.valueOf(ck.d.f13092d));
        PAY_NOW = new b("PAY_NOW", 2, "paynow", y60.b.w(d.C(3, eVar)), cVar, Integer.valueOf(ck.d.f13093e));
        PROMPT_PAY = new b("PROMPT_PAY", 3, "promptpay", y60.b.w(d.C(90, eVar2)), cVar, Integer.valueOf(ck.d.f13098j));
        UPI_QR = new b("UPI_QR", 4, "upi_qr", y60.b.w(d.C(5, eVar)), cVar, Integer.valueOf(ck.d.f13101m));
        b[] bVarArrA = a();
        $VALUES = bVarArrA;
        $ENTRIES = r30.b.a(bVarArrA);
        INSTANCE = new Companion(null);
    }

    private b(String str, int i11, String str2, long j11, gk.c cVar, Integer num) {
        this.paymentMethodType = str2;
        this.maxPollingDurationMillis = j11;
        this.viewType = cVar;
        this.messageTextResource = num;
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{DEFAULT, DUIT_NOW, PAY_NOW, PROMPT_PAY, UPI_QR};
    }

    public static r30.a<b> c() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getMaxPollingDurationMillis() {
        return this.maxPollingDurationMillis;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getMessageTextResource() {
        return this.messageTextResource;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final gk.c getViewType() {
        return this.viewType;
    }
}
