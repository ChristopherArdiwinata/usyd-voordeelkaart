package com.ovolab.asw.consumer2.forms.ext;

import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.ovolab.asw.consumer2.forms.models.Field;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: Field.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¨\u0006\u0007"}, d2 = {"checkDefined", "", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "params", "", "", "", "forms_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FieldKt {
    public static final boolean checkDefined(Field field, Map<String, ? extends Object> params) {
        s.i(field, "<this>");
        s.i(params, "params");
        List<String> whenDefined = field.getWhenDefined();
        if (whenDefined == null || whenDefined.isEmpty()) {
            return true;
        }
        if (whenDefined.contains(field.getName() + h.f20778d + params.get(field.getName()))) {
            return true;
        }
        for (String str : whenDefined) {
            if (r.b0(str, ".", false, 2, null)) {
                List listP0 = r.P0(str, new String[]{"."}, false, 0, 6, null);
                Object objSubstring = listP0.get(0);
                String str2 = (String) listP0.get(1);
                String str3 = (String) objSubstring;
                boolean zV = r.V(str3, "!", false, 2, null);
                if (zV) {
                    objSubstring = str3.substring(1, str3.length());
                    s.h(objSubstring, "substring(...)");
                }
                Object obj = params.get(objSubstring);
                String string = obj != null ? obj.toString() : null;
                if ((zV && !s.e(string, str2)) || s.e(string, str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
