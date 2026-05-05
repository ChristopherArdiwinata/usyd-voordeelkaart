package app.cash.paykit.core.models.request;

import app.cash.paykit.core.models.common.Action;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ob.a;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: CustomerRequestData.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJD\u0010\f\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001e¨\u0006 "}, d2 = {"Lapp/cash/paykit/core/models/request/CustomerRequestData;", "", "", "Lapp/cash/paykit/core/models/common/Action;", "actions", "", "channel", "Lob/a;", "redirectUri", "referenceId", "<init>", "(Ljava/util/List;Ljava/lang/String;Lob/a;Lob/a;)V", "copy", "(Ljava/util/List;Ljava/lang/String;Lob/a;Lob/a;)Lapp/cash/paykit/core/models/request/CustomerRequestData;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "c", "Lob/a;", "()Lob/a;", "d", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CustomerRequestData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Action> actions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String channel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final a redirectUri;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final a referenceId;

    public CustomerRequestData(@e(name = "actions") List<Action> actions, @e(name = "channel") String str, @e(name = "redirect_url") a aVar, @e(name = "reference_id") a aVar2) {
        s.i(actions, "actions");
        this.actions = actions;
        this.channel = str;
        this.redirectUri = aVar;
        this.referenceId = aVar2;
    }

    public final List<Action> a() {
        return this.actions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getRedirectUri() {
        return this.redirectUri;
    }

    public final CustomerRequestData copy(@e(name = "actions") List<Action> actions, @e(name = "channel") String channel, @e(name = "redirect_url") a redirectUri, @e(name = "reference_id") a referenceId) {
        s.i(actions, "actions");
        return new CustomerRequestData(actions, channel, redirectUri, referenceId);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getReferenceId() {
        return this.referenceId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerRequestData)) {
            return false;
        }
        CustomerRequestData customerRequestData = (CustomerRequestData) other;
        return s.e(this.actions, customerRequestData.actions) && s.e(this.channel, customerRequestData.channel) && s.e(this.redirectUri, customerRequestData.redirectUri) && s.e(this.referenceId, customerRequestData.referenceId);
    }

    public int hashCode() {
        int iHashCode = this.actions.hashCode() * 31;
        String str = this.channel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        a aVar = this.redirectUri;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a aVar2 = this.referenceId;
        return iHashCode3 + (aVar2 != null ? aVar2.hashCode() : 0);
    }

    public String toString() {
        return "CustomerRequestData(actions=" + this.actions + ", channel=" + this.channel + ", redirectUri=" + this.redirectUri + ", referenceId=" + this.referenceId + ")";
    }
}
