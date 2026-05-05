package app.cash.paykit.core.models.response;

import app.cash.paykit.core.models.common.Action;
import com.adyen.threeds2.R;
import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.s;
import kotlinx.datetime.Instant;
import ob.a;
import p10.f;
import p10.i;
import p10.n;
import p10.q;
import p10.t;
import q10.c;

/* JADX INFO: renamed from: app.cash.paykit.core.models.response.CustomerResponseDataJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: CustomerResponseDataJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001bR\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001bR\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001bR\"\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020.\u0018\u00010\u00180\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001b¨\u00062"}, d2 = {"Lapp/cash/paykit/core/models/response/CustomerResponseDataJsonAdapter;", "Lp10/f;", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "Lp10/q;", "moshi", "<init>", "(Lp10/q;)V", "", "toString", "()Ljava/lang/String;", "Lp10/i;", "reader", "i", "(Lp10/i;)Lapp/cash/paykit/core/models/response/CustomerResponseData;", "Lp10/n;", "writer", "value_", "Ll30/j0;", "j", "(Lp10/n;Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "Lp10/i$a;", "a", "Lp10/i$a;", "options", "", "Lapp/cash/paykit/core/models/common/Action;", "b", "Lp10/f;", "listOfActionAdapter", "Lapp/cash/paykit/core/models/response/AuthFlowTriggers;", "c", "nullableAuthFlowTriggersAdapter", "d", "stringAdapter", "Lapp/cash/paykit/core/models/response/Origin;", "e", "originAdapter", "Lapp/cash/paykit/core/models/response/RequesterProfile;", "f", "nullableRequesterProfileAdapter", "Lkotlinx/datetime/Instant;", "g", "instantAdapter", "Lapp/cash/paykit/core/models/response/CustomerProfile;", "h", "nullableCustomerProfileAdapter", "Lapp/cash/paykit/core/models/response/Grant;", "nullableListOfGrantAdapter", "Lob/a;", "nullablePiiStringAdapter", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GeneratedJsonAdapter extends f<CustomerResponseData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i.a options;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f<List<Action>> listOfActionAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f<AuthFlowTriggers> nullableAuthFlowTriggersAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f<String> stringAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f<Origin> originAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final f<RequesterProfile> nullableRequesterProfileAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final f<Instant> instantAdapter;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final f<CustomerProfile> nullableCustomerProfileAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f<List<Grant>> nullableListOfGrantAdapter;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final f<a> nullablePiiStringAdapter;

    public GeneratedJsonAdapter(q moshi) {
        s.i(moshi, "moshi");
        i.a aVarA = i.a.a("actions", "auth_flow_triggers", "channel", "id", "origin", "requester_profile", "status", "updated_at", "created_at", "expires_at", "customer_profile", "grants", "reference_id");
        s.h(aVarA, "of(\"actions\", \"auth_flow…\"grants\", \"reference_id\")");
        this.options = aVarA;
        f<List<Action>> fVarF = moshi.f(t.j(List.class, Action.class), a1.d(), "actions");
        s.h(fVarF, "moshi.adapter(Types.newP…tySet(),\n      \"actions\")");
        this.listOfActionAdapter = fVarF;
        f<AuthFlowTriggers> fVarF2 = moshi.f(AuthFlowTriggers.class, a1.d(), "authFlowTriggers");
        s.h(fVarF2, "moshi.adapter(AuthFlowTr…et(), \"authFlowTriggers\")");
        this.nullableAuthFlowTriggersAdapter = fVarF2;
        f<String> fVarF3 = moshi.f(String.class, a1.d(), "channel");
        s.h(fVarF3, "moshi.adapter(String::cl…tySet(),\n      \"channel\")");
        this.stringAdapter = fVarF3;
        f<Origin> fVarF4 = moshi.f(Origin.class, a1.d(), "origin");
        s.h(fVarF4, "moshi.adapter(Origin::cl…ptySet(),\n      \"origin\")");
        this.originAdapter = fVarF4;
        f<RequesterProfile> fVarF5 = moshi.f(RequesterProfile.class, a1.d(), "requesterProfile");
        s.h(fVarF5, "moshi.adapter(RequesterP…et(), \"requesterProfile\")");
        this.nullableRequesterProfileAdapter = fVarF5;
        f<Instant> fVarF6 = moshi.f(Instant.class, a1.d(), "updatedAt");
        s.h(fVarF6, "moshi.adapter(Instant::c…Set(),\n      \"updatedAt\")");
        this.instantAdapter = fVarF6;
        f<CustomerProfile> fVarF7 = moshi.f(CustomerProfile.class, a1.d(), "customerProfile");
        s.h(fVarF7, "moshi.adapter(CustomerPr…Set(), \"customerProfile\")");
        this.nullableCustomerProfileAdapter = fVarF7;
        f<List<Grant>> fVarF8 = moshi.f(t.j(List.class, Grant.class), a1.d(), "grants");
        s.h(fVarF8, "moshi.adapter(Types.newP…ptySet(),\n      \"grants\")");
        this.nullableListOfGrantAdapter = fVarF8;
        f<a> fVarF9 = moshi.f(a.class, a1.d(), "referenceId");
        s.h(fVarF9, "moshi.adapter(PiiString:…mptySet(), \"referenceId\")");
        this.nullablePiiStringAdapter = fVarF9;
    }

    @Override // p10.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public CustomerResponseData b(i reader) throws IOException {
        s.i(reader, "reader");
        reader.f();
        List<Action> listB = null;
        AuthFlowTriggers authFlowTriggersB = null;
        String strB = null;
        String strB2 = null;
        Origin originB = null;
        RequesterProfile requesterProfileB = null;
        String strB3 = null;
        Instant instantB = null;
        Instant instantB2 = null;
        Instant instantB3 = null;
        CustomerProfile customerProfileB = null;
        List<Grant> listB2 = null;
        a aVarB = null;
        while (true) {
            List<Action> list = listB;
            AuthFlowTriggers authFlowTriggers = authFlowTriggersB;
            String str = strB;
            String str2 = strB2;
            Origin origin = originB;
            RequesterProfile requesterProfile = requesterProfileB;
            String str3 = strB3;
            Instant instant = instantB;
            Instant instant2 = instantB2;
            if (!reader.s()) {
                Instant instant3 = instantB3;
                reader.k();
                if (list == null) {
                    JsonDataException jsonDataExceptionN = c.n("actions", "actions", reader);
                    s.h(jsonDataExceptionN, "missingProperty(\"actions\", \"actions\", reader)");
                    throw jsonDataExceptionN;
                }
                if (str == null) {
                    JsonDataException jsonDataExceptionN2 = c.n("channel", "channel", reader);
                    s.h(jsonDataExceptionN2, "missingProperty(\"channel\", \"channel\", reader)");
                    throw jsonDataExceptionN2;
                }
                if (str2 == null) {
                    JsonDataException jsonDataExceptionN3 = c.n("id", "id", reader);
                    s.h(jsonDataExceptionN3, "missingProperty(\"id\", \"id\", reader)");
                    throw jsonDataExceptionN3;
                }
                if (origin == null) {
                    JsonDataException jsonDataExceptionN4 = c.n("origin", "origin", reader);
                    s.h(jsonDataExceptionN4, "missingProperty(\"origin\", \"origin\", reader)");
                    throw jsonDataExceptionN4;
                }
                if (str3 == null) {
                    JsonDataException jsonDataExceptionN5 = c.n("status", "status", reader);
                    s.h(jsonDataExceptionN5, "missingProperty(\"status\", \"status\", reader)");
                    throw jsonDataExceptionN5;
                }
                if (instant == null) {
                    JsonDataException jsonDataExceptionN6 = c.n("updatedAt", "updated_at", reader);
                    s.h(jsonDataExceptionN6, "missingProperty(\"updatedAt\", \"updated_at\", reader)");
                    throw jsonDataExceptionN6;
                }
                if (instant2 == null) {
                    JsonDataException jsonDataExceptionN7 = c.n("createdAt", "created_at", reader);
                    s.h(jsonDataExceptionN7, "missingProperty(\"createdAt\", \"created_at\", reader)");
                    throw jsonDataExceptionN7;
                }
                if (instant3 != null) {
                    return new CustomerResponseData(list, authFlowTriggers, str, str2, origin, requesterProfile, str3, instant, instant2, instant3, customerProfileB, listB2, aVarB);
                }
                JsonDataException jsonDataExceptionN8 = c.n("expiresAt", "expires_at", reader);
                s.h(jsonDataExceptionN8, "missingProperty(\"expiresAt\", \"expires_at\", reader)");
                throw jsonDataExceptionN8;
            }
            Instant instant4 = instantB3;
            switch (reader.n0(this.options)) {
                case -1:
                    reader.p0();
                    reader.r0();
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                case 0:
                    listB = this.listOfActionAdapter.b(reader);
                    if (listB == null) {
                        JsonDataException jsonDataExceptionW = c.w("actions", "actions", reader);
                        s.h(jsonDataExceptionW, "unexpectedNull(\"actions\"…       \"actions\", reader)");
                        throw jsonDataExceptionW;
                    }
                    instantB3 = instant4;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                    break;
                case 1:
                    authFlowTriggersB = this.nullableAuthFlowTriggersAdapter.b(reader);
                    instantB3 = instant4;
                    listB = list;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                case 2:
                    strB = this.stringAdapter.b(reader);
                    if (strB == null) {
                        JsonDataException jsonDataExceptionW2 = c.w("channel", "channel", reader);
                        s.h(jsonDataExceptionW2, "unexpectedNull(\"channel\"…       \"channel\", reader)");
                        throw jsonDataExceptionW2;
                    }
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                    break;
                case 3:
                    strB2 = this.stringAdapter.b(reader);
                    if (strB2 == null) {
                        JsonDataException jsonDataExceptionW3 = c.w("id", "id", reader);
                        s.h(jsonDataExceptionW3, "unexpectedNull(\"id\", \"id\", reader)");
                        throw jsonDataExceptionW3;
                    }
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                    break;
                case 4:
                    originB = this.originAdapter.b(reader);
                    if (originB == null) {
                        JsonDataException jsonDataExceptionW4 = c.w("origin", "origin", reader);
                        s.h(jsonDataExceptionW4, "unexpectedNull(\"origin\",…        \"origin\", reader)");
                        throw jsonDataExceptionW4;
                    }
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                    break;
                case 5:
                    requesterProfileB = this.nullableRequesterProfileAdapter.b(reader);
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                case 6:
                    strB3 = this.stringAdapter.b(reader);
                    if (strB3 == null) {
                        JsonDataException jsonDataExceptionW5 = c.w("status", "status", reader);
                        s.h(jsonDataExceptionW5, "unexpectedNull(\"status\",…        \"status\", reader)");
                        throw jsonDataExceptionW5;
                    }
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                    break;
                case 7:
                    instantB = this.instantAdapter.b(reader);
                    if (instantB == null) {
                        JsonDataException jsonDataExceptionW6 = c.w("updatedAt", "updated_at", reader);
                        s.h(jsonDataExceptionW6, "unexpectedNull(\"updatedA…    \"updated_at\", reader)");
                        throw jsonDataExceptionW6;
                    }
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB2 = instant2;
                    break;
                    break;
                case 8:
                    instantB2 = this.instantAdapter.b(reader);
                    if (instantB2 == null) {
                        JsonDataException jsonDataExceptionW7 = c.w("createdAt", "created_at", reader);
                        s.h(jsonDataExceptionW7, "unexpectedNull(\"createdA…    \"created_at\", reader)");
                        throw jsonDataExceptionW7;
                    }
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    break;
                    break;
                case 9:
                    instantB3 = this.instantAdapter.b(reader);
                    if (instantB3 == null) {
                        JsonDataException jsonDataExceptionW8 = c.w("expiresAt", "expires_at", reader);
                        s.h(jsonDataExceptionW8, "unexpectedNull(\"expiresA…    \"expires_at\", reader)");
                        throw jsonDataExceptionW8;
                    }
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                case 10:
                    customerProfileB = this.nullableCustomerProfileAdapter.b(reader);
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                case 11:
                    listB2 = this.nullableListOfGrantAdapter.b(reader);
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                case 12:
                    aVarB = this.nullablePiiStringAdapter.b(reader);
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
                default:
                    instantB3 = instant4;
                    listB = list;
                    authFlowTriggersB = authFlowTriggers;
                    strB = str;
                    strB2 = str2;
                    originB = origin;
                    requesterProfileB = requesterProfile;
                    strB3 = str3;
                    instantB = instant;
                    instantB2 = instant2;
                    break;
            }
        }
    }

    @Override // p10.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(n writer, CustomerResponseData value_) throws IOException {
        s.i(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.u("actions");
        this.listOfActionAdapter.h(writer, value_.a());
        writer.u("auth_flow_triggers");
        this.nullableAuthFlowTriggersAdapter.h(writer, value_.getAuthFlowTriggers());
        writer.u("channel");
        this.stringAdapter.h(writer, value_.getChannel());
        writer.u("id");
        this.stringAdapter.h(writer, value_.getId());
        writer.u("origin");
        this.originAdapter.h(writer, value_.getOrigin());
        writer.u("requester_profile");
        this.nullableRequesterProfileAdapter.h(writer, value_.getRequesterProfile());
        writer.u("status");
        this.stringAdapter.h(writer, value_.getStatus());
        writer.u("updated_at");
        this.instantAdapter.h(writer, value_.getUpdatedAt());
        writer.u("created_at");
        this.instantAdapter.h(writer, value_.getCreatedAt());
        writer.u("expires_at");
        this.instantAdapter.h(writer, value_.getExpiresAt());
        writer.u("customer_profile");
        this.nullableCustomerProfileAdapter.h(writer, value_.getCustomerProfile());
        writer.u("grants");
        this.nullableListOfGrantAdapter.h(writer, value_.g());
        writer.u("reference_id");
        this.nullablePiiStringAdapter.h(writer, value_.getReferenceId());
        writer.s();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(42);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("CustomerResponseData");
        sb2.append(')');
        String string = sb2.toString();
        s.h(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
