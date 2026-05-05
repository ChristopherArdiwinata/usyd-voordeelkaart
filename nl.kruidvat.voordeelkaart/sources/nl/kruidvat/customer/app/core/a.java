package nl.kruidvat.customer.app.core;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.lang.locale.SupportedEnvironment;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Environments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lnl/kruidvat/customer/app/core/a;", "", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "supportedEnvironment", "<init>", "(Ljava/lang/String;ILcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;)V", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "c", "()Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "Companion", "a", "NL", "BE_NL", "BE_FR", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final SupportedEnvironment supportedEnvironment;
    public static final a NL = new a("NL", 0, new SupportedEnvironment("", "nl", "NL", "nl", null, 1, true, 16, null));
    public static final a BE_NL = new a("BE_NL", 1, new SupportedEnvironment("", "nl", "BE", "nl_BE", null, 1, false, 16, null));
    public static final a BE_FR = new a("BE_FR", 2, new SupportedEnvironment("", "fr", "BE", "fr_BE", null, 1, false, 16, null));

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.core.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Environments.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/core/a$a;", "", "<init>", "()V", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "supportedEnvironment", "Lnl/kruidvat/customer/app/core/a;", "a", "(Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;)Lnl/kruidvat/customer/app/core/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(SupportedEnvironment supportedEnvironment) {
            a next;
            s.i(supportedEnvironment, "supportedEnvironment");
            Iterator<a> it = a.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(next.getSupportedEnvironment(), supportedEnvironment)) {
                    break;
                }
            }
            return next;
        }

        private Companion() {
        }
    }

    static {
        a[] aVarArrA = a();
        $VALUES = aVarArrA;
        $ENTRIES = r30.b.a(aVarArrA);
        INSTANCE = new Companion(null);
    }

    private a(String str, int i11, SupportedEnvironment supportedEnvironment) {
        this.supportedEnvironment = supportedEnvironment;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{NL, BE_NL, BE_FR};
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
    public final SupportedEnvironment getSupportedEnvironment() {
        return this.supportedEnvironment;
    }
}
