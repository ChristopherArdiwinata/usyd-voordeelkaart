package u0;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.k;
import com.adyen.threeds2.R;
import i1.SurfaceConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import u0.y4;

/* JADX INFO: compiled from: StreamUseCaseUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000e\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJQ\u0010#\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0016\u0010!\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020 0\t2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020 0\tH\u0007¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001dH\u0007¢\u0006\u0004\b'\u0010(J-\u0010.\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u000b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020)0,H\u0002¢\u0006\u0004\b.\u0010/JK\u00105\u001a\u00020\u00162\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u00010\u001e002\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u000201\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007002\f\u00104\u001a\b\u0012\u0004\u0012\u00020%0,H\u0007¢\u0006\u0004\b5\u00106Ju\u00107\u001a\u00020\r2\u0016\u0010!\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020 0\t2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020 0\t2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001e002\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u000201\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007002\f\u00104\u001a\b\u0012\u0004\u0012\u00020%0,H\u0007¢\u0006\u0004\b7\u00108J#\u0010;\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u0002092\b\u0010+\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b;\u0010<J/\u0010>\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0,2\u0010\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070,H\u0007¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00162\u0006\u0010@\u001a\u0002092\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bA\u0010BJ+\u0010F\u001a\u00020\u00162\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000b0C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000b0CH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\rH\u0002¢\u0006\u0004\bH\u0010\u0003J=\u0010J\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0,2\u0010\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070,2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0CH\u0002¢\u0006\u0004\bJ\u0010KR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000b0L8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010MR&\u0010P\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0C008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010OR&\u0010Q\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0C008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010O¨\u0006R"}, d2 = {"Lu0/u4;", "", "<init>", "()V", "", "Landroidx/camera/core/impl/w;", "sessionConfigs", "Landroidx/camera/core/impl/d0;", "useCaseConfigs", "", "Landroidx/camera/core/impl/DeferrableSurface;", "", "streamUseCaseMap", "Ll30/j0;", "m", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Map;)V", "useCaseConfig", "Lt0/a;", "e", "(Landroidx/camera/core/impl/d0;)Lt0/a;", "Lv0/b0;", "characteristicsCompat", "", "h", "(Lv0/b0;)Z", "Lu0/y4$d;", "featureSettings", "n", "(Lu0/y4$d;)Z", "", "Landroidx/camera/core/impl/a;", "attachedSurfaces", "Landroidx/camera/core/impl/x;", "suggestedStreamSpecMap", "attachedSurfaceStreamSpecMap", "k", "(Lv0/b0;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)Z", "Li1/m2;", "surfaceConfigs", "c", "(Lv0/b0;Ljava/util/List;)Z", "Landroidx/camera/core/impl/e0$b;", "captureType", "streamUseCase", "", "streamSharingTypes", "g", "(Landroidx/camera/core/impl/e0$b;JLjava/util/List;)Z", "", "", "surfaceConfigIndexAttachedSurfaceInfoMap", "surfaceConfigIndexUseCaseConfigMap", "surfaceConfigsWithStreamUseCase", "a", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)Z", "l", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V", "Landroidx/camera/core/impl/k;", "oldImplementationOptions", "f", "(Landroidx/camera/core/impl/k;Ljava/lang/Long;)Landroidx/camera/core/impl/k;", "newUseCaseConfigs", "d", "(Ljava/util/List;Ljava/util/List;)Z", "config", "j", "(Landroidx/camera/core/impl/k;Landroidx/camera/core/impl/e0$b;)Z", "", "availableStreamUseCasesSet", "streamUseCases", "b", "(Ljava/util/Set;Ljava/util/Set;)Z", "o", "availableStreamUseCases", "i", "(Ljava/util/List;Ljava/util/List;Ljava/util/Set;)Z", "Landroidx/camera/core/impl/k$a;", "Landroidx/camera/core/impl/k$a;", "STREAM_USE_CASE_STREAM_SPEC_OPTION", "Ljava/util/Map;", "STREAM_USE_CASE_TO_ELIGIBLE_CAPTURE_TYPES_MAP", "STREAM_USE_CASE_TO_ELIGIBLE_STREAM_SHARING_CHILDREN_TYPES_MAP", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u4 f74762a = new u4();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final k.a<Long> STREAM_USE_CASE_STREAM_SPEC_OPTION;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Map<Long, Set<e0.b>> STREAM_USE_CASE_TO_ELIGIBLE_CAPTURE_TYPES_MAP;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final Map<Long, Set<e0.b>> STREAM_USE_CASE_TO_ELIGIBLE_STREAM_SHARING_CHILDREN_TYPES_MAP;

    static {
        Class cls = Long.TYPE;
        kotlin.jvm.internal.s.f(cls);
        k.a<Long> aVarA = k.a.a("camera2.streamSpec.streamUseCase", cls);
        kotlin.jvm.internal.s.h(aVarA, "create(...)");
        STREAM_USE_CASE_STREAM_SPEC_OPTION = aVarA;
        Map mapC = kotlin.collections.r0.c();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            e0.b bVar = e0.b.PREVIEW;
            e0.b bVar2 = e0.b.METERING_REPEATING;
            e0.b bVar3 = e0.b.IMAGE_ANALYSIS;
            mapC.put(4L, kotlin.collections.a1.i(bVar, bVar2, bVar3));
            mapC.put(1L, kotlin.collections.a1.i(bVar, bVar2, bVar3));
            mapC.put(2L, kotlin.collections.a1.c(e0.b.IMAGE_CAPTURE));
            mapC.put(3L, kotlin.collections.a1.c(e0.b.VIDEO_CAPTURE));
        }
        STREAM_USE_CASE_TO_ELIGIBLE_CAPTURE_TYPES_MAP = kotlin.collections.r0.b(mapC);
        Map mapC2 = kotlin.collections.r0.c();
        if (i11 >= 33) {
            e0.b bVar4 = e0.b.PREVIEW;
            e0.b bVar5 = e0.b.IMAGE_CAPTURE;
            e0.b bVar6 = e0.b.VIDEO_CAPTURE;
            mapC2.put(4L, kotlin.collections.a1.i(bVar4, bVar5, bVar6));
            mapC2.put(3L, kotlin.collections.a1.i(bVar4, bVar6));
        }
        STREAM_USE_CASE_TO_ELIGIBLE_STREAM_SHARING_CHILDREN_TYPES_MAP = kotlin.collections.r0.b(mapC2);
    }

    private u4() {
    }

    public static final boolean a(Map<Integer, ? extends androidx.camera.core.impl.a> surfaceConfigIndexAttachedSurfaceInfoMap, Map<Integer, ? extends androidx.camera.core.impl.d0<?>> surfaceConfigIndexUseCaseConfigMap, List<SurfaceConfig> surfaceConfigsWithStreamUseCase) {
        List<e0.b> listN;
        kotlin.jvm.internal.s.i(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
        kotlin.jvm.internal.s.i(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
        kotlin.jvm.internal.s.i(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
        int size = surfaceConfigsWithStreamUseCase.size();
        for (int i11 = 0; i11 < size; i11++) {
            long value = surfaceConfigsWithStreamUseCase.get(i11).getStreamUseCase().getValue();
            if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i11))) {
                androidx.camera.core.impl.a aVar = surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i11));
                u4 u4Var = f74762a;
                kotlin.jvm.internal.s.f(aVar);
                e0.b bVar = aVar.b().size() == 1 ? aVar.b().get(0) : e0.b.STREAM_SHARING;
                kotlin.jvm.internal.s.f(bVar);
                List<e0.b> listB = aVar.b();
                kotlin.jvm.internal.s.h(listB, "getCaptureTypes(...)");
                if (!u4Var.g(bVar, value, listB)) {
                    return false;
                }
            } else {
                if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i11))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                androidx.camera.core.impl.d0<?> d0Var = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i11));
                kotlin.jvm.internal.s.f(d0Var);
                androidx.camera.core.impl.d0<?> d0Var2 = d0Var;
                u4 u4Var2 = f74762a;
                e0.b bVarW = d0Var2.W();
                kotlin.jvm.internal.s.h(bVarW, "getCaptureType(...)");
                if (d0Var2.W() == e0.b.STREAM_SHARING) {
                    listN = ((v1.i) d0Var2).h0();
                    kotlin.jvm.internal.s.h(listN, "getCaptureTypes(...)");
                } else {
                    listN = kotlin.collections.u.n();
                }
                if (!u4Var2.g(bVarW, value, listN)) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean b(Set<Long> availableStreamUseCasesSet, Set<Long> streamUseCases) {
        Iterator<Long> it = streamUseCases.iterator();
        while (it.hasNext()) {
            if (!availableStreamUseCasesSet.contains(Long.valueOf(it.next().longValue()))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean c(v0.b0 characteristicsCompat, List<SurfaceConfig> surfaceConfigs) {
        long[] jArr;
        kotlin.jvm.internal.s.i(characteristicsCompat, "characteristicsCompat");
        kotlin.jvm.internal.s.i(surfaceConfigs, "surfaceConfigs");
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) characteristicsCompat.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j11 : jArr) {
            hashSet.add(Long.valueOf(j11));
        }
        Iterator<SurfaceConfig> it = surfaceConfigs.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(Long.valueOf(it.next().getStreamUseCase().getValue()))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean d(List<? extends androidx.camera.core.impl.a> attachedSurfaces, List<? extends androidx.camera.core.impl.d0<?>> newUseCaseConfigs) {
        kotlin.jvm.internal.s.i(attachedSurfaces, "attachedSurfaces");
        kotlin.jvm.internal.s.i(newUseCaseConfigs, "newUseCaseConfigs");
        for (androidx.camera.core.impl.a aVar : attachedSurfaces) {
            List<e0.b> listB = aVar.b();
            kotlin.jvm.internal.s.h(listB, "getCaptureTypes(...)");
            e0.b bVar = listB.get(0);
            u4 u4Var = f74762a;
            androidx.camera.core.impl.k kVarE = aVar.e();
            kotlin.jvm.internal.s.f(kVarE);
            kotlin.jvm.internal.s.f(bVar);
            if (u4Var.j(kVarE, bVar)) {
                return true;
            }
        }
        for (androidx.camera.core.impl.d0<?> d0Var : newUseCaseConfigs) {
            u4 u4Var2 = f74762a;
            e0.b bVarW = d0Var.W();
            kotlin.jvm.internal.s.h(bVarW, "getCaptureType(...)");
            if (u4Var2.j(d0Var, bVarW)) {
                return true;
            }
        }
        return false;
    }

    public static final t0.a e(androidx.camera.core.impl.d0<?> useCaseConfig) {
        kotlin.jvm.internal.s.i(useCaseConfig, "useCaseConfig");
        androidx.camera.core.impl.s sVarK0 = androidx.camera.core.impl.s.k0();
        kotlin.jvm.internal.s.h(sVarK0, "create(...)");
        k.a<?> aVar = t0.a.R;
        if (useCaseConfig.b(aVar)) {
            sVarK0.t(aVar, useCaseConfig.a(aVar));
        }
        k.a<?> aVar2 = androidx.camera.core.impl.d0.E;
        if (useCaseConfig.b(aVar2)) {
            sVarK0.t(aVar2, useCaseConfig.a(aVar2));
        }
        k.a<?> aVar3 = androidx.camera.core.impl.o.Q;
        if (useCaseConfig.b(aVar3)) {
            sVarK0.t(aVar3, useCaseConfig.a(aVar3));
        }
        k.a<?> aVar4 = androidx.camera.core.impl.p.f3990j;
        if (useCaseConfig.b(aVar4)) {
            sVarK0.t(aVar4, useCaseConfig.a(aVar4));
        }
        return new t0.a(sVarK0);
    }

    private final androidx.camera.core.impl.k f(androidx.camera.core.impl.k oldImplementationOptions, Long streamUseCase) {
        k.a<Long> aVar = STREAM_USE_CASE_STREAM_SPEC_OPTION;
        if (oldImplementationOptions.b(aVar) && kotlin.jvm.internal.s.e(oldImplementationOptions.a(aVar), streamUseCase)) {
            return null;
        }
        androidx.camera.core.impl.s sVarL0 = androidx.camera.core.impl.s.l0(oldImplementationOptions);
        kotlin.jvm.internal.s.h(sVarL0, "from(...)");
        sVarL0.t(aVar, streamUseCase);
        return new t0.a(sVarL0);
    }

    private final boolean g(e0.b captureType, long streamUseCase, List<? extends e0.b> streamSharingTypes) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (captureType != e0.b.STREAM_SHARING) {
            Map<Long, Set<e0.b>> map = STREAM_USE_CASE_TO_ELIGIBLE_CAPTURE_TYPES_MAP;
            if (map.containsKey(Long.valueOf(streamUseCase))) {
                Set<e0.b> set = map.get(Long.valueOf(streamUseCase));
                kotlin.jvm.internal.s.f(set);
                if (set.contains(captureType)) {
                    return true;
                }
            }
            return false;
        }
        Map<Long, Set<e0.b>> map2 = STREAM_USE_CASE_TO_ELIGIBLE_STREAM_SHARING_CHILDREN_TYPES_MAP;
        if (!map2.containsKey(Long.valueOf(streamUseCase))) {
            return false;
        }
        Set<e0.b> set2 = map2.get(Long.valueOf(streamUseCase));
        kotlin.jvm.internal.s.f(set2);
        Set<e0.b> set3 = set2;
        if (streamSharingTypes.size() != set3.size()) {
            return false;
        }
        Iterator<? extends e0.b> it = streamSharingTypes.iterator();
        while (it.hasNext()) {
            if (!set3.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static final boolean h(v0.b0 characteristicsCompat) {
        long[] jArr;
        kotlin.jvm.internal.s.i(characteristicsCompat, "characteristicsCompat");
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) characteristicsCompat.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean i(java.util.List<? extends androidx.camera.core.impl.a> r10, java.util.List<? extends androidx.camera.core.impl.d0<?>> r11, java.util.Set<java.lang.Long> r12) {
        /*
            r9 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Iterator r10 = r10.iterator()
            boolean r1 = r10.hasNext()
            r2 = 0
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L47
            java.lang.Object r10 = r10.next()
            androidx.camera.core.impl.a r10 = (androidx.camera.core.impl.a) r10
            androidx.camera.core.impl.k r1 = r10.e()
            kotlin.jvm.internal.s.f(r1)
            androidx.camera.core.impl.k$a<java.lang.Long> r6 = t0.a.R
            boolean r1 = r1.b(r6)
            if (r1 != 0) goto L2b
        L28:
            r1 = r4
            r10 = r5
            goto L49
        L2b:
            androidx.camera.core.impl.k r10 = r10.e()
            kotlin.jvm.internal.s.f(r10)
            java.lang.Object r10 = r10.a(r6)
            kotlin.jvm.internal.s.f(r10)
            java.lang.Number r10 = (java.lang.Number) r10
            long r6 = r10.longValue()
            int r10 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r10 != 0) goto L44
            goto L28
        L44:
            r10 = r4
            r1 = r5
            goto L49
        L47:
            r10 = r5
            r1 = r10
        L49:
            java.util.Iterator r11 = r11.iterator()
        L4d:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L8d
            java.lang.Object r6 = r11.next()
            androidx.camera.core.impl.d0 r6 = (androidx.camera.core.impl.d0) r6
            androidx.camera.core.impl.k$a<java.lang.Long> r7 = t0.a.R
            boolean r8 = r6.b(r7)
            if (r8 != 0) goto L68
            if (r10 == 0) goto L66
            r9.o()
        L66:
            r1 = r4
            goto L4d
        L68:
            java.lang.Object r6 = r6.a(r7)
            kotlin.jvm.internal.s.f(r6)
            java.lang.Number r6 = (java.lang.Number) r6
            long r6 = r6.longValue()
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 != 0) goto L7f
            if (r10 == 0) goto L66
            r9.o()
            goto L66
        L7f:
            if (r1 == 0) goto L84
            r9.o()
        L84:
            java.lang.Long r10 = java.lang.Long.valueOf(r6)
            r0.add(r10)
            r10 = r4
            goto L4d
        L8d:
            if (r1 != 0) goto L96
            boolean r10 = r9.b(r12, r0)
            if (r10 == 0) goto L96
            return r4
        L96:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.u4.i(java.util.List, java.util.List, java.util.Set):boolean");
    }

    private final boolean j(androidx.camera.core.impl.k config, e0.b captureType) {
        Object objG = config.g(androidx.camera.core.impl.d0.E, Boolean.FALSE);
        kotlin.jvm.internal.s.f(objG);
        if (((Boolean) objG).booleanValue()) {
            return false;
        }
        k.a<Integer> aVar = androidx.camera.core.impl.o.Q;
        if (!config.b(aVar)) {
            return false;
        }
        Object objA = config.a(aVar);
        kotlin.jvm.internal.s.f(objA);
        return l5.b(captureType, ((Number) objA).intValue()) == 5;
    }

    public static final boolean k(v0.b0 characteristicsCompat, List<androidx.camera.core.impl.a> attachedSurfaces, Map<androidx.camera.core.impl.d0<?>, androidx.camera.core.impl.x> suggestedStreamSpecMap, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.x> attachedSurfaceStreamSpecMap) {
        kotlin.jvm.internal.s.i(characteristicsCompat, "characteristicsCompat");
        kotlin.jvm.internal.s.i(attachedSurfaces, "attachedSurfaces");
        kotlin.jvm.internal.s.i(suggestedStreamSpecMap, "suggestedStreamSpecMap");
        kotlin.jvm.internal.s.i(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList<androidx.camera.core.impl.d0<?>> arrayList = new ArrayList(suggestedStreamSpecMap.keySet());
        Iterator<androidx.camera.core.impl.a> it = attachedSurfaces.iterator();
        while (it.hasNext()) {
            n7.g.g(it.next().e());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            n7.g.g(((androidx.camera.core.impl.x) n7.g.g(suggestedStreamSpecMap.get((androidx.camera.core.impl.d0) it2.next()))).d());
        }
        long[] jArr = (long[]) characteristicsCompat.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j11 : jArr) {
                hashSet.add(Long.valueOf(j11));
            }
            if (f74762a.i(attachedSurfaces, arrayList, hashSet)) {
                for (androidx.camera.core.impl.a aVar : attachedSurfaces) {
                    androidx.camera.core.impl.k kVarE = aVar.e();
                    u4 u4Var = f74762a;
                    kotlin.jvm.internal.s.f(kVarE);
                    androidx.camera.core.impl.k kVarF = u4Var.f(kVarE, (Long) kVarE.a(t0.a.R));
                    if (kVarF != null) {
                        attachedSurfaceStreamSpecMap.put(aVar, aVar.k(kVarF));
                    }
                }
                for (androidx.camera.core.impl.d0<?> d0Var : arrayList) {
                    androidx.camera.core.impl.x xVar = suggestedStreamSpecMap.get(d0Var);
                    kotlin.jvm.internal.s.f(xVar);
                    androidx.camera.core.impl.k kVarD = xVar.d();
                    u4 u4Var2 = f74762a;
                    kotlin.jvm.internal.s.f(kVarD);
                    androidx.camera.core.impl.k kVarF2 = u4Var2.f(kVarD, (Long) kVarD.a(t0.a.R));
                    if (kVarF2 != null) {
                        suggestedStreamSpecMap.put(d0Var, xVar.i().d(kVarF2).a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final void l(Map<androidx.camera.core.impl.d0<?>, androidx.camera.core.impl.x> suggestedStreamSpecMap, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.x> attachedSurfaceStreamSpecMap, Map<Integer, ? extends androidx.camera.core.impl.a> surfaceConfigIndexAttachedSurfaceInfoMap, Map<Integer, ? extends androidx.camera.core.impl.d0<?>> surfaceConfigIndexUseCaseConfigMap, List<SurfaceConfig> surfaceConfigsWithStreamUseCase) {
        kotlin.jvm.internal.s.i(suggestedStreamSpecMap, "suggestedStreamSpecMap");
        kotlin.jvm.internal.s.i(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
        kotlin.jvm.internal.s.i(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
        kotlin.jvm.internal.s.i(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
        kotlin.jvm.internal.s.i(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
        int size = surfaceConfigsWithStreamUseCase.size();
        for (int i11 = 0; i11 < size; i11++) {
            long value = surfaceConfigsWithStreamUseCase.get(i11).getStreamUseCase().getValue();
            if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i11))) {
                androidx.camera.core.impl.a aVar = surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i11));
                kotlin.jvm.internal.s.f(aVar);
                androidx.camera.core.impl.k kVarE = aVar.e();
                u4 u4Var = f74762a;
                kotlin.jvm.internal.s.f(kVarE);
                androidx.camera.core.impl.k kVarF = u4Var.f(kVarE, Long.valueOf(value));
                if (kVarF != null) {
                    attachedSurfaceStreamSpecMap.put(aVar, aVar.k(kVarF));
                }
            } else {
                if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i11))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                androidx.camera.core.impl.d0<?> d0Var = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i11));
                kotlin.jvm.internal.s.f(d0Var);
                androidx.camera.core.impl.d0<?> d0Var2 = d0Var;
                androidx.camera.core.impl.x xVar = suggestedStreamSpecMap.get(d0Var2);
                kotlin.jvm.internal.s.f(xVar);
                androidx.camera.core.impl.k kVarD = xVar.d();
                u4 u4Var2 = f74762a;
                kotlin.jvm.internal.s.f(kVarD);
                androidx.camera.core.impl.k kVarF2 = u4Var2.f(kVarD, Long.valueOf(value));
                if (kVarF2 != null) {
                    androidx.camera.core.impl.x xVarA = xVar.i().d(kVarF2).a();
                    kotlin.jvm.internal.s.h(xVarA, "build(...)");
                    suggestedStreamSpecMap.put(d0Var2, xVarA);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(Collection<androidx.camera.core.impl.w> sessionConfigs, Collection<? extends androidx.camera.core.impl.d0<?>> useCaseConfigs, Map<DeferrableSurface, Long> streamUseCaseMap) {
        kotlin.jvm.internal.s.i(sessionConfigs, "sessionConfigs");
        kotlin.jvm.internal.s.i(useCaseConfigs, "useCaseConfigs");
        kotlin.jvm.internal.s.i(streamUseCaseMap, "streamUseCaseMap");
        ArrayList arrayList = new ArrayList(useCaseConfigs);
        Iterator<androidx.camera.core.impl.w> it = sessionConfigs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            androidx.camera.core.impl.w next = it.next();
            androidx.camera.core.impl.k kVarG = next.g();
            k.a<Long> aVar = STREAM_USE_CASE_STREAM_SPEC_OPTION;
            if (kVarG.b(aVar) && next.p().size() != 1) {
                kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.f45130a;
                String str = String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Arrays.copyOf(new Object[]{Integer.valueOf(next.p().size())}, 1));
                kotlin.jvm.internal.s.h(str, "format(...)");
                b1.y0.c("StreamUseCaseUtil", str);
                return;
            }
            if (next.g().b(aVar)) {
                int i11 = 0;
                for (androidx.camera.core.impl.w wVar : sessionConfigs) {
                    if (((androidx.camera.core.impl.d0) arrayList.get(i11)).W() == e0.b.METERING_REPEATING) {
                        kotlin.jvm.internal.s.h(wVar.p(), "getSurfaces(...)");
                        n7.g.j(!r4.isEmpty(), "MeteringRepeating should contain a surface");
                        streamUseCaseMap.put(wVar.p().get(0), 1L);
                    } else {
                        androidx.camera.core.impl.k kVarG2 = wVar.g();
                        k.a<Long> aVar2 = STREAM_USE_CASE_STREAM_SPEC_OPTION;
                        if (kVarG2.b(aVar2)) {
                            List<DeferrableSurface> listP = wVar.p();
                            kotlin.jvm.internal.s.h(listP, "getSurfaces(...)");
                            if (!listP.isEmpty()) {
                                DeferrableSurface deferrableSurface = wVar.p().get(0);
                                Object objA = wVar.g().a(aVar2);
                                kotlin.jvm.internal.s.f(objA);
                                streamUseCaseMap.put(deferrableSurface, objA);
                            }
                        }
                    }
                    i11++;
                }
            }
        }
        b1.y0.a("StreamUseCaseUtil", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + streamUseCaseMap);
    }

    public static final boolean n(y4.d featureSettings) {
        kotlin.jvm.internal.s.i(featureSettings, "featureSettings");
        return featureSettings.a() == 0 && featureSettings.b() == 8 && !featureSettings.f();
    }

    private final void o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}
