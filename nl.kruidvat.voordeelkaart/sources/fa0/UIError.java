package fa0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.error.Errors;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import fa0.a;
import gk0.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: renamed from: fa0.d, reason: from toString */
/* JADX INFO: compiled from: UIError.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002\u001c\u001aBM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lfa0/d;", "", "Lfa0/a;", "cause", "", "appMessage", "Lcom/ovolab/asw/consumer2/network/model/error/Errors;", "errors", "Lfa0/d$b;", "presentation", "Lfa0/c;", "type", "Lkotlin/Function0;", "Ll30/j0;", "retry", "<init>", "(Lfa0/a;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/error/Errors;Lfa0/d$b;Lfa0/c;Lz30/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lfa0/a;", "b", "()Lfa0/a;", "Ljava/lang/String;", "c", "Lcom/ovolab/asw/consumer2/network/model/error/Errors;", "()Lcom/ovolab/asw/consumer2/network/model/error/Errors;", "d", "Lfa0/d$b;", "()Lfa0/d$b;", "e", "Lfa0/c;", "()Lfa0/c;", "f", "Lz30/a;", "getRetry", "()Lz30/a;", "g", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class UIError {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f28344h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final a cause;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String appMessage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Errors errors;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final b presentation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final c type;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.a<j0> retry;

    /* JADX INFO: renamed from: fa0.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UIError.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lfa0/d$a;", "", "<init>", "()V", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "response", "Lfa0/d$b;", "presentation", "Lcom/ovolab/asw/consumer2/network/model/error/Errors;", "errors", "Lkotlin/Function0;", "Ll30/j0;", "retry", "Lfa0/d;", "a", "(Lcom/ovolab/asw/consumer2/network/network/ResponseApi;Lfa0/d$b;Lcom/ovolab/asw/consumer2/network/model/error/Errors;Lz30/a;)Lfa0/d;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UIError b(Companion companion, ResponseApi responseApi, b bVar, Errors errors, z30.a aVar, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                bVar = b.Dialog;
            }
            if ((i11 & 4) != 0) {
                errors = null;
            }
            if ((i11 & 8) != 0) {
                aVar = null;
            }
            return companion.a(responseApi, bVar, errors, aVar);
        }

        public final UIError a(ResponseApi<?, ?> response, b presentation, Errors errors, z30.a<j0> retry) {
            a fVar;
            s.i(response, "response");
            s.i(presentation, "presentation");
            if (response.isSuccessful()) {
                response = null;
            }
            if (response == null) {
                return null;
            }
            y response2 = response.getResponse();
            if (response2 != null && response2.b() == 503) {
                presentation = b.Screen;
            }
            b bVar = presentation;
            Exception exception = response.getException();
            if (exception == null || (fVar = fa0.b.b(exception)) == null) {
                fVar = new a.f(null, 1, null);
            }
            return new UIError(fVar, null, errors, bVar, null, retry, 18, null);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: fa0.d$b */
    /* JADX INFO: compiled from: UIError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lfa0/d$b;", "", "<init>", "(Ljava/lang/String;I)V", "Dialog", "Screen", "Toast", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b Dialog = new b("Dialog", 0);
        public static final b Screen = new b("Screen", 1);
        public static final b Toast = new b("Toast", 2);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{Dialog, Screen, Toast};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public UIError(a cause, String str, Errors errors, b presentation, c type, z30.a<j0> aVar) {
        s.i(cause, "cause");
        s.i(presentation, "presentation");
        s.i(type, "type");
        this.cause = cause;
        this.appMessage = str;
        this.errors = errors;
        this.presentation = presentation;
        this.type = type;
        this.retry = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppMessage() {
        return this.appMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getCause() {
        return this.cause;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Errors getErrors() {
        return this.errors;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final b getPresentation() {
        return this.presentation;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final c getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIError)) {
            return false;
        }
        UIError uIError = (UIError) other;
        return s.e(this.cause, uIError.cause) && s.e(this.appMessage, uIError.appMessage) && s.e(this.errors, uIError.errors) && this.presentation == uIError.presentation && this.type == uIError.type && s.e(this.retry, uIError.retry);
    }

    public int hashCode() {
        int iHashCode = this.cause.hashCode() * 31;
        String str = this.appMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Errors errors = this.errors;
        int iHashCode3 = (((((iHashCode2 + (errors == null ? 0 : errors.hashCode())) * 31) + this.presentation.hashCode()) * 31) + this.type.hashCode()) * 31;
        z30.a<j0> aVar = this.retry;
        return iHashCode3 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "UIError(cause=" + this.cause + ", appMessage=" + this.appMessage + ", errors=" + this.errors + ", presentation=" + this.presentation + ", type=" + this.type + ", retry=" + this.retry + ")";
    }

    public /* synthetic */ UIError(a aVar, String str, Errors errors, b bVar, c cVar, z30.a aVar2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : errors, (i11 & 8) != 0 ? b.Dialog : bVar, (i11 & 16) != 0 ? c.GENERIC : cVar, (i11 & 32) != 0 ? null : aVar2);
    }
}
