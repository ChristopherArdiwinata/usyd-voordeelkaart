package com.ovolab.asw.consumer2.forms.models.constraint.variant;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.models.constraint.Parameters;
import com.ovolab.asw.consumer2.forms.models.constraint.ValuesCompare;
import com.ovolab.asw.consumer2.utils.GenericKeyValueObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.z;
import x60.o;
import x60.q;
import x60.r;

/* JADX INFO: compiled from: Pattern.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0016\u0010!\u001a\u0004\u0018\u00010 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/Pattern;", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/BaseConstraint;", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;", "parameters", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;)V", "", "Lx60/q;", "getRegexOptionsFromFlags", "()Ljava/util/Set;", "", "stringElement", "valueCompareRegex", "", "validateRegex", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "element", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "step", "", "providedForm", "validateElement", "(Ljava/lang/Object;Lcom/ovolab/asw/consumer2/forms/models/Step;Ljava/util/Map;)Z", "regexOptions", "Ljava/util/Map;", "", "flags", "Ljava/util/List;", "regex", "Ljava/lang/String;", "fieldCompare", "Lcom/ovolab/asw/consumer2/forms/models/constraint/ValuesCompare;", "valuesCompare", "Lcom/ovolab/asw/consumer2/forms/models/constraint/ValuesCompare;", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "typeIdentifier", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "getTypeIdentifier", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Pattern implements BaseConstraint {
    private final String fieldCompare;
    private final List<String> flags;
    private final String regex;
    private final Map<String, q> regexOptions;
    private final ConstraintType typeIdentifier;
    private final ValuesCompare valuesCompare;

    public Pattern(Parameters parameters) {
        List listN;
        s.i(parameters, "parameters");
        this.regexOptions = r0.l(z.a("CASE_INSENSITIVE", q.IGNORE_CASE), z.a("COMMENTS", q.COMMENTS), z.a("LITERAL", q.LITERAL), z.a("DOTALL", q.DOT_MATCHES_ALL), z.a("MULTILINE", q.MULTILINE), z.a("UNIX_LINES", q.UNIX_LINES));
        this.regex = parameters.getRegex();
        this.fieldCompare = parameters.getFieldCompare();
        this.valuesCompare = parameters.getValuesCompare();
        this.typeIdentifier = ConstraintType.PATTERN;
        List<q> flags = parameters.getFlags();
        flags = flags == null ? null : flags;
        if (flags != null) {
            listN = new ArrayList();
            for (Object obj : flags) {
                if (obj instanceof String) {
                    listN.add(obj);
                }
            }
        } else {
            listN = u.n();
        }
        this.flags = listN;
    }

    private final Set<q> getRegexOptionsFromFlags() {
        List<String> list = this.flags;
        if (list == null) {
            return null;
        }
        for (String str : list) {
        }
        return null;
    }

    private final boolean validateRegex(String stringElement, String valueCompareRegex) {
        if (valueCompareRegex != null && !r.q0(valueCompareRegex)) {
            Set<q> regexOptionsFromFlags = getRegexOptionsFromFlags();
            if (regexOptionsFromFlags == null) {
                regexOptionsFromFlags = a1.d();
            }
            return new o(valueCompareRegex, regexOptionsFromFlags).b(stringElement);
        }
        String str = this.regex;
        if (str == null) {
            return true;
        }
        Set<q> regexOptionsFromFlags2 = getRegexOptionsFromFlags();
        if (regexOptionsFromFlags2 == null) {
            regexOptionsFromFlags2 = a1.d();
        }
        return new o(str, regexOptionsFromFlags2).b(stringElement);
    }

    static /* synthetic */ boolean validateRegex$default(Pattern pattern, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return pattern.validateRegex(str, str2);
    }

    @Override // com.ovolab.asw.consumer2.forms.models.constraint.variant.BaseConstraint
    public ConstraintType getTypeIdentifier() {
        return this.typeIdentifier;
    }

    @Override // com.ovolab.asw.consumer2.forms.models.constraint.variant.BaseConstraint
    public boolean validateElement(Object element, Step step, Map<String, ? extends Object> providedForm) {
        List<GenericKeyValueObject> entry;
        Object next;
        s.i(element, "element");
        s.i(step, "step");
        s.i(providedForm, "providedForm");
        String str = element instanceof String ? (String) element : null;
        if (str == null) {
            return false;
        }
        String str2 = this.fieldCompare;
        if (str2 == null || r.q0(str2)) {
            return validateRegex$default(this, str, null, 2, null);
        }
        Field fieldByNameOrDtoField$default = Step.getFieldByNameOrDtoField$default(step, this.fieldCompare, null, 2, null);
        Object obj = providedForm.get(fieldByNameOrDtoField$default != null ? fieldByNameOrDtoField$default.getName() : null);
        if (obj == null) {
            return validateRegex$default(this, str, null, 2, null);
        }
        ValuesCompare valuesCompare = this.valuesCompare;
        if (valuesCompare != null && (entry = valuesCompare.getEntry()) != null) {
            Iterator<T> it = entry.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(obj, ((GenericKeyValueObject) next).getKey())) {
                    break;
                }
            }
            GenericKeyValueObject genericKeyValueObject = (GenericKeyValueObject) next;
            if (genericKeyValueObject != null) {
                return validateRegex(str, genericKeyValueObject.getValue());
            }
        }
        return validateRegex$default(this, str, null, 2, null);
    }
}
