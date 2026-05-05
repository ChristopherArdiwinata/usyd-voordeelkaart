package kc0;

import android.text.Spanned;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.constraint.Constraint;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Tooltip;

/* JADX INFO: renamed from: kc0.k, reason: from toString */
/* JADX INFO: compiled from: FormFieldDescriptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lkc0/k;", "", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "field", "", "", "updatedFields", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Ljava/util/Map;)V", "b", "()Ljava/lang/String;", "e", "()Ljava/lang/Object;", "c", "Ltb0/kh;", "d", "()Ltb0/kh;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "()Lcom/ovolab/asw/consumer2/forms/models/Field;", "Ljava/util/Map;", "getUpdatedFields", "()Ljava/util/Map;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FormFieldDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Field field;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<String, Object> updatedFields;

    public FormFieldDescriptor(Field field, Map<String, Object> updatedFields) {
        kotlin.jvm.internal.s.i(field, "field");
        kotlin.jvm.internal.s.i(updatedFields, "updatedFields");
        this.field = field;
        this.updatedFields = updatedFields;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Field getField() {
        return this.field;
    }

    public final String b() {
        String label = this.field.getLabel();
        if (label == null) {
            label = this.field.getPlaceholder();
        }
        String str = null;
        Object obj = null;
        Constraint constraint = null;
        if (label != null) {
            List<Constraint> constraints = this.field.getConstraints();
            if (constraints != null) {
                Iterator<T> it = constraints.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.jvm.internal.s.e(((Constraint) next).getType(), "required")) {
                        obj = next;
                        break;
                    }
                }
                constraint = (Constraint) obj;
            }
            if (constraint != null) {
                label = label + "*";
            }
            str = label;
        }
        return str == null ? "" : str;
    }

    public final String c() {
        String string;
        Object objE = e();
        if (objE != null && (string = objE.toString()) != null) {
            return string;
        }
        String defaultValue = this.field.getDefaultValue();
        return defaultValue == null ? "" : defaultValue;
    }

    public final Tooltip d() {
        String tooltip = this.field.getTooltip();
        if (tooltip == null) {
            return null;
        }
        if (x60.r.T(tooltip, Constants.SCHEME, true) && x60.r.F(tooltip, ".png", true)) {
            return new Tooltip(null, null, tooltip, null, null, null, null, R.styleable.AppCompatTheme_windowFixedWidthMinor, null);
        }
        Spanned spannedA = m7.b.a(tooltip, 63);
        kotlin.jvm.internal.s.h(spannedA, "fromHtml(...)");
        org.jsoup.nodes.f fVarC = yi0.a.c(spannedA.toString());
        kotlin.jvm.internal.s.h(fVarC, "parse(...)");
        cj0.d dVarV0 = fVarC.V0("strong");
        kotlin.jvm.internal.s.h(dVarV0, "getElementsByTag(...)");
        org.jsoup.nodes.m mVar = (org.jsoup.nodes.m) kotlin.collections.u.u0(dVarV0);
        if (mVar == null) {
            cj0.d dVarV02 = fVarC.V0("b");
            kotlin.jvm.internal.s.h(dVarV02, "getElementsByTag(...)");
            mVar = (org.jsoup.nodes.m) kotlin.collections.u.u0(dVarV02);
        }
        String string = x60.r.m1(String.valueOf(mVar != null ? mVar.w1() : null)).toString();
        return new Tooltip(string, x60.r.m1(x60.r.H0(fVarC.w1().toString(), string)).toString(), null, null, null, null, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
    }

    public final Object e() {
        return this.updatedFields.get(this.field.getName());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormFieldDescriptor)) {
            return false;
        }
        FormFieldDescriptor formFieldDescriptor = (FormFieldDescriptor) other;
        return kotlin.jvm.internal.s.e(this.field, formFieldDescriptor.field) && kotlin.jvm.internal.s.e(this.updatedFields, formFieldDescriptor.updatedFields);
    }

    public int hashCode() {
        return (this.field.hashCode() * 31) + this.updatedFields.hashCode();
    }

    public String toString() {
        return "FormFieldDescriptor(field=" + this.field + ", updatedFields=" + this.updatedFields + ")";
    }
}
