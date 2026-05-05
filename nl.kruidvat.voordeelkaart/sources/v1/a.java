package v1;

import androidx.camera.core.impl.d0;
import b1.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangeUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static f0 a(List<f0> list) {
        if (list.isEmpty()) {
            return null;
        }
        f0 f0Var = list.get(0);
        Integer numValueOf = Integer.valueOf(f0Var.b());
        Integer numValueOf2 = Integer.valueOf(f0Var.a());
        for (int i11 = 1; i11 < list.size(); i11++) {
            f0 f0Var2 = list.get(i11);
            numValueOf = c(numValueOf, Integer.valueOf(f0Var2.b()));
            numValueOf2 = b(numValueOf2, Integer.valueOf(f0Var2.a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new f0(numValueOf.intValue(), numValueOf2.intValue());
    }

    private static Integer b(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    private static Integer c(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (!num2.equals(0)) {
            if (num.equals(2) && !num2.equals(1)) {
                return num2;
            }
            if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
                return null;
            }
        }
        return num;
    }

    public static f0 d(Set<d0<?>> set) {
        ArrayList arrayList = new ArrayList();
        Iterator<d0<?>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().M());
        }
        return a(arrayList);
    }
}
