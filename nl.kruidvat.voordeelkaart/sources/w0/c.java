package w0;

import android.hardware.camera2.params.DynamicRangeProfiles;
import b1.f0;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangeConversions.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Long, f0> f82135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<f0, List<Long>> f82136b;

    static {
        HashMap map = new HashMap();
        f82135a = map;
        HashMap map2 = new HashMap();
        f82136b = map2;
        f0 f0Var = f0.f9409d;
        map.put(1L, f0Var);
        map2.put(f0Var, Collections.singletonList(1L));
        map.put(2L, f0.f9411f);
        map2.put((f0) map.get(2L), Collections.singletonList(2L));
        f0 f0Var2 = f0.f9412g;
        map.put(4L, f0Var2);
        map2.put(f0Var2, Collections.singletonList(4L));
        f0 f0Var3 = f0.f9413h;
        map.put(8L, f0Var3);
        map2.put(f0Var3, Collections.singletonList(8L));
        List<Long> listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator<Long> it = listAsList.iterator();
        while (it.hasNext()) {
            f82135a.put(it.next(), f0.f9414i);
        }
        f82136b.put(f0.f9414i, listAsList);
        List<Long> listAsList2 = Arrays.asList(Long.valueOf(ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS), Long.valueOf(ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLSX), 256L, 512L);
        Iterator<Long> it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f82135a.put(it2.next(), f0.f9415j);
        }
        f82136b.put(f0.f9415j, listAsList2);
    }

    public static Long a(f0 f0Var, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = f82136b.get(f0Var);
        if (list == null) {
            return null;
        }
        Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l11 : list) {
            if (supportedProfiles.contains(l11)) {
                return l11;
            }
        }
        return null;
    }

    public static f0 b(long j11) {
        return f82135a.get(Long.valueOf(j11));
    }
}
