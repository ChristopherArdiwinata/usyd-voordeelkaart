package g1;

import b1.a2;
import b1.m1;
import b1.y0;
import com.adyen.threeds2.R;
import e1.ResolvedFeatureGroup;
import g1.b;
import i1.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DefaultFeatureGroupResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lg1/a;", "Lg1/c;", "Li1/d0;", "cameraInfoInternal", "<init>", "(Li1/d0;)V", "Ld1/b;", "", "Lb1/a2;", "useCases", "Lg1/b$d;", "d", "(Ld1/b;Ljava/util/List;)Lg1/b$d;", "Lb1/m1;", "sessionConfig", "orderedPreferredFeatures", "", "index", "currentOptionalFeatures", "Lg1/b;", "b", "(Lb1/m1;Ljava/util/List;ILjava/util/List;)Lg1/b;", "a", "(Lb1/m1;)Lg1/b;", "Li1/d0;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0428a f30837b = new C0428a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d0 cameraInfoInternal;

    /* JADX INFO: renamed from: g1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultFeatureGroupResolver.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lg1/a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class C0428a {
        public /* synthetic */ C0428a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0428a() {
        }
    }

    /* JADX INFO: compiled from: DefaultFeatureGroupResolver.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30839a;

        static {
            int[] iArr = new int[f1.b.values().length];
            try {
                iArr[f1.b.IMAGE_FORMAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f1.b.DYNAMIC_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f1.b.FPS_RANGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f1.b.VIDEO_STABILIZATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f30839a = iArr;
        }
    }

    public a(d0 cameraInfoInternal) {
        s.i(cameraInfoInternal, "cameraInfoInternal");
        this.cameraInfoInternal = cameraInfoInternal;
    }

    private final g1.b b(m1 sessionConfig, List<? extends d1.b> orderedPreferredFeatures, int index, List<? extends d1.b> currentOptionalFeatures) {
        if (index < orderedPreferredFeatures.size()) {
            int i11 = index + 1;
            g1.b bVarB = b(sessionConfig, orderedPreferredFeatures, i11, u.Q0(currentOptionalFeatures, orderedPreferredFeatures.get(index)));
            return bVarB instanceof b.Supported ? bVarB : b(sessionConfig, orderedPreferredFeatures, i11, currentOptionalFeatures);
        }
        Set setL = a1.l(sessionConfig.h(), currentOptionalFeatures);
        y0.a("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + setL + ", useCases = " + sessionConfig.k());
        return this.cameraInfoInternal.p(new ResolvedFeatureGroup(setL), sessionConfig) ? new b.Supported(new ResolvedFeatureGroup(setL)) : b.C0429b.f30841a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ g1.b c(a aVar, m1 m1Var, List list, int i11, List list2, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        if ((i12 & 8) != 0) {
            list2 = u.n();
        }
        return aVar.b(m1Var, list, i11, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final g1.b.UseCaseMissing d(d1.b r6, java.util.List<? extends b1.a2> r7) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            if (r7 == 0) goto Lc
            boolean r2 = r7.isEmpty()
            if (r2 == 0) goto Lc
        La:
            r2 = r1
            goto L21
        Lc:
            java.util.Iterator r2 = r7.iterator()
        L10:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La
            java.lang.Object r3 = r2.next()
            b1.a2 r3 = (b1.a2) r3
            boolean r3 = r3 instanceof b1.p0
            if (r3 == 0) goto L10
            r2 = r0
        L21:
            if (r7 == 0) goto L2a
            boolean r3 = r7.isEmpty()
            if (r3 == 0) goto L2a
            goto L45
        L2a:
            java.util.Iterator r7 = r7.iterator()
        L2e:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L45
            java.lang.Object r3 = r7.next()
            b1.a2 r3 = (b1.a2) r3
            boolean r4 = r3 instanceof b1.g1
            if (r4 != 0) goto L44
            boolean r3 = androidx.camera.core.internal.CameraUseCaseAdapter.d0(r3)
            if (r3 == 0) goto L2e
        L44:
            r1 = r0
        L45:
            f1.b r7 = r6.getFeatureTypeInternal()
            int[] r3 = g1.a.b.f30839a
            int r7 = r7.ordinal()
            r7 = r3[r7]
            r3 = 0
            if (r7 == r0) goto L81
            r0 = 2
            if (r7 == r0) goto L64
            r0 = 3
            if (r7 == r0) goto L64
            r0 = 4
            if (r7 != r0) goto L5e
            goto L64
        L5e:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L64:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            e1.c r0 = e1.c.PREVIEW
            r7.append(r0)
            java.lang.String r0 = " or "
            r7.append(r0)
            e1.c r0 = e1.c.VIDEO_CAPTURE
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            if (r1 != 0) goto L7f
            goto L89
        L7f:
            r7 = r3
            goto L89
        L81:
            e1.c r7 = e1.c.IMAGE_CAPTURE
            java.lang.String r7 = r7.toString()
            if (r2 != 0) goto L7f
        L89:
            if (r7 == 0) goto L91
            g1.b$d r0 = new g1.b$d
            r0.<init>(r7, r6)
            return r0
        L91:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.a.d(d1.b, java.util.List):g1.b$d");
    }

    @Override // g1.c
    public g1.b a(m1 sessionConfig) {
        s.i(sessionConfig, "sessionConfig");
        List<a2> listK = sessionConfig.k();
        Set<d1.b> setH = sessionConfig.h();
        List<d1.b> listG = sessionConfig.g();
        if (setH.isEmpty() && listG.isEmpty()) {
            throw new IllegalArgumentException("Must have at least one required or preferred feature");
        }
        for (a2 a2Var : listK) {
            if (e1.c.INSTANCE.c(a2Var) == e1.c.UNDEFINED) {
                return new b.UnsupportedUseCase(a2Var);
            }
        }
        Iterator<T> it = setH.iterator();
        while (it.hasNext()) {
            b.UseCaseMissing useCaseMissingD = d((d1.b) it.next(), listK);
            if (useCaseMissingD != null) {
                return useCaseMissingD;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            b.UseCaseMissing useCaseMissingD2 = d((d1.b) obj, listK);
            if (useCaseMissingD2 != null) {
                y0.a("DefaultFeatureGroupResolver", "resolveFeatureGroup: filtered out preferred feature due to " + useCaseMissingD2);
            } else {
                useCaseMissingD2 = null;
            }
            if (useCaseMissingD2 == null) {
                arrayList.add(obj);
            }
        }
        y0.a("DefaultFeatureGroupResolver", "resolveFeatureGroup: filteredPreferredFeatures = " + arrayList);
        return c(this, sessionConfig, arrayList, 0, null, 12, null);
    }
}
