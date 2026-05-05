package app.cash.paykit.core.models.request;

import app.cash.paykit.core.models.common.Action;
import com.adyen.threeds2.R;
import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.s;
import ob.a;
import p10.f;
import p10.i;
import p10.n;
import p10.q;
import p10.t;
import q10.c;

/* JADX INFO: renamed from: app.cash.paykit.core.models.request.CustomerRequestDataJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: CustomerRequestDataJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001b¨\u0006\""}, d2 = {"Lapp/cash/paykit/core/models/request/CustomerRequestDataJsonAdapter;", "Lp10/f;", "Lapp/cash/paykit/core/models/request/CustomerRequestData;", "Lp10/q;", "moshi", "<init>", "(Lp10/q;)V", "", "toString", "()Ljava/lang/String;", "Lp10/i;", "reader", "i", "(Lp10/i;)Lapp/cash/paykit/core/models/request/CustomerRequestData;", "Lp10/n;", "writer", "value_", "Ll30/j0;", "j", "(Lp10/n;Lapp/cash/paykit/core/models/request/CustomerRequestData;)V", "Lp10/i$a;", "a", "Lp10/i$a;", "options", "", "Lapp/cash/paykit/core/models/common/Action;", "b", "Lp10/f;", "listOfActionAdapter", "c", "nullableStringAdapter", "Lob/a;", "d", "nullablePiiStringAdapter", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GeneratedJsonAdapter extends f<CustomerRequestData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i.a options;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f<List<Action>> listOfActionAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f<String> nullableStringAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f<a> nullablePiiStringAdapter;

    public GeneratedJsonAdapter(q moshi) {
        s.i(moshi, "moshi");
        i.a aVarA = i.a.a("actions", "channel", "redirect_url", "reference_id");
        s.h(aVarA, "of(\"actions\", \"channel\",…ect_url\", \"reference_id\")");
        this.options = aVarA;
        f<List<Action>> fVarF = moshi.f(t.j(List.class, Action.class), a1.d(), "actions");
        s.h(fVarF, "moshi.adapter(Types.newP…tySet(),\n      \"actions\")");
        this.listOfActionAdapter = fVarF;
        f<String> fVarF2 = moshi.f(String.class, a1.d(), "channel");
        s.h(fVarF2, "moshi.adapter(String::cl…   emptySet(), \"channel\")");
        this.nullableStringAdapter = fVarF2;
        f<a> fVarF3 = moshi.f(a.class, a1.d(), "redirectUri");
        s.h(fVarF3, "moshi.adapter(PiiString:…mptySet(), \"redirectUri\")");
        this.nullablePiiStringAdapter = fVarF3;
    }

    @Override // p10.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public CustomerRequestData b(i reader) throws IOException {
        s.i(reader, "reader");
        reader.f();
        List<Action> listB = null;
        String strB = null;
        a aVarB = null;
        a aVarB2 = null;
        while (reader.s()) {
            int iN0 = reader.n0(this.options);
            if (iN0 == -1) {
                reader.p0();
                reader.r0();
            } else if (iN0 == 0) {
                listB = this.listOfActionAdapter.b(reader);
                if (listB == null) {
                    JsonDataException jsonDataExceptionW = c.w("actions", "actions", reader);
                    s.h(jsonDataExceptionW, "unexpectedNull(\"actions\"…       \"actions\", reader)");
                    throw jsonDataExceptionW;
                }
            } else if (iN0 == 1) {
                strB = this.nullableStringAdapter.b(reader);
            } else if (iN0 == 2) {
                aVarB = this.nullablePiiStringAdapter.b(reader);
            } else if (iN0 == 3) {
                aVarB2 = this.nullablePiiStringAdapter.b(reader);
            }
        }
        reader.k();
        if (listB != null) {
            return new CustomerRequestData(listB, strB, aVarB, aVarB2);
        }
        JsonDataException jsonDataExceptionN = c.n("actions", "actions", reader);
        s.h(jsonDataExceptionN, "missingProperty(\"actions\", \"actions\", reader)");
        throw jsonDataExceptionN;
    }

    @Override // p10.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(n writer, CustomerRequestData value_) throws IOException {
        s.i(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.u("actions");
        this.listOfActionAdapter.h(writer, value_.a());
        writer.u("channel");
        this.nullableStringAdapter.h(writer, value_.getChannel());
        writer.u("redirect_url");
        this.nullablePiiStringAdapter.h(writer, value_.getRedirectUri());
        writer.u("reference_id");
        this.nullablePiiStringAdapter.h(writer, value_.getReferenceId());
        writer.s();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("CustomerRequestData");
        sb2.append(')');
        String string = sb2.toString();
        s.h(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
