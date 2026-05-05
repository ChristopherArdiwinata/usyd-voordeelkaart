package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: GandalfComponentContainer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a&\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001¨\u0006\u0005"}, d2 = {"filterBySegments", "", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "segments", "", "aswgandalf_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GandalfComponentContainerKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final List<GandalfComponent> filterBySegments(List<? extends GandalfComponent> list, List<String> list2) {
        ArrayList arrayList;
        s.i(list, "<this>");
        if (list2 == null) {
            return list;
        }
        if (list2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                List<String> segments = ((GandalfComponent) obj).getSegments();
                if (segments == null || segments.isEmpty()) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList(u.y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList3.add(r.m1((String) it.next()).toString());
        }
        Set setP1 = u.p1(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            List<String> segments2 = ((GandalfComponent) obj2).getSegments();
            if (segments2 != null) {
                ArrayList arrayList5 = new ArrayList(u.y(segments2, 10));
                Iterator<T> it2 = segments2.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(r.m1((String) it2.next()).toString());
                }
                arrayList = new ArrayList();
                for (Object obj3 : arrayList5) {
                    if (((String) obj3).length() > 0) {
                        arrayList.add(obj3);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList arrayList6 = new ArrayList(u.y(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(r.m1((String) it3.next()).toString());
                }
                if (!arrayList6.isEmpty()) {
                    Iterator it4 = arrayList6.iterator();
                    while (it4.hasNext()) {
                        if (setP1.contains((String) it4.next())) {
                        }
                    }
                }
            }
            arrayList4.add(obj2);
        }
        return arrayList4;
    }
}
