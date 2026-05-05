package app.cash.paykit.core.models.analytics;

import com.adyen.threeds2.R;
import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.s;
import p10.f;
import p10.i;
import p10.n;
import p10.q;
import q10.c;

/* JADX INFO: renamed from: app.cash.paykit.core.models.analytics.EventStream2EventJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: EventStream2EventJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Lapp/cash/paykit/core/models/analytics/EventStream2EventJsonAdapter;", "Lp10/f;", "Lapp/cash/paykit/core/models/analytics/EventStream2Event;", "Lp10/q;", "moshi", "<init>", "(Lp10/q;)V", "", "toString", "()Ljava/lang/String;", "Lp10/i;", "reader", "i", "(Lp10/i;)Lapp/cash/paykit/core/models/analytics/EventStream2Event;", "Lp10/n;", "writer", "value_", "Ll30/j0;", "j", "(Lp10/n;Lapp/cash/paykit/core/models/analytics/EventStream2Event;)V", "Lp10/i$a;", "a", "Lp10/i$a;", "options", "b", "Lp10/f;", "stringAdapter", "", "c", "longAdapter", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GeneratedJsonAdapter extends f<EventStream2Event> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i.a options;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f<String> stringAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f<Long> longAdapter;

    public GeneratedJsonAdapter(q moshi) {
        s.i(moshi, "moshi");
        i.a aVarA = i.a.a("app_name", "catalog_name", "json_data", "recorded_at_usec", "uuid");
        s.h(aVarA, "of(\"app_name\", \"catalog_…ecorded_at_usec\", \"uuid\")");
        this.options = aVarA;
        f<String> fVarF = moshi.f(String.class, a1.d(), "appName");
        s.h(fVarF, "moshi.adapter(String::cl…tySet(),\n      \"appName\")");
        this.stringAdapter = fVarF;
        f<Long> fVarF2 = moshi.f(Long.TYPE, a1.d(), "recordedAt");
        s.h(fVarF2, "moshi.adapter(Long::clas…et(),\n      \"recordedAt\")");
        this.longAdapter = fVarF2;
    }

    @Override // p10.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public EventStream2Event b(i reader) throws IOException {
        s.i(reader, "reader");
        reader.f();
        Long lB = null;
        String strB = null;
        String strB2 = null;
        String strB3 = null;
        String strB4 = null;
        while (true) {
            Long l11 = lB;
            if (!reader.s()) {
                String str = strB;
                reader.k();
                if (str == null) {
                    JsonDataException jsonDataExceptionN = c.n("appName", "app_name", reader);
                    s.h(jsonDataExceptionN, "missingProperty(\"appName\", \"app_name\", reader)");
                    throw jsonDataExceptionN;
                }
                if (strB2 == null) {
                    JsonDataException jsonDataExceptionN2 = c.n("catalogName", "catalog_name", reader);
                    s.h(jsonDataExceptionN2, "missingProperty(\"catalog…ame\",\n            reader)");
                    throw jsonDataExceptionN2;
                }
                if (strB3 == null) {
                    JsonDataException jsonDataExceptionN3 = c.n("jsonData", "json_data", reader);
                    s.h(jsonDataExceptionN3, "missingProperty(\"jsonData\", \"json_data\", reader)");
                    throw jsonDataExceptionN3;
                }
                if (l11 == null) {
                    JsonDataException jsonDataExceptionN4 = c.n("recordedAt", "recorded_at_usec", reader);
                    s.h(jsonDataExceptionN4, "missingProperty(\"recorde…sec\",\n            reader)");
                    throw jsonDataExceptionN4;
                }
                long jLongValue = l11.longValue();
                if (strB4 != null) {
                    return new EventStream2Event(str, strB2, strB3, jLongValue, strB4);
                }
                JsonDataException jsonDataExceptionN5 = c.n("uuid", "uuid", reader);
                s.h(jsonDataExceptionN5, "missingProperty(\"uuid\", \"uuid\", reader)");
                throw jsonDataExceptionN5;
            }
            int iN0 = reader.n0(this.options);
            String str2 = strB;
            if (iN0 == -1) {
                reader.p0();
                reader.r0();
            } else if (iN0 == 0) {
                strB = this.stringAdapter.b(reader);
                if (strB == null) {
                    JsonDataException jsonDataExceptionW = c.w("appName", "app_name", reader);
                    s.h(jsonDataExceptionW, "unexpectedNull(\"appName\"…      \"app_name\", reader)");
                    throw jsonDataExceptionW;
                }
                lB = l11;
            } else if (iN0 == 1) {
                strB2 = this.stringAdapter.b(reader);
                if (strB2 == null) {
                    JsonDataException jsonDataExceptionW2 = c.w("catalogName", "catalog_name", reader);
                    s.h(jsonDataExceptionW2, "unexpectedNull(\"catalogN…, \"catalog_name\", reader)");
                    throw jsonDataExceptionW2;
                }
            } else if (iN0 == 2) {
                strB3 = this.stringAdapter.b(reader);
                if (strB3 == null) {
                    JsonDataException jsonDataExceptionW3 = c.w("jsonData", "json_data", reader);
                    s.h(jsonDataExceptionW3, "unexpectedNull(\"jsonData…     \"json_data\", reader)");
                    throw jsonDataExceptionW3;
                }
            } else if (iN0 == 3) {
                lB = this.longAdapter.b(reader);
                if (lB == null) {
                    JsonDataException jsonDataExceptionW4 = c.w("recordedAt", "recorded_at_usec", reader);
                    s.h(jsonDataExceptionW4, "unexpectedNull(\"recorded…ecorded_at_usec\", reader)");
                    throw jsonDataExceptionW4;
                }
                strB = str2;
            } else if (iN0 == 4 && (strB4 = this.stringAdapter.b(reader)) == null) {
                JsonDataException jsonDataExceptionW5 = c.w("uuid", "uuid", reader);
                s.h(jsonDataExceptionW5, "unexpectedNull(\"uuid\", \"uuid\",\n            reader)");
                throw jsonDataExceptionW5;
            }
            lB = l11;
            strB = str2;
        }
    }

    @Override // p10.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(n writer, EventStream2Event value_) throws IOException {
        s.i(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.u("app_name");
        this.stringAdapter.h(writer, value_.getAppName());
        writer.u("catalog_name");
        this.stringAdapter.h(writer, value_.getCatalogName());
        writer.u("json_data");
        this.stringAdapter.h(writer, value_.getJsonData());
        writer.u("recorded_at_usec");
        this.longAdapter.h(writer, Long.valueOf(value_.getRecordedAt()));
        writer.u("uuid");
        this.stringAdapter.h(writer, value_.getUuid());
        writer.s();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(39);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("EventStream2Event");
        sb2.append(')');
        String string = sb2.toString();
        s.h(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
