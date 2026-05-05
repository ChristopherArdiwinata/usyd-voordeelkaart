package androidx.camera.core.internal;

import android.graphics.Rect;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.f;
import androidx.camera.core.impl.x;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import b1.a2;
import b1.f0;
import com.adyen.threeds2.R;
import i1.SurfaceConfig;
import i1.SurfaceStreamSpecQueryResult;
import i1.b0;
import i1.d0;
import j1.w;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import m1.StreamSpecQueryResult;
import m1.k;
import m1.l;
import v1.g;

/* JADX INFO: compiled from: StreamSpecsCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007JQ\u0010\u0013\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00100\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014Je\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00102\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00170\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!Ji\u0010'\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010*¨\u0006+"}, d2 = {"Landroidx/camera/core/internal/b;", "Lm1/k;", "Landroidx/camera/core/impl/e0;", "useCaseConfigFactory", "Li1/b0;", "cameraDeviceSurfaceManager", "<init>", "(Landroidx/camera/core/impl/e0;Li1/b0;)V", "", "cameraMode", "Li1/d0;", "cameraInfoInternal", "", "Lb1/a2;", "attachedUseCases", "Landroid/util/Pair;", "", "Landroidx/camera/core/impl/x;", "Landroidx/camera/core/impl/a;", "c", "(ILi1/d0;Ljava/util/List;)Landroid/util/Pair;", "newUseCases", "attachedSurfaceInfoToUseCaseMap", "Landroidx/camera/core/internal/CameraUseCaseAdapter$a;", "configPairMap", "", "isFeatureComboInvocation", "findMaxSupportedFrameRate", "Lm1/j;", "d", "(ILi1/d0;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;ZZ)Lm1/j;", "Ll30/j0;", "a", "(Li1/b0;)V", "Landroidx/camera/core/impl/f;", "cameraConfig", "sessionType", "Landroid/util/Range;", "targetFrameRate", "b", "(ILi1/d0;Ljava/util/List;Ljava/util/List;Landroidx/camera/core/impl/f;ILandroid/util/Range;ZZ)Lm1/j;", "Landroidx/camera/core/impl/e0;", "Li1/b0;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e0 useCaseConfigFactory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private b0 cameraDeviceSurfaceManager;

    public b(e0 useCaseConfigFactory, b0 b0Var) {
        s.i(useCaseConfigFactory, "useCaseConfigFactory");
        this.useCaseConfigFactory = useCaseConfigFactory;
        this.cameraDeviceSurfaceManager = b0Var;
    }

    private final Pair<Map<a2, x>, Map<androidx.camera.core.impl.a, a2>> c(int cameraMode, d0 cameraInfoInternal, List<? extends a2> attachedUseCases) {
        ArrayList arrayList = new ArrayList();
        String strF = cameraInfoInternal.f();
        s.h(strF, "getCameraId(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (a2 a2Var : attachedUseCases) {
            x xVarG = a2Var.g();
            if (xVarG == null) {
                throw new IllegalArgumentException("Attached stream spec cannot be null for already attached use cases.");
            }
            b0 b0Var = this.cameraDeviceSurfaceManager;
            if (b0Var == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int iP = a2Var.p();
            Size sizeH = a2Var.h();
            if (sizeH == null) {
                throw new IllegalArgumentException("Attached surface resolution cannot be null for already attached use cases.");
            }
            SurfaceConfig surfaceConfigB = b0Var.b(cameraMode, strF, iP, sizeH, a2Var.l().V());
            s.h(surfaceConfigB, "transformSurfaceConfig(...)");
            int iP2 = a2Var.p();
            Size sizeH2 = a2Var.h();
            s.f(sizeH2);
            f0 f0VarB = xVarG.b();
            List<e0.b> listN0 = g.n0(a2Var);
            androidx.camera.core.impl.k kVarD = xVarG.d();
            int iN = a2Var.l().n(0);
            Range<Integer> rangeB = a2Var.l().B(x.f4032a);
            if (rangeB == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            androidx.camera.core.impl.a aVarA = androidx.camera.core.impl.a.a(surfaceConfigB, iP2, sizeH2, f0VarB, listN0, kVarD, iN, rangeB, a2Var.l().I());
            s.h(aVarA, "create(...)");
            arrayList.add(aVarA);
            linkedHashMap2.put(aVarA, a2Var);
            linkedHashMap.put(a2Var, xVarG);
        }
        return new Pair<>(linkedHashMap, linkedHashMap2);
    }

    private final StreamSpecQueryResult d(int cameraMode, d0 cameraInfoInternal, List<? extends a2> newUseCases, Map<androidx.camera.core.impl.a, ? extends a2> attachedSurfaceInfoToUseCaseMap, Map<a2, ? extends CameraUseCaseAdapter.a> configPairMap, boolean isFeatureComboInvocation, boolean findMaxSupportedFrameRate) {
        int maxSupportedFrameRate;
        Rect rectG;
        String strF = cameraInfoInternal.f();
        s.h(strF, "getCameraId(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (newUseCases.isEmpty()) {
            maxSupportedFrameRate = Integer.MAX_VALUE;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            try {
                rectG = cameraInfoInternal.g();
            } catch (NullPointerException unused) {
                rectG = null;
            }
            l lVar = new l(cameraInfoInternal, rectG != null ? w.m(rectG) : null);
            boolean z11 = false;
            for (a2 a2Var : newUseCases) {
                CameraUseCaseAdapter.a aVar = configPairMap.get(a2Var);
                if (aVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                CameraUseCaseAdapter.a aVar2 = aVar;
                androidx.camera.core.impl.d0<?> d0VarH = a2Var.H(cameraInfoInternal, aVar2.f4053a, aVar2.f4054b);
                s.h(d0VarH, "mergeConfigs(...)");
                linkedHashMap2.put(d0VarH, a2Var);
                List<Size> listM = lVar.m(d0VarH);
                s.h(listM, "getSortedSupportedOutputSizes(...)");
                linkedHashMap3.put(d0VarH, listM);
                if (d0VarH.G() == 2) {
                    z11 = true;
                }
            }
            b0 b0Var = this.cameraDeviceSurfaceManager;
            if (b0Var == null) {
                throw new IllegalStateException("Required value was null.");
            }
            SurfaceStreamSpecQueryResult surfaceStreamSpecQueryResultG = b0Var.g(cameraMode, strF, new ArrayList(attachedSurfaceInfoToUseCaseMap.keySet()), linkedHashMap3, z11, CameraUseCaseAdapter.T(newUseCases), isFeatureComboInvocation, findMaxSupportedFrameRate);
            s.h(surfaceStreamSpecQueryResultG, "getSuggestedStreamSpecs(...)");
            Map<androidx.camera.core.impl.d0<?>, x> mapA = surfaceStreamSpecQueryResultG.a();
            Map<androidx.camera.core.impl.a, x> mapB = surfaceStreamSpecQueryResultG.b();
            maxSupportedFrameRate = surfaceStreamSpecQueryResultG.getMaxSupportedFrameRate();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                Object value = entry.getValue();
                x xVar = mapA.get(entry.getKey());
                if (xVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                linkedHashMap.put(value, xVar);
            }
            for (Map.Entry<androidx.camera.core.impl.a, x> entry2 : mapB.entrySet()) {
                if (attachedSurfaceInfoToUseCaseMap.containsKey(entry2.getKey())) {
                    a2 a2Var2 = attachedSurfaceInfoToUseCaseMap.get(entry2.getKey());
                    if (a2Var2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    linkedHashMap.put(a2Var2, entry2.getValue());
                }
            }
        }
        return new StreamSpecQueryResult(linkedHashMap, maxSupportedFrameRate);
    }

    @Override // m1.k
    public void a(b0 cameraDeviceSurfaceManager) {
        s.i(cameraDeviceSurfaceManager, "cameraDeviceSurfaceManager");
        this.cameraDeviceSurfaceManager = cameraDeviceSurfaceManager;
    }

    @Override // m1.k
    public StreamSpecQueryResult b(int cameraMode, d0 cameraInfoInternal, List<? extends a2> newUseCases, List<? extends a2> attachedUseCases, f cameraConfig, int sessionType, Range<Integer> targetFrameRate, boolean isFeatureComboInvocation, boolean findMaxSupportedFrameRate) {
        s.i(cameraInfoInternal, "cameraInfoInternal");
        s.i(newUseCases, "newUseCases");
        s.i(attachedUseCases, "attachedUseCases");
        s.i(cameraConfig, "cameraConfig");
        s.i(targetFrameRate, "targetFrameRate");
        Pair<Map<a2, x>, Map<androidx.camera.core.impl.a, a2>> pairC = c(cameraMode, cameraInfoInternal, attachedUseCases);
        Object second = pairC.second;
        s.h(second, "second");
        Map<a2, CameraUseCaseAdapter.a> mapK = CameraUseCaseAdapter.K(newUseCases, cameraConfig.j(), this.useCaseConfigFactory, sessionType, targetFrameRate);
        s.h(mapK, "getConfigs(...)");
        StreamSpecQueryResult streamSpecQueryResultD = d(cameraMode, cameraInfoInternal, newUseCases, (Map) second, mapK, isFeatureComboInvocation, findMaxSupportedFrameRate);
        Object first = pairC.first;
        s.h(first, "first");
        return new StreamSpecQueryResult(r0.o((Map) first, streamSpecQueryResultD.b()), streamSpecQueryResultD.getMaxSupportedFrameRate());
    }
}
