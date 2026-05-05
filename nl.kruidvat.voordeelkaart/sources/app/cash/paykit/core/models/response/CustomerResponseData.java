package app.cash.paykit.core.models.response;

import app.cash.paykit.core.models.common.Action;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlinx.datetime.Clock;
import kotlinx.datetime.Instant;
import ob.a;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: CustomerResponseData.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u000f\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0001\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ¨\u0001\u0010\u001e\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00072\b\b\u0003\u0010\u000b\u001a\u00020\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0003\u0010\u000e\u001a\u00020\u00072\b\b\u0003\u0010\u0010\u001a\u00020\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000f2\b\b\u0003\u0010\u0012\u001a\u00020\u000f2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0003\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00022\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u0010!R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b1\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b:\u0010/\u001a\u0004\b;\u0010!R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b0\u0010>R\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b6\u0010>R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b8\u0010@\u001a\u0004\b2\u0010AR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010)\u001a\u0004\b:\u0010*R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b=\u0010B\u001a\u0004\b?\u0010C¨\u0006D"}, d2 = {"Lapp/cash/paykit/core/models/response/CustomerResponseData;", "", "", "Lapp/cash/paykit/core/models/common/Action;", "actions", "Lapp/cash/paykit/core/models/response/AuthFlowTriggers;", "authFlowTriggers", "", "channel", "id", "Lapp/cash/paykit/core/models/response/Origin;", "origin", "Lapp/cash/paykit/core/models/response/RequesterProfile;", "requesterProfile", "status", "Lkotlinx/datetime/Instant;", "updatedAt", "createdAt", "expiresAt", "Lapp/cash/paykit/core/models/response/CustomerProfile;", "customerProfile", "Lapp/cash/paykit/core/models/response/Grant;", "grants", "Lob/a;", "referenceId", "<init>", "(Ljava/util/List;Lapp/cash/paykit/core/models/response/AuthFlowTriggers;Ljava/lang/String;Ljava/lang/String;Lapp/cash/paykit/core/models/response/Origin;Lapp/cash/paykit/core/models/response/RequesterProfile;Ljava/lang/String;Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lapp/cash/paykit/core/models/response/CustomerProfile;Ljava/util/List;Lob/a;)V", "", "n", "()Z", "copy", "(Ljava/util/List;Lapp/cash/paykit/core/models/response/AuthFlowTriggers;Ljava/lang/String;Ljava/lang/String;Lapp/cash/paykit/core/models/response/Origin;Lapp/cash/paykit/core/models/response/RequesterProfile;Ljava/lang/String;Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lapp/cash/paykit/core/models/response/CustomerProfile;Ljava/util/List;Lob/a;)Lapp/cash/paykit/core/models/response/CustomerResponseData;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lapp/cash/paykit/core/models/response/AuthFlowTriggers;", "()Lapp/cash/paykit/core/models/response/AuthFlowTriggers;", "c", "Ljava/lang/String;", "d", "h", "e", "Lapp/cash/paykit/core/models/response/Origin;", "i", "()Lapp/cash/paykit/core/models/response/Origin;", "f", "Lapp/cash/paykit/core/models/response/RequesterProfile;", "k", "()Lapp/cash/paykit/core/models/response/RequesterProfile;", "g", "l", "Lkotlinx/datetime/Instant;", "m", "()Lkotlinx/datetime/Instant;", "j", "Lapp/cash/paykit/core/models/response/CustomerProfile;", "()Lapp/cash/paykit/core/models/response/CustomerProfile;", "Lob/a;", "()Lob/a;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CustomerResponseData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Action> actions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final AuthFlowTriggers authFlowTriggers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String channel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Origin origin;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final RequesterProfile requesterProfile;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String status;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final Instant updatedAt;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final Instant createdAt;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final Instant expiresAt;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final CustomerProfile customerProfile;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Grant> grants;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final a referenceId;

    public CustomerResponseData(@e(name = "actions") List<Action> actions, @e(name = "auth_flow_triggers") AuthFlowTriggers authFlowTriggers, @e(name = "channel") String channel, @e(name = "id") String id2, @e(name = "origin") Origin origin, @e(name = "requester_profile") RequesterProfile requesterProfile, @e(name = "status") String status, @e(name = "updated_at") Instant updatedAt, @e(name = "created_at") Instant createdAt, @e(name = "expires_at") Instant expiresAt, @e(name = "customer_profile") CustomerProfile customerProfile, @e(name = "grants") List<Grant> list, @e(name = "reference_id") a aVar) {
        s.i(actions, "actions");
        s.i(channel, "channel");
        s.i(id2, "id");
        s.i(origin, "origin");
        s.i(status, "status");
        s.i(updatedAt, "updatedAt");
        s.i(createdAt, "createdAt");
        s.i(expiresAt, "expiresAt");
        this.actions = actions;
        this.authFlowTriggers = authFlowTriggers;
        this.channel = channel;
        this.id = id2;
        this.origin = origin;
        this.requesterProfile = requesterProfile;
        this.status = status;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.customerProfile = customerProfile;
        this.grants = list;
        this.referenceId = aVar;
    }

    public final List<Action> a() {
        return this.actions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AuthFlowTriggers getAuthFlowTriggers() {
        return this.authFlowTriggers;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    public final CustomerResponseData copy(@e(name = "actions") List<Action> actions, @e(name = "auth_flow_triggers") AuthFlowTriggers authFlowTriggers, @e(name = "channel") String channel, @e(name = "id") String id2, @e(name = "origin") Origin origin, @e(name = "requester_profile") RequesterProfile requesterProfile, @e(name = "status") String status, @e(name = "updated_at") Instant updatedAt, @e(name = "created_at") Instant createdAt, @e(name = "expires_at") Instant expiresAt, @e(name = "customer_profile") CustomerProfile customerProfile, @e(name = "grants") List<Grant> grants, @e(name = "reference_id") a referenceId) {
        s.i(actions, "actions");
        s.i(channel, "channel");
        s.i(id2, "id");
        s.i(origin, "origin");
        s.i(status, "status");
        s.i(updatedAt, "updatedAt");
        s.i(createdAt, "createdAt");
        s.i(expiresAt, "expiresAt");
        return new CustomerResponseData(actions, authFlowTriggers, channel, id2, origin, requesterProfile, status, updatedAt, createdAt, expiresAt, customerProfile, grants, referenceId);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Instant getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CustomerProfile getCustomerProfile() {
        return this.customerProfile;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerResponseData)) {
            return false;
        }
        CustomerResponseData customerResponseData = (CustomerResponseData) other;
        return s.e(this.actions, customerResponseData.actions) && s.e(this.authFlowTriggers, customerResponseData.authFlowTriggers) && s.e(this.channel, customerResponseData.channel) && s.e(this.id, customerResponseData.id) && s.e(this.origin, customerResponseData.origin) && s.e(this.requesterProfile, customerResponseData.requesterProfile) && s.e(this.status, customerResponseData.status) && s.e(this.updatedAt, customerResponseData.updatedAt) && s.e(this.createdAt, customerResponseData.createdAt) && s.e(this.expiresAt, customerResponseData.expiresAt) && s.e(this.customerProfile, customerResponseData.customerProfile) && s.e(this.grants, customerResponseData.grants) && s.e(this.referenceId, customerResponseData.referenceId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Instant getExpiresAt() {
        return this.expiresAt;
    }

    public final List<Grant> g() {
        return this.grants;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = this.actions.hashCode() * 31;
        AuthFlowTriggers authFlowTriggers = this.authFlowTriggers;
        int iHashCode2 = (((((((iHashCode + (authFlowTriggers == null ? 0 : authFlowTriggers.hashCode())) * 31) + this.channel.hashCode()) * 31) + this.id.hashCode()) * 31) + this.origin.hashCode()) * 31;
        RequesterProfile requesterProfile = this.requesterProfile;
        int iHashCode3 = (((((((((iHashCode2 + (requesterProfile == null ? 0 : requesterProfile.hashCode())) * 31) + this.status.hashCode()) * 31) + this.updatedAt.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.expiresAt.hashCode()) * 31;
        CustomerProfile customerProfile = this.customerProfile;
        int iHashCode4 = (iHashCode3 + (customerProfile == null ? 0 : customerProfile.hashCode())) * 31;
        List<Grant> list = this.grants;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        a aVar = this.referenceId;
        return iHashCode5 + (aVar != null ? aVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Origin getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final a getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final RequesterProfile getRequesterProfile() {
        return this.requesterProfile;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Instant getUpdatedAt() {
        return this.updatedAt;
    }

    public final boolean n() {
        Instant instantD;
        Instant instantNow = Clock.System.INSTANCE.now();
        AuthFlowTriggers authFlowTriggers = this.authFlowTriggers;
        return (authFlowTriggers == null || (instantD = authFlowTriggers.getRefreshesAt()) == null || instantNow.compareTo(instantD) <= 0) ? false : true;
    }

    public String toString() {
        return "CustomerResponseData(actions=" + this.actions + ", authFlowTriggers=" + this.authFlowTriggers + ", channel=" + this.channel + ", id=" + this.id + ", origin=" + this.origin + ", requesterProfile=" + this.requesterProfile + ", status=" + this.status + ", updatedAt=" + this.updatedAt + ", createdAt=" + this.createdAt + ", expiresAt=" + this.expiresAt + ", customerProfile=" + this.customerProfile + ", grants=" + this.grants + ", referenceId=" + this.referenceId + ")";
    }
}
