package app.cash.paykit.core.models.common;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ob.a;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: Action.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJH\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00042\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001f¨\u0006 "}, d2 = {"Lapp/cash/paykit/core/models/common/Action;", "", "", "amount_cents", "", "currency", "scopeId", "type", "Lob/a;", "accountReferenceId", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lob/a;)V", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lob/a;)Lapp/cash/paykit/core/models/common/Action;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "Ljava/lang/String;", "c", "d", "e", "Lob/a;", "()Lob/a;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer amount_cents;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String currency;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String scopeId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String type;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final a accountReferenceId;

    public Action(@e(name = "amount") Integer num, @e(name = "currency") String str, @e(name = "scope_id") String scopeId, @e(name = "type") String type, @e(name = "account_reference_id") a aVar) {
        s.i(scopeId, "scopeId");
        s.i(type, "type");
        this.amount_cents = num;
        this.currency = str;
        this.scopeId = scopeId;
        this.type = type;
        this.accountReferenceId = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getAccountReferenceId() {
        return this.accountReferenceId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getAmount_cents() {
        return this.amount_cents;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    public final Action copy(@e(name = "amount") Integer amount_cents, @e(name = "currency") String currency, @e(name = "scope_id") String scopeId, @e(name = "type") String type, @e(name = "account_reference_id") a accountReferenceId) {
        s.i(scopeId, "scopeId");
        s.i(type, "type");
        return new Action(amount_cents, currency, scopeId, type, accountReferenceId);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getScopeId() {
        return this.scopeId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return s.e(this.amount_cents, action.amount_cents) && s.e(this.currency, action.currency) && s.e(this.scopeId, action.scopeId) && s.e(this.type, action.type) && s.e(this.accountReferenceId, action.accountReferenceId);
    }

    public int hashCode() {
        Integer num = this.amount_cents;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.currency;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.scopeId.hashCode()) * 31) + this.type.hashCode()) * 31;
        a aVar = this.accountReferenceId;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "Action(amount_cents=" + this.amount_cents + ", currency=" + this.currency + ", scopeId=" + this.scopeId + ", type=" + this.type + ", accountReferenceId=" + this.accountReferenceId + ")";
    }

    public /* synthetic */ Action(Integer num, String str, String str2, String str3, a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str, str2, str3, (i11 & 16) != 0 ? null : aVar);
    }
}
