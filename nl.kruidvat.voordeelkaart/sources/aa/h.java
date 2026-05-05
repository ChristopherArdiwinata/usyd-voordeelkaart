package aa;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import u9.t;

/* JADX INFO: compiled from: MigrationUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\u00020\u00072\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lu9/c;", "", "fromVersion", "toVersion", "", "d", "(Lu9/c;II)Z", "Lu9/t$e;", "startVersion", "endVersion", "a", "(Lu9/t$e;II)Z", "start", "end", "", "Ly9/b;", "b", "(Lu9/t$e;II)Ljava/util/List;", "", "result", "upgrade", "c", "(Lu9/t$e;Ljava/util/List;ZII)Ljava/util/List;", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final boolean a(t.e eVar, int i11, int i12) {
        s.i(eVar, "<this>");
        Map<Integer, Map<Integer, y9.b>> mapD = eVar.d();
        if (!mapD.containsKey(Integer.valueOf(i11))) {
            return false;
        }
        Map<Integer, y9.b> mapI = mapD.get(Integer.valueOf(i11));
        if (mapI == null) {
            mapI = r0.i();
        }
        return mapI.containsKey(Integer.valueOf(i12));
    }

    public static final List<y9.b> b(t.e eVar, int i11, int i12) {
        s.i(eVar, "<this>");
        if (i11 == i12) {
            return u.n();
        }
        return c(eVar, new ArrayList(), i12 > i11, i11, i12);
    }

    private static final List<y9.b> c(t.e eVar, List<y9.b> list, boolean z11, int i11, int i12) {
        int iIntValue;
        boolean z12;
        while (true) {
            if (z11) {
                if (i11 >= i12) {
                    return list;
                }
            } else if (i11 <= i12) {
                return list;
            }
            l30.s<Map<Integer, y9.b>, Iterable<Integer>> sVarE = z11 ? eVar.e(i11) : eVar.f(i11);
            if (sVarE == null) {
                return null;
            }
            Map<Integer, y9.b> mapA = sVarE.a();
            Iterator<Integer> it = sVarE.b().iterator();
            while (it.hasNext()) {
                iIntValue = it.next().intValue();
                if (!z11) {
                    if (i12 <= iIntValue && iIntValue < i11) {
                        y9.b bVar = mapA.get(Integer.valueOf(iIntValue));
                        s.f(bVar);
                        list.add(bVar);
                        z12 = true;
                        break;
                    }
                } else if (i11 + 1 <= iIntValue && iIntValue <= i12) {
                    y9.b bVar2 = mapA.get(Integer.valueOf(iIntValue));
                    s.f(bVar2);
                    list.add(bVar2);
                    z12 = true;
                    break;
                }
            }
            iIntValue = i11;
            z12 = false;
            if (!z12) {
                return null;
            }
            i11 = iIntValue;
        }
    }

    public static final boolean d(u9.c cVar, int i11, int i12) {
        s.i(cVar, "<this>");
        if (i11 > i12 && cVar.allowDestructiveMigrationOnDowngrade) {
            return false;
        }
        Set<Integer> setC = cVar.c();
        return cVar.requireMigration && (setC == null || !setC.contains(Integer.valueOf(i11)));
    }
}
