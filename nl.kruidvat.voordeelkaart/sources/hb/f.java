package hb;

import app.cash.paykit.core.models.response.CustomerResponseData;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CashAppPayState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\u0082\u0001\u000b\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lhb/f;", "", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "Lhb/f$a;", "Lhb/f$b;", "Lhb/f$c;", "Lhb/f$d;", "Lhb/f$e;", "Lhb/f$f;", "Lhb/f$g;", "Lhb/f$h;", "Lhb/f$i;", "Lhb/f$j;", "Lhb/f$k;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface f {

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lhb/f$a;", "Lhb/f;", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "responseData", "<init>", "(Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "a", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "()Lapp/cash/paykit/core/models/response/CustomerResponseData;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CustomerResponseData responseData;

        public a(CustomerResponseData responseData) {
            s.i(responseData, "responseData");
            this.responseData = responseData;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CustomerResponseData getResponseData() {
            return this.responseData;
        }
    }

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhb/f$b;", "Lhb/f;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f34806a = new b();

        private b() {
        }
    }

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lhb/f$c;", "Lhb/f;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "a", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Exception exception;

        public c(Exception exception) {
            s.i(exception, "exception");
            this.exception = exception;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }
    }

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhb/f$d;", "Lhb/f;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f34808a = new d();

        private d() {
        }
    }

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhb/f$e;", "Lhb/f;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f34809a = new e();

        private e() {
        }
    }

    /* JADX INFO: renamed from: hb.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhb/f$f;", "Lhb/f;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0488f implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0488f f34810a = new C0488f();

        private C0488f() {
        }
    }

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhb/f$g;", "Lhb/f;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f34811a = new g();

        private g() {
        }
    }

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lhb/f$h;", "Lhb/f;", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "responseData", "<init>", "(Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "a", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "getResponseData", "()Lapp/cash/paykit/core/models/response/CustomerResponseData;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CustomerResponseData responseData;

        public h(CustomerResponseData responseData) {
            s.i(responseData, "responseData");
            this.responseData = responseData;
        }
    }

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhb/f$i;", "Lhb/f;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f34813a = new i();

        private i() {
        }
    }

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhb/f$j;", "Lhb/f;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f34814a = new j();

        private j() {
        }
    }

    /* JADX INFO: compiled from: CashAppPayState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhb/f$k;", "Lhb/f;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f34815a = new k();

        private k() {
        }
    }
}
