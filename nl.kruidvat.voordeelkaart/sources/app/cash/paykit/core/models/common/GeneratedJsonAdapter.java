package app.cash.paykit.core.models.common;

import com.adyen.threeds2.R;
import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.s;
import ob.a;
import p10.f;
import p10.i;
import p10.n;
import p10.q;
import q10.c;

/* JADX INFO: renamed from: app.cash.paykit.core.models.common.ActionJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: ActionJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lapp/cash/paykit/core/models/common/ActionJsonAdapter;", "Lp10/f;", "Lapp/cash/paykit/core/models/common/Action;", "Lp10/q;", "moshi", "<init>", "(Lp10/q;)V", "", "toString", "()Ljava/lang/String;", "Lp10/i;", "reader", "i", "(Lp10/i;)Lapp/cash/paykit/core/models/common/Action;", "Lp10/n;", "writer", "value_", "Ll30/j0;", "j", "(Lp10/n;Lapp/cash/paykit/core/models/common/Action;)V", "Lp10/i$a;", "a", "Lp10/i$a;", "options", "", "b", "Lp10/f;", "nullableIntAdapter", "c", "nullableStringAdapter", "d", "stringAdapter", "Lob/a;", "e", "nullablePiiStringAdapter", "Ljava/lang/reflect/Constructor;", "f", "Ljava/lang/reflect/Constructor;", "constructorRef", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GeneratedJsonAdapter extends f<Action> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i.a options;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f<Integer> nullableIntAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f<String> nullableStringAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f<String> stringAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f<a> nullablePiiStringAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private volatile Constructor<Action> constructorRef;

    public GeneratedJsonAdapter(q moshi) {
        s.i(moshi, "moshi");
        i.a aVarA = i.a.a("amount", "currency", "scope_id", "type", "account_reference_id");
        s.h(aVarA, "of(\"amount\", \"currency\",…, \"account_reference_id\")");
        this.options = aVarA;
        f<Integer> fVarF = moshi.f(Integer.class, a1.d(), "amount_cents");
        s.h(fVarF, "moshi.adapter(Int::class…ptySet(), \"amount_cents\")");
        this.nullableIntAdapter = fVarF;
        f<String> fVarF2 = moshi.f(String.class, a1.d(), "currency");
        s.h(fVarF2, "moshi.adapter(String::cl…  emptySet(), \"currency\")");
        this.nullableStringAdapter = fVarF2;
        f<String> fVarF3 = moshi.f(String.class, a1.d(), "scopeId");
        s.h(fVarF3, "moshi.adapter(String::cl…tySet(),\n      \"scopeId\")");
        this.stringAdapter = fVarF3;
        f<a> fVarF4 = moshi.f(a.class, a1.d(), "accountReferenceId");
        s.h(fVarF4, "moshi.adapter(PiiString:…(), \"accountReferenceId\")");
        this.nullablePiiStringAdapter = fVarF4;
    }

    @Override // p10.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Action b(i reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        s.i(reader, "reader");
        reader.f();
        Integer numB = null;
        String strB = null;
        String strB2 = null;
        String strB3 = null;
        a aVarB = null;
        int i11 = -1;
        while (reader.s()) {
            int iN0 = reader.n0(this.options);
            if (iN0 == -1) {
                reader.p0();
                reader.r0();
            } else if (iN0 == 0) {
                numB = this.nullableIntAdapter.b(reader);
                i11 &= -2;
            } else if (iN0 == 1) {
                strB = this.nullableStringAdapter.b(reader);
                i11 &= -3;
            } else if (iN0 == 2) {
                strB2 = this.stringAdapter.b(reader);
                if (strB2 == null) {
                    JsonDataException jsonDataExceptionW = c.w("scopeId", "scope_id", reader);
                    s.h(jsonDataExceptionW, "unexpectedNull(\"scopeId\"…      \"scope_id\", reader)");
                    throw jsonDataExceptionW;
                }
            } else if (iN0 == 3) {
                strB3 = this.stringAdapter.b(reader);
                if (strB3 == null) {
                    JsonDataException jsonDataExceptionW2 = c.w("type", "type", reader);
                    s.h(jsonDataExceptionW2, "unexpectedNull(\"type\", \"type\",\n            reader)");
                    throw jsonDataExceptionW2;
                }
            } else if (iN0 == 4) {
                aVarB = this.nullablePiiStringAdapter.b(reader);
                i11 &= -17;
            }
        }
        reader.k();
        if (i11 == -20) {
            a aVar = aVarB;
            String str = strB3;
            String str2 = strB2;
            String str3 = strB;
            Integer num = numB;
            if (str2 == null) {
                JsonDataException jsonDataExceptionN = c.n("scopeId", "scope_id", reader);
                s.h(jsonDataExceptionN, "missingProperty(\"scopeId\", \"scope_id\", reader)");
                throw jsonDataExceptionN;
            }
            if (str != null) {
                return new Action(num, str3, str2, str, aVar);
            }
            JsonDataException jsonDataExceptionN2 = c.n("type", "type", reader);
            s.h(jsonDataExceptionN2, "missingProperty(\"type\", \"type\", reader)");
            throw jsonDataExceptionN2;
        }
        a aVar2 = aVarB;
        String str4 = strB3;
        String str5 = strB2;
        String str6 = strB;
        Integer num2 = numB;
        Constructor<Action> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = Action.class.getDeclaredConstructor(Integer.class, String.class, String.class, String.class, a.class, Integer.TYPE, c.f62320c);
            this.constructorRef = declaredConstructor;
            s.h(declaredConstructor, "Action::class.java.getDe…his.constructorRef = it }");
        }
        Constructor<Action> constructor = declaredConstructor;
        if (str5 == null) {
            JsonDataException jsonDataExceptionN3 = c.n("scopeId", "scope_id", reader);
            s.h(jsonDataExceptionN3, "missingProperty(\"scopeId\", \"scope_id\", reader)");
            throw jsonDataExceptionN3;
        }
        if (str4 != null) {
            Action actionNewInstance = constructor.newInstance(num2, str6, str5, str4, aVar2, Integer.valueOf(i11), null);
            s.h(actionNewInstance, "localConstructor.newInst…torMarker */ null\n      )");
            return actionNewInstance;
        }
        JsonDataException jsonDataExceptionN4 = c.n("type", "type", reader);
        s.h(jsonDataExceptionN4, "missingProperty(\"type\", \"type\", reader)");
        throw jsonDataExceptionN4;
    }

    @Override // p10.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(n writer, Action value_) throws IOException {
        s.i(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.u("amount");
        this.nullableIntAdapter.h(writer, value_.getAmount_cents());
        writer.u("currency");
        this.nullableStringAdapter.h(writer, value_.getCurrency());
        writer.u("scope_id");
        this.stringAdapter.h(writer, value_.getScopeId());
        writer.u("type");
        this.stringAdapter.h(writer, value_.getType());
        writer.u("account_reference_id");
        this.nullablePiiStringAdapter.h(writer, value_.getAccountReferenceId());
        writer.s();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(28);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("Action");
        sb2.append(')');
        String string = sb2.toString();
        s.h(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
