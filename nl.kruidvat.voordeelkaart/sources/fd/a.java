package fd;

import com.adyen.checkout.components.core.action.RedirectAction;
import com.adyen.checkout.components.core.action.Threeds2Action;
import com.adyen.checkout.components.core.action.Threeds2ChallengeAction;
import com.adyen.checkout.components.core.action.Threeds2FingerprintAction;
import com.adyen.threeds2.R;
import ff.a;
import ff.i;
import ff.j;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ThreeDS2Events.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\r\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0015"}, d2 = {"Lfd/a;", "", "<init>", "()V", "Lfd/a$b;", "subType", "Lfd/a$a;", "result", "", "message", "Lff/a$c;", "d", "(Lfd/a$b;Lfd/a$a;Ljava/lang/String;)Lff/a$c;", "a", "Lff/i;", "event", "Lff/a$a;", "f", "(Lff/i;Ljava/lang/String;)Lff/a$a;", "c", "b", "3ds2_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f29801a = new a();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: fd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ThreeDS2Events.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lfd/a$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "CANCELLED", "COMPLETED", "TIMEOUT", "ERROR", "REDIRECT", "THREEDS2", "3ds2_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class EnumC0411a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ EnumC0411a[] $VALUES;
        private final String value;
        public static final EnumC0411a CANCELLED = new EnumC0411a("CANCELLED", 0, "cancelled");
        public static final EnumC0411a COMPLETED = new EnumC0411a("COMPLETED", 1, "completed");
        public static final EnumC0411a TIMEOUT = new EnumC0411a("TIMEOUT", 2, "timeout");
        public static final EnumC0411a ERROR = new EnumC0411a("ERROR", 3, "error");
        public static final EnumC0411a REDIRECT = new EnumC0411a("REDIRECT", 4, RedirectAction.ACTION_TYPE);
        public static final EnumC0411a THREEDS2 = new EnumC0411a("THREEDS2", 5, Threeds2Action.ACTION_TYPE);

        static {
            EnumC0411a[] enumC0411aArrA = a();
            $VALUES = enumC0411aArrA;
            $ENTRIES = r30.b.a(enumC0411aArrA);
        }

        private EnumC0411a(String str, int i11, String str2) {
            this.value = str2;
        }

        private static final /* synthetic */ EnumC0411a[] a() {
            return new EnumC0411a[]{CANCELLED, COMPLETED, TIMEOUT, ERROR, REDIRECT, THREEDS2};
        }

        public static EnumC0411a valueOf(String str) {
            return (EnumC0411a) Enum.valueOf(EnumC0411a.class, str);
        }

        public static EnumC0411a[] values() {
            return (EnumC0411a[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ThreeDS2Events.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lfd/a$b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "FINGERPRINT_DATA_SENT", "FINGERPRINT_COMPLETED", "CHALLENGE_DATA_SENT", "CHALLENGE_DISPLAYED", "CHALLENGE_COMPLETED", "3ds2_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final String value;
        public static final b FINGERPRINT_DATA_SENT = new b("FINGERPRINT_DATA_SENT", 0, "fingerprintDataSentMobile");
        public static final b FINGERPRINT_COMPLETED = new b("FINGERPRINT_COMPLETED", 1, "fingerprintCompleted");
        public static final b CHALLENGE_DATA_SENT = new b("CHALLENGE_DATA_SENT", 2, "challengeDataSentMobile");
        public static final b CHALLENGE_DISPLAYED = new b("CHALLENGE_DISPLAYED", 3, "challengeDisplayed");
        public static final b CHALLENGE_COMPLETED = new b("CHALLENGE_COMPLETED", 4, "challengeCompleted");

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11, String str2) {
            this.value = str2;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{FINGERPRINT_DATA_SENT, FINGERPRINT_COMPLETED, CHALLENGE_DATA_SENT, CHALLENGE_DISPLAYED, CHALLENGE_COMPLETED};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    private a() {
    }

    public static /* synthetic */ a.Log b(a aVar, b bVar, EnumC0411a enumC0411a, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            enumC0411a = null;
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        return aVar.a(bVar, enumC0411a, str);
    }

    public static /* synthetic */ a.Log e(a aVar, b bVar, EnumC0411a enumC0411a, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            enumC0411a = null;
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        return aVar.d(bVar, enumC0411a, str);
    }

    public final a.Log a(b subType, EnumC0411a result, String message) {
        s.i(subType, "subType");
        return new a.Log(null, 0L, false, Threeds2ChallengeAction.ACTION_TYPE, a.Log.EnumC0417a.THREEDS2, subType.getValue(), result != null ? result.getValue() : null, null, message, 135, null);
    }

    public final a.Error c(i event, String message) {
        s.i(event, "event");
        return j.f(j.f30326a, Threeds2ChallengeAction.ACTION_TYPE, event, null, message, 4, null);
    }

    public final a.Log d(b subType, EnumC0411a result, String message) {
        s.i(subType, "subType");
        return new a.Log(null, 0L, false, Threeds2FingerprintAction.ACTION_TYPE, a.Log.EnumC0417a.THREEDS2, subType.getValue(), result != null ? result.getValue() : null, null, message, 135, null);
    }

    public final a.Error f(i event, String message) {
        s.i(event, "event");
        return j.f(j.f30326a, Threeds2FingerprintAction.ACTION_TYPE, event, null, message, 4, null);
    }
}
