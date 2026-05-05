package com.ovolab.asw.consumer2.forms.ext;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Label;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;

/* JADX INFO: compiled from: ListExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010\u0004\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\r\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\t0\u00012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0011\u001a\u0004\u0018\u00010\u000f*\b\u0012\u0004\u0012\u00020\u000f0\u00012\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "", "Lkotlin/Function1;", "Ll30/j0;", "notEmpty", "Lkotlin/Function0;", "empty", "sizeRun", "(Ljava/util/List;Lz30/l;Lz30/a;)V", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "", "ignoreFields", "", "containsErrors", "(Ljava/util/List;Ljava/util/List;)Z", "Lcom/ovolab/asw/consumer2/forms/models/Label;", "name", "getLabelForName", "(Ljava/util/List;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/forms/models/Label;", "forms_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ListExtKt {
    public static final boolean containsErrors(List<FormError> list, List<String> list2) {
        s.i(list, "<this>");
        if (list2 == null) {
            if (list != null && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((FormError) it.next()).getViolated()) {
                    return true;
                }
            }
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FormError) obj).getViolated()) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (!list2.contains(((FormError) it2.next()).getFieldName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ boolean containsErrors$default(List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list2 = null;
        }
        return containsErrors(list, list2);
    }

    public static final Label getLabelForName(List<Label> list, String name) {
        Object next;
        s.i(list, "<this>");
        s.i(name, "name");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((Label) next).getName(), name)) {
                break;
            }
        }
        return (Label) next;
    }

    public static final <T> void sizeRun(List<? extends T> list, l<? super List<? extends T>, j0> lVar, z30.a<j0> aVar) {
        s.i(list, "<this>");
        if (list.isEmpty()) {
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (lVar != null) {
            lVar.invoke(list);
        }
    }
}
