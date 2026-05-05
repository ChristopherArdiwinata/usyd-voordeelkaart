package aq;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.HashMap;
import np.f;

/* JADX INFO: compiled from: PriorityMapping.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray<f> f9002a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<f, Integer> f9003b;

    static {
        HashMap<f, Integer> map = new HashMap<>();
        f9003b = map;
        map.put(f.DEFAULT, 0);
        f9003b.put(f.VERY_LOW, 1);
        f9003b.put(f.HIGHEST, 2);
        for (f fVar : f9003b.keySet()) {
            f9002a.append(f9003b.get(fVar).intValue(), fVar);
        }
    }

    public static int a(@NonNull f fVar) {
        Integer num = f9003b.get(fVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + fVar);
    }

    @NonNull
    public static f b(int i11) {
        f fVar = f9002a.get(i11);
        if (fVar != null) {
            return fVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i11);
    }
}
