package u0;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangeResolver.java */
/* JADX INFO: loaded from: classes.dex */
final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0.b0 f74625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w0.e f74626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f74627c;

    /* JADX INFO: compiled from: DynamicRangeResolver.java */
    static final class a {
        static b1.f0 a(v0.b0 b0Var) {
            Long l11 = (Long) b0Var.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l11 != null) {
                return w0.c.b(l11.longValue());
            }
            return null;
        }
    }

    q3(v0.b0 b0Var) {
        this.f74625a = b0Var;
        this.f74626b = w0.e.a(b0Var);
        int[] iArr = (int[]) b0Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z11 = false;
        if (iArr != null) {
            int length = iArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (iArr[i11] == 18) {
                    z11 = true;
                    break;
                }
                i11++;
            }
        }
        this.f74627c = z11;
    }

    private static boolean a(b1.f0 f0Var, b1.f0 f0Var2) {
        n7.g.j(f0Var2.e(), "Fully specified range is not actually fully specified.");
        if (f0Var.b() == 2 && f0Var2.b() == 1) {
            return false;
        }
        if (f0Var.b() == 2 || f0Var.b() == 0 || f0Var.b() == f0Var2.b()) {
            return f0Var.a() == 0 || f0Var.a() == f0Var2.a();
        }
        return false;
    }

    private static boolean b(b1.f0 f0Var, b1.f0 f0Var2, Set<b1.f0> set) {
        if (set.contains(f0Var2)) {
            return a(f0Var, f0Var2);
        }
        b1.y0.a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", f0Var, f0Var2));
        return false;
    }

    private static b1.f0 c(b1.f0 f0Var, Collection<b1.f0> collection, Set<b1.f0> set) {
        if (f0Var.b() == 1) {
            return null;
        }
        for (b1.f0 f0Var2 : collection) {
            n7.g.h(f0Var2, "Fully specified DynamicRange cannot be null.");
            int iB = f0Var2.b();
            n7.g.j(f0Var2.e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iB != 1 && b(f0Var, f0Var2, set)) {
                return f0Var2;
            }
        }
        return null;
    }

    private static boolean e(b1.f0 f0Var) {
        return Objects.equals(f0Var, b1.f0.f9408c);
    }

    private static boolean f(b1.f0 f0Var) {
        if (f0Var.b() == 2) {
            return true;
        }
        if (f0Var.b() == 0 || f0Var.a() != 0) {
            return f0Var.b() == 0 && f0Var.a() != 0;
        }
        return true;
    }

    private b1.f0 h(b1.f0 f0Var, Set<b1.f0> set, Set<b1.f0> set2, Set<b1.f0> set3, String str) {
        b1.f0 f0VarA;
        if (f0Var.e()) {
            if (set.contains(f0Var)) {
                return f0Var;
            }
            return null;
        }
        int iB = f0Var.b();
        int iA = f0Var.a();
        if (iB == 1 && iA == 0) {
            b1.f0 f0Var2 = b1.f0.f9409d;
            if (set.contains(f0Var2)) {
                return f0Var2;
            }
            return null;
        }
        b1.f0 f0VarC = c(f0Var, set2, set);
        if (f0VarC != null) {
            b1.y0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, f0Var, f0VarC));
            return f0VarC;
        }
        b1.f0 f0VarC2 = c(f0Var, set3, set);
        if (f0VarC2 != null) {
            b1.y0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, f0Var, f0VarC2));
            return f0VarC2;
        }
        b1.f0 f0Var3 = b1.f0.f9409d;
        if (b(f0Var, f0Var3, set)) {
            b1.y0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, f0Var, f0Var3));
            return f0Var3;
        }
        if (iB == 2 && (iA == 10 || iA == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                f0VarA = a.a(this.f74625a);
                if (f0VarA != null) {
                    linkedHashSet.add(f0VarA);
                }
            } else {
                f0VarA = null;
            }
            linkedHashSet.add(b1.f0.f9411f);
            b1.f0 f0VarC3 = c(f0Var, linkedHashSet, set);
            if (f0VarC3 != null) {
                b1.y0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, f0VarC3.equals(f0VarA) ? "recommended" : "required", f0Var, f0VarC3));
                return f0VarC3;
            }
        }
        for (b1.f0 f0Var4 : set) {
            n7.g.j(f0Var4.e(), "Candidate dynamic range must be fully specified.");
            if (!f0Var4.equals(b1.f0.f9409d) && a(f0Var, f0Var4)) {
                b1.y0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, f0Var, f0Var4));
                return f0Var4;
            }
        }
        return null;
    }

    private b1.f0 i(Set<b1.f0> set, Set<b1.f0> set2, Set<b1.f0> set3, androidx.camera.core.impl.d0<?> d0Var, Set<b1.f0> set4) {
        b1.f0 f0VarM = d0Var.M();
        b1.f0 f0VarH = h(f0VarM, set4, set2, set3, d0Var.Z());
        if (f0VarH == null) {
            throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", d0Var.Z(), f0VarM, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
        }
        j(set4, f0VarH, this.f74626b);
        return f0VarH;
    }

    private static void j(Set<b1.f0> set, b1.f0 f0Var, w0.e eVar) {
        n7.g.j(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set<b1.f0> setB = eVar.b(f0Var);
        if (setB.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setB);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", f0Var, TextUtils.join("\n  ", setB), TextUtils.join("\n  ", hashSet)));
        }
    }

    boolean d() {
        return this.f74627c;
    }

    Map<androidx.camera.core.impl.d0<?>, b1.f0> g(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.d0<?>> list2, List<Integer> list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().c());
        }
        Set<b1.f0> setC = this.f74626b.c();
        HashSet hashSet = new HashSet(setC);
        Iterator<b1.f0> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            j(hashSet, it2.next(), this.f74626b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Integer> it3 = list3.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.impl.d0<?> d0Var = list2.get(it3.next().intValue());
            b1.f0 f0VarM = d0Var.M();
            if (e(f0VarM)) {
                arrayList3.add(d0Var);
            } else if (f(f0VarM)) {
                arrayList2.add(d0Var);
            } else {
                arrayList.add(d0Var);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<androidx.camera.core.impl.d0<?>> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (androidx.camera.core.impl.d0<?> d0Var2 : arrayList4) {
            b1.f0 f0VarI = i(setC, linkedHashSet, linkedHashSet2, d0Var2, hashSet);
            map.put(d0Var2, f0VarI);
            if (!linkedHashSet.contains(f0VarI)) {
                linkedHashSet2.add(f0VarI);
            }
        }
        return map;
    }
}
