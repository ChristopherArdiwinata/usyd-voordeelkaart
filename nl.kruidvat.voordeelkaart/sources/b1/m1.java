package b1;

import android.util.Range;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.core.util.Consumer;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SessionConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0013\u0010\u0017\u001a\u00020\u0012*\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b-\u0010#R\u001a\u00101\u001a\u00020\n8WX\u0096D¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R<\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f022\u0012\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u00104\u001a\u0004\b'\u00105R$\u0010:\u001a\u0002072\u0006\u00103\u001a\u0002078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00108\u001a\u0004\b+\u00109R\u001a\u0010<\u001a\u00020;8WX\u0096D¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lb1/m1;", "", "", "Lb1/a2;", "useCases", "Lb1/b2;", "viewPort", "Lb1/j;", "effects", "Landroid/util/Range;", "", "frameRateRange", "", "Ld1/b;", "requiredFeatureGroup", "preferredFeatureGroup", "<init>", "(Ljava/util/List;Lb1/b2;Ljava/util/List;Landroid/util/Range;Ljava/util/Set;Ljava/util/List;)V", "Ll30/j0;", "p", "()V", "o", "q", "n", "(Lb1/a2;)V", "", "j", "(Lb1/a2;)Ljava/lang/String;", "a", "Lb1/b2;", "l", "()Lb1/b2;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "Landroid/util/Range;", "f", "()Landroid/util/Range;", "d", "Ljava/util/Set;", "h", "()Ljava/util/Set;", "e", "g", "k", "I", "i", "()I", "sessionType", "Landroidx/core/util/Consumer;", "value", "Landroidx/core/util/Consumer;", "()Landroidx/core/util/Consumer;", "featureSelectionListener", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "()Ljava/util/concurrent/Executor;", "featureSelectionListenerExecutor", "", "isLegacy", "Z", "m", "()Z", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b2 viewPort;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<j> effects;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Range<Integer> frameRateRange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Set<d1.b> requiredFeatureGroup;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<d1.b> preferredFeatureGroup;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<a2> useCases;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int sessionType;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Consumer<Set<d1.b>> featureSelectionListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Executor featureSelectionListenerExecutor;

    /* JADX INFO: compiled from: SessionConfig.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9480a;

        static {
            int[] iArr = new int[f1.b.values().length];
            try {
                iArr[f1.b.DYNAMIC_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f1.b.FPS_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f1.b.VIDEO_STABILIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f1.b.IMAGE_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f9480a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m1(List<? extends a2> useCases, b2 b2Var, List<? extends j> effects, Range<Integer> frameRateRange, Set<? extends d1.b> requiredFeatureGroup, List<? extends d1.b> preferredFeatureGroup) {
        kotlin.jvm.internal.s.i(useCases, "useCases");
        kotlin.jvm.internal.s.i(effects, "effects");
        kotlin.jvm.internal.s.i(frameRateRange, "frameRateRange");
        kotlin.jvm.internal.s.i(requiredFeatureGroup, "requiredFeatureGroup");
        kotlin.jvm.internal.s.i(preferredFeatureGroup, "preferredFeatureGroup");
        this.viewPort = b2Var;
        this.effects = effects;
        this.frameRateRange = frameRateRange;
        this.requiredFeatureGroup = requiredFeatureGroup;
        this.preferredFeatureGroup = preferredFeatureGroup;
        this.useCases = kotlin.collections.u.i0(useCases);
        this.featureSelectionListener = new Consumer() { // from class: b1.l1
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                m1.b((Set) obj);
            }
        };
        ScheduledExecutorService scheduledExecutorServiceD = k1.a.d();
        kotlin.jvm.internal.s.h(scheduledExecutorServiceD, "mainThreadExecutor(...)");
        this.featureSelectionListenerExecutor = scheduledExecutorServiceD;
        p();
        o();
    }

    private final String j(a2 a2Var) {
        return a2Var instanceof g1 ? "Preview" : a2Var instanceof p0 ? "ImageCapture" : a2Var instanceof androidx.camera.core.g ? "ImageAnalysis" : CameraUseCaseAdapter.d0(a2Var) ? "VideoCapture" : "UseCase";
    }

    private final void n(a2 a2Var) {
        String str;
        String str2;
        String str3;
        String strJ = j(a2Var);
        f1.b bVarA = e1.c.INSTANCE.a(a2Var);
        if (bVarA == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("A ");
        kotlin.jvm.internal.s.f(bVarA);
        sb2.append(bVarA.name());
        sb2.append(" value is set to ");
        sb2.append(strJ);
        sb2.append(" despite using feature groups. Do not use APIs like ");
        sb2.append(strJ);
        sb2.append(".Builder.");
        int[] iArr = a.f9480a;
        int i11 = iArr[bVarA.ordinal()];
        if (i11 == 1) {
            str = "setDynamicRange";
        } else if (i11 == 2) {
            str = "setTargetFrameRateRange";
        } else if (i11 == 3) {
            str = CameraUseCaseAdapter.d0(a2Var) ? "setVideoStabilizationEnabled" : "setPreviewStabilizationEnabled";
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "setOutputFormat";
        }
        sb2.append(str);
        sb2.append(" while using feature groups. If ");
        int i12 = iArr[bVarA.ordinal()];
        if (i12 == 1) {
            str2 = "HDR";
        } else if (i12 == 2) {
            str2 = "60 FPS";
        } else if (i12 == 3) {
            str2 = "stabilization";
        } else {
            if (i12 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "JPEG_R output format";
        }
        sb2.append(str2);
        sb2.append(" is required, instead set ");
        int i13 = iArr[bVarA.ordinal()];
        if (i13 == 1) {
            str3 = "GroupableFeature.HDR_HLG10";
        } else if (i13 == 2) {
            str3 = "GroupableFeature.FPS_60";
        } else if (i13 == 3) {
            str3 = "GroupableFeature.PREVIEW_STABILIZATION";
        } else {
            if (i13 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str3 = "GroupableFeature.IMAGE_ULTRA_HDR";
        }
        sb2.append(str3);
        sb2.append(" as either a required or preferred feature.");
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    private final void o() {
        if (this.requiredFeatureGroup.isEmpty() && this.preferredFeatureGroup.isEmpty()) {
            return;
        }
        q();
        if (kotlin.collections.u.i0(this.preferredFeatureGroup).size() != this.preferredFeatureGroup.size()) {
            throw new IllegalArgumentException(("Duplicate values in preferredFeatures(" + this.preferredFeatureGroup + ')').toString());
        }
        Set setY0 = kotlin.collections.u.y0(this.requiredFeatureGroup, this.preferredFeatureGroup);
        if (!setY0.isEmpty()) {
            throw new IllegalArgumentException(("requiredFeatures and preferredFeatures have duplicate values: " + setY0).toString());
        }
        for (a2 a2Var : this.useCases) {
            if (e1.c.INSTANCE.c(a2Var) == e1.c.UNDEFINED) {
                throw new IllegalArgumentException((a2Var + " is not supported with feature group").toString());
            }
            n(a2Var);
        }
        if (!this.effects.isEmpty()) {
            throw new IllegalArgumentException("Effects aren't supported with feature group yet");
        }
    }

    private final void p() {
        if (kotlin.jvm.internal.s.e(this.frameRateRange, androidx.camera.core.impl.x.f4032a)) {
            return;
        }
        Iterator<a2> it = this.useCases.iterator();
        while (it.hasNext()) {
            if (it.next().e().e0()) {
                throw new IllegalArgumentException("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
            }
        }
    }

    private final void q() {
        Set<d1.b> set = this.requiredFeatureGroup;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((d1.b) it.next()).getFeatureTypeInternal());
        }
        for (f1.b bVar : kotlin.collections.u.i0(arrayList)) {
            Set<d1.b> set2 = this.requiredFeatureGroup;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set2) {
                if (((d1.b) obj).getFeatureTypeInternal() == bVar) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() > 1) {
                throw new IllegalArgumentException(("requiredFeatures has conflicting feature values: " + arrayList2).toString());
            }
        }
    }

    public final List<j> c() {
        return this.effects;
    }

    public final Consumer<Set<d1.b>> d() {
        return this.featureSelectionListener;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Executor getFeatureSelectionListenerExecutor() {
        return this.featureSelectionListenerExecutor;
    }

    public final Range<Integer> f() {
        return this.frameRateRange;
    }

    public final List<d1.b> g() {
        return this.preferredFeatureGroup;
    }

    public final Set<d1.b> h() {
        return this.requiredFeatureGroup;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public int getSessionType() {
        return this.sessionType;
    }

    public final List<a2> k() {
        return this.useCases;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final b2 getViewPort() {
        return this.viewPort;
    }

    public boolean m() {
        throw null;
    }

    public /* synthetic */ m1(List list, b2 b2Var, List list2, Range range, Set set, List list3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : b2Var, (i11 & 4) != 0 ? kotlin.collections.u.n() : list2, (i11 & 8) != 0 ? androidx.camera.core.impl.x.f4032a : range, (i11 & 16) != 0 ? kotlin.collections.a1.d() : set, (i11 & 32) != 0 ? kotlin.collections.u.n() : list3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Set set) {
    }
}
