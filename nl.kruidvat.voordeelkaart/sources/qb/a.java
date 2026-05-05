package qb;

import app.cash.paykit.core.models.sdk.CashAppPayCurrency;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CashAppPayPaymentAction.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\u000bB\u001d\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lqb/a;", "", "", "scopeId", "referenceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getScopeId", "()Ljava/lang/String;", "b", "getReferenceId", "Lqb/a$a;", "Lqb/a$b;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String scopeId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String referenceId;

    /* JADX INFO: renamed from: qb.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: CashAppPayPaymentAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lqb/a$a;", "Lqb/a;", "", "scopeId", "accountReferenceId", "referenceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/String;", "b", "d", "a", "e", "getReferenceId", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class OnFileAction extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final String scopeId;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String accountReferenceId;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String referenceId;

        public /* synthetic */ OnFileAction(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccountReferenceId() {
            return this.accountReferenceId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public String getScopeId() {
            return this.scopeId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFileAction)) {
                return false;
            }
            OnFileAction onFileAction = (OnFileAction) other;
            return s.e(this.scopeId, onFileAction.scopeId) && s.e(this.accountReferenceId, onFileAction.accountReferenceId) && s.e(this.referenceId, onFileAction.referenceId);
        }

        public int hashCode() {
            String str = this.scopeId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accountReferenceId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.referenceId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "OnFileAction(scopeId=" + this.scopeId + ", accountReferenceId=" + this.accountReferenceId + ", referenceId=" + this.referenceId + ")";
        }

        public OnFileAction(String str, String str2, String str3) {
            super(str, str3, null);
            this.scopeId = str;
            this.accountReferenceId = str2;
            this.referenceId = str3;
        }
    }

    /* JADX INFO: renamed from: qb.a$b, reason: from toString */
    /* JADX INFO: compiled from: CashAppPayPaymentAction.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0014\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, d2 = {"Lqb/a$b;", "Lqb/a;", "Lapp/cash/paykit/core/models/sdk/CashAppPayCurrency;", "currency", "", "amount", "", "scopeId", "referenceId", "<init>", "(Lapp/cash/paykit/core/models/sdk/CashAppPayCurrency;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lapp/cash/paykit/core/models/sdk/CashAppPayCurrency;", "b", "()Lapp/cash/paykit/core/models/sdk/CashAppPayCurrency;", "d", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "e", "Ljava/lang/String;", "f", "getReferenceId", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class OneTimeAction extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final CashAppPayCurrency currency;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final Integer amount;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String scopeId;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final String referenceId;

        public /* synthetic */ OneTimeAction(CashAppPayCurrency cashAppPayCurrency, Integer num, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(cashAppPayCurrency, num, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final CashAppPayCurrency getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public String getScopeId() {
            return this.scopeId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OneTimeAction)) {
                return false;
            }
            OneTimeAction oneTimeAction = (OneTimeAction) other;
            return this.currency == oneTimeAction.currency && s.e(this.amount, oneTimeAction.amount) && s.e(this.scopeId, oneTimeAction.scopeId) && s.e(this.referenceId, oneTimeAction.referenceId);
        }

        public int hashCode() {
            CashAppPayCurrency cashAppPayCurrency = this.currency;
            int iHashCode = (cashAppPayCurrency == null ? 0 : cashAppPayCurrency.hashCode()) * 31;
            Integer num = this.amount;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.scopeId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.referenceId;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "OneTimeAction(currency=" + this.currency + ", amount=" + this.amount + ", scopeId=" + this.scopeId + ", referenceId=" + this.referenceId + ")";
        }

        public OneTimeAction(CashAppPayCurrency cashAppPayCurrency, Integer num, String str, String str2) {
            super(str, str2, null);
            this.currency = cashAppPayCurrency;
            this.amount = num;
            this.scopeId = str;
            this.referenceId = str2;
        }
    }

    public /* synthetic */ a(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    private a(String str, String str2) {
        this.scopeId = str;
        this.referenceId = str2;
    }
}
