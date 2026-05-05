package hm;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: PerformanceTracker.java */
/* JADX INFO: loaded from: classes3.dex */
public class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f35483a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<b> f35484b = new f2.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, vm.i> f35485c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator<n7.c<String, Float>> f35486d = new a();

    /* JADX INFO: compiled from: PerformanceTracker.java */
    class a implements Comparator<n7.c<String, Float>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(n7.c<String, Float> cVar, n7.c<String, Float> cVar2) {
            float fFloatValue = cVar.f51499b.floatValue();
            float fFloatValue2 = cVar2.f51499b.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: compiled from: PerformanceTracker.java */
    public interface b {
        void a(float f11);
    }

    public void a(String str, float f11) {
        if (this.f35483a) {
            vm.i iVar = this.f35485c.get(str);
            if (iVar == null) {
                iVar = new vm.i();
                this.f35485c.put(str, iVar);
            }
            iVar.a(f11);
            if (str.equals("__container")) {
                Iterator<b> it = this.f35484b.iterator();
                while (it.hasNext()) {
                    it.next().a(f11);
                }
            }
        }
    }

    void b(boolean z11) {
        this.f35483a = z11;
    }
}
