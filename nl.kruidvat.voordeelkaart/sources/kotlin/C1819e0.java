package kotlin;

import android.os.Bundle;
import ba.i;
import com.adyen.threeds2.R;
import g40.d;
import j7.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import k9.k;
import kotlin.Metadata;
import kotlin.collections.r0;
import l30.s;
import l30.z;
import s70.q;

/* JADX INFO: renamed from: e9.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavBackStackEntry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "Le9/d0;", "Lg40/d;", "route", "a", "(Le9/d0;Lg40/d;)Ljava/lang/Object;", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1819e0 {
    public static final <T> T a(C1815d0 c1815d0, d<?> route) {
        s[] sVarArr;
        kotlin.jvm.internal.s.i(c1815d0, "<this>");
        kotlin.jvm.internal.s.i(route, "route");
        Bundle bundleB = c1815d0.b();
        if (bundleB == null) {
            Map mapI = r0.i();
            if (mapI.isEmpty()) {
                sVarArr = new s[0];
            } else {
                ArrayList arrayList = new ArrayList(mapI.size());
                for (Map.Entry entry : mapI.entrySet()) {
                    arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
                }
                sVarArr = (s[]) arrayList.toArray(new s[0]);
            }
            bundleB = c.b((s[]) Arrays.copyOf(sVarArr, sVarArr.length));
            i.a(bundleB);
        }
        Map<String, C1896z> mapJ = c1815d0.getDestination().j();
        LinkedHashMap linkedHashMap = new LinkedHashMap(r0.e(mapJ.size()));
        Iterator<T> it = mapJ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            linkedHashMap.put(entry2.getKey(), ((C1896z) entry2.getValue()).a());
        }
        return (T) k.a(q.b(route), bundleB, linkedHashMap);
    }
}
