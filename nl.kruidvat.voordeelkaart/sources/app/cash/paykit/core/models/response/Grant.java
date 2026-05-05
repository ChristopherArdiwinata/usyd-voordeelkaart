package app.cash.paykit.core.models.response;

import app.cash.paykit.core.models.common.Action;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: Grant.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJj\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00022\b\b\u0003\u0010\n\u001a\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001b\u0010&R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b$\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b(\u0010\u0013R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b \u0010\u0013R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b'\u0010\u0013¨\u0006)"}, d2 = {"Lapp/cash/paykit/core/models/response/Grant;", "", "", "id", "status", "Lapp/cash/paykit/core/models/response/GrantType;", "type", "Lapp/cash/paykit/core/models/common/Action;", "action", "channel", "customerId", "updatedAt", "createdAt", "expiresAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lapp/cash/paykit/core/models/response/GrantType;Lapp/cash/paykit/core/models/common/Action;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Lapp/cash/paykit/core/models/response/GrantType;Lapp/cash/paykit/core/models/common/Action;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lapp/cash/paykit/core/models/response/Grant;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "g", "c", "Lapp/cash/paykit/core/models/response/GrantType;", "h", "()Lapp/cash/paykit/core/models/response/GrantType;", "d", "Lapp/cash/paykit/core/models/common/Action;", "()Lapp/cash/paykit/core/models/common/Action;", "e", "i", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Grant {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String status;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final GrantType type;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Action action;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String channel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String customerId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String updatedAt;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String createdAt;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String expiresAt;

    public Grant(@e(name = "id") String id2, @e(name = "status") String status, @e(name = "type") GrantType type, @e(name = "action") Action action, @e(name = "channel") String channel, @e(name = "customer_id") String customerId, @e(name = "updated_at") String updatedAt, @e(name = "created_at") String createdAt, @e(name = "expires_at") String expiresAt) {
        s.i(id2, "id");
        s.i(status, "status");
        s.i(type, "type");
        s.i(action, "action");
        s.i(channel, "channel");
        s.i(customerId, "customerId");
        s.i(updatedAt, "updatedAt");
        s.i(createdAt, "createdAt");
        s.i(expiresAt, "expiresAt");
        this.id = id2;
        this.status = status;
        this.type = type;
        this.action = action;
        this.channel = channel;
        this.customerId = customerId;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final Grant copy(@e(name = "id") String id2, @e(name = "status") String status, @e(name = "type") GrantType type, @e(name = "action") Action action, @e(name = "channel") String channel, @e(name = "customer_id") String customerId, @e(name = "updated_at") String updatedAt, @e(name = "created_at") String createdAt, @e(name = "expires_at") String expiresAt) {
        s.i(id2, "id");
        s.i(status, "status");
        s.i(type, "type");
        s.i(action, "action");
        s.i(channel, "channel");
        s.i(customerId, "customerId");
        s.i(updatedAt, "updatedAt");
        s.i(createdAt, "createdAt");
        s.i(expiresAt, "expiresAt");
        return new Grant(id2, status, type, action, channel, customerId, updatedAt, createdAt, expiresAt);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getExpiresAt() {
        return this.expiresAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Grant)) {
            return false;
        }
        Grant grant = (Grant) other;
        return s.e(this.id, grant.id) && s.e(this.status, grant.status) && this.type == grant.type && s.e(this.action, grant.action) && s.e(this.channel, grant.channel) && s.e(this.customerId, grant.customerId) && s.e(this.updatedAt, grant.updatedAt) && s.e(this.createdAt, grant.createdAt) && s.e(this.expiresAt, grant.expiresAt);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final GrantType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + this.type.hashCode()) * 31) + this.action.hashCode()) * 31) + this.channel.hashCode()) * 31) + this.customerId.hashCode()) * 31) + this.updatedAt.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.expiresAt.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public String toString() {
        return "Grant(id=" + this.id + ", status=" + this.status + ", type=" + this.type + ", action=" + this.action + ", channel=" + this.channel + ", customerId=" + this.customerId + ", updatedAt=" + this.updatedAt + ", createdAt=" + this.createdAt + ", expiresAt=" + this.expiresAt + ")";
    }

    public /* synthetic */ Grant(String str, String str2, GrantType grantType, Action action, String str3, String str4, String str5, String str6, String str7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? GrantType.UNKNOWN : grantType, action, str3, str4, str5, str6, str7);
    }
}
