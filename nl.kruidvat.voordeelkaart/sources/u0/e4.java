package u0;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Size;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.u;

/* JADX INFO: compiled from: HighSpeedResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 \b2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0006*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0010\"\u0004\b\u0000\u0010\u00062\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00072\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0007¢\u0006\u0004\b\u0017\u0010\tJ)\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010'\u001a\u0004\u0018\u00010\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010&R!\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lu0/e4;", "", "Lv0/b0;", "characteristics", "<init>", "(Lv0/b0;)V", "T", "", "e", "(Ljava/util/List;)Ljava/util/List;", "Landroid/util/Size;", "size", "Landroid/util/Range;", "", "g", "(Landroid/util/Size;)Ljava/util/List;", "", "sizesMap", "d", "(Ljava/util/Map;)Ljava/util/Map;", "h", "(Landroid/util/Size;)I", "sizesList", "j", "surfaceSizes", "", "f", "(Ljava/util/List;)[Landroid/util/Range;", "a", "Lv0/b0;", "", "b", "Ll30/m;", "m", "()Z", "isHighSpeedSupported", "c", "i", "()Landroid/util/Size;", "maxSize", "k", "()Ljava/util/List;", "supportedSizes", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Range<Integer> f74341f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v0.b0 characteristics;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l30.m isHighSpeedSupported;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m maxSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m supportedSizes;

    /* JADX INFO: renamed from: u0.e4$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HighSpeedResolver.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lu0/e4$a;", "", "<init>", "()V", "", "Landroidx/camera/core/impl/a;", "attachedSurfaces", "Landroidx/camera/core/impl/d0;", "newUseCaseConfigs", "", "a", "(Ljava/util/Collection;Ljava/util/Collection;)Z", "", "TAG", "Ljava/lang/String;", "Landroid/util/Range;", "", "DEFAULT_FPS", "Landroid/util/Range;", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Collection<? extends androidx.camera.core.impl.a> attachedSurfaces, Collection<? extends androidx.camera.core.impl.d0<?>> newUseCaseConfigs) {
            boolean z11;
            kotlin.jvm.internal.s.i(attachedSurfaces, "attachedSurfaces");
            kotlin.jvm.internal.s.i(newUseCaseConfigs, "newUseCaseConfigs");
            Collection<? extends androidx.camera.core.impl.a> collection = attachedSurfaces;
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((androidx.camera.core.impl.a) it.next()).f()));
            }
            Collection<? extends androidx.camera.core.impl.d0<?>> collection2 = newUseCaseConfigs;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(collection2, 10));
            Iterator<T> it2 = collection2.iterator();
            while (true) {
                z11 = false;
                if (!it2.hasNext()) {
                    break;
                }
                arrayList2.add(Integer.valueOf(((androidx.camera.core.impl.d0) it2.next()).n(0)));
            }
            List listP0 = kotlin.collections.u.P0(arrayList, arrayList2);
            if (listP0 == null || !listP0.isEmpty()) {
                Iterator it3 = listP0.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (((Number) it3.next()).intValue() == 1) {
                        z11 = true;
                        break;
                    }
                }
            }
            if (!z11 || (listP0 != null && listP0.isEmpty())) {
                return z11;
            }
            Iterator it4 = listP0.iterator();
            while (it4.hasNext()) {
                if (((Number) it4.next()).intValue() != 1) {
                    throw new IllegalArgumentException("All sessionTypes should be high-speed when any of them is high-speed");
                }
            }
            return z11;
        }

        private Companion() {
        }
    }

    static {
        Integer numValueOf = Integer.valueOf(R.styleable.AppCompatTheme_windowFixedHeightMajor);
        f74341f = new Range<>(numValueOf, numValueOf);
    }

    public e4(v0.b0 characteristics) {
        kotlin.jvm.internal.s.i(characteristics, "characteristics");
        this.characteristics = characteristics;
        this.isHighSpeedSupported = l30.n.b(new z30.a() { // from class: u0.b4
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(e4.n(this.f74305a));
            }
        });
        this.maxSize = l30.n.b(new z30.a() { // from class: u0.c4
            @Override // z30.a
            public final Object invoke() {
                return e4.o(this.f74318a);
            }
        });
        this.supportedSizes = l30.n.b(new z30.a() { // from class: u0.d4
            @Override // z30.a
            public final Object invoke() {
                return e4.p(this.f74330a);
            }
        });
    }

    private final <T> List<T> e(List<? extends List<? extends T>> list) {
        if (list.isEmpty()) {
            return kotlin.collections.u.n();
        }
        List<T> listN1 = kotlin.collections.u.n1((Collection) kotlin.collections.u.s0(list));
        Iterator<T> it = kotlin.collections.u.j0(list, 1).iterator();
        while (it.hasNext()) {
            listN1.retainAll((List) it.next());
        }
        return listN1;
    }

    private final List<Range<Integer>> g(Size size) {
        Object objB;
        List listG0;
        List<Range<Integer>> listK1;
        try {
            u.Companion companion = l30.u.INSTANCE;
            objB = l30.u.b(this.characteristics.e().b(size));
        } catch (Throwable th2) {
            u.Companion companion2 = l30.u.INSTANCE;
            objB = l30.u.b(l30.v.a(th2));
        }
        if (l30.u.g(objB)) {
            objB = null;
        }
        Range[] rangeArr = (Range[]) objB;
        return (rangeArr == null || (listG0 = kotlin.collections.n.g0(rangeArr)) == null || (listK1 = kotlin.collections.u.k1(listG0)) == null) ? kotlin.collections.u.n() : listK1;
    }

    private final List<Size> k() {
        return (List) this.supportedSizes.getValue();
    }

    public static final boolean l(Collection<? extends androidx.camera.core.impl.a> collection, Collection<? extends androidx.camera.core.impl.d0<?>> collection2) {
        return INSTANCE.a(collection, collection2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(e4 e4Var) {
        int[] iArr = (int[]) e4Var.characteristics.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i11 : iArr) {
                if (i11 == 9) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Size o(e4 e4Var) {
        List<Size> listK = e4Var.k();
        if (listK.isEmpty()) {
            listK = null;
        }
        if (listK == null) {
            return null;
        }
        Iterator<T> it = listK.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            int iB = q1.c.b((Size) next);
            do {
                Object next2 = it.next();
                int iB2 = q1.c.b((Size) next2);
                if (iB < iB2) {
                    next = next2;
                    iB = iB2;
                }
            } while (it.hasNext());
        }
        return (Size) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(e4 e4Var) {
        List listG0;
        Size[] sizeArrC = e4Var.characteristics.e().c();
        return (sizeArrC == null || (listG0 = kotlin.collections.n.g0(sizeArrC)) == null) ? kotlin.collections.u.n() : listG0;
    }

    public final <T> Map<T, List<Size>> d(Map<T, ? extends List<Size>> sizesMap) {
        kotlin.jvm.internal.s.i(sizesMap, "sizesMap");
        List<T> listE = e(kotlin.collections.u.k1(sizesMap.values()));
        ArrayList arrayList = new ArrayList();
        for (T t11 : listE) {
            if (k().contains((Size) t11)) {
                arrayList.add(t11);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.r0.e(sizesMap.size()));
        Iterator<T> it = sizesMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (arrayList.contains((Size) obj)) {
                    arrayList2.add(obj);
                }
            }
            linkedHashMap.put(key, arrayList2);
        }
        return linkedHashMap;
    }

    public final Range<Integer>[] f(List<Size> surfaceSizes) {
        kotlin.jvm.internal.s.i(surfaceSizes, "surfaceSizes");
        int size = surfaceSizes.size();
        if (1 > size || size >= 3 || kotlin.collections.u.i0(surfaceSizes).size() != 1) {
            return null;
        }
        List<Range<Integer>> listG = g(surfaceSizes.get(0));
        if (listG.isEmpty()) {
            listG = null;
        }
        if (listG == null) {
            return null;
        }
        if (surfaceSizes.size() == 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                Range range = (Range) obj;
                if (kotlin.jvm.internal.s.e(range.getLower(), range.getUpper())) {
                    arrayList.add(obj);
                }
            }
            listG = arrayList;
        }
        return (Range[]) listG.toArray(new Range[0]);
    }

    public final int h(Size size) {
        kotlin.jvm.internal.s.i(size, "size");
        List<Range<Integer>> listG = g(size);
        if (listG.isEmpty()) {
            listG = null;
        }
        if (listG == null) {
            b1.y0.l("HighSpeedResolver", "No supported high speed  fps for " + size);
            return 0;
        }
        Iterator<T> it = listG.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Integer num = (Integer) ((Range) it.next()).getUpper();
        while (it.hasNext()) {
            Integer num2 = (Integer) ((Range) it.next()).getUpper();
            if (num.compareTo(num2) < 0) {
                num = num2;
            }
        }
        kotlin.jvm.internal.s.h(num, "maxOf(...)");
        return num.intValue();
    }

    public final Size i() {
        return (Size) this.maxSize.getValue();
    }

    public final List<List<Size>> j(List<? extends List<Size>> sizesList) {
        kotlin.jvm.internal.s.i(sizesList, "sizesList");
        if (sizesList.isEmpty()) {
            return kotlin.collections.u.n();
        }
        List<Size> listE = e(sizesList);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listE, 10));
        for (Size size : listE) {
            int size2 = sizesList.size();
            ArrayList arrayList2 = new ArrayList(size2);
            for (int i11 = 0; i11 < size2; i11++) {
                arrayList2.add(size);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public final boolean m() {
        return ((Boolean) this.isHighSpeedSupported.getValue()).booleanValue();
    }
}
