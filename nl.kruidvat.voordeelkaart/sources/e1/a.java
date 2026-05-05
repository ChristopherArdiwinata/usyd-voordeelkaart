package e1;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.w;
import b1.f0;
import com.adyen.threeds2.R;
import com.google.common.util.concurrent.f;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l1.n;

/* JADX INFO: compiled from: FeatureCombinationQuery.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Le1/a;", "", "Landroidx/camera/core/impl/w;", "sessionConfig", "", "b", "(Landroidx/camera/core/impl/w;)Z", "a", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f24627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f24626b = new C0350a();

    /* JADX INFO: renamed from: e1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FeatureCombinationQuery.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"e1/a$a", "Le1/a;", "Landroidx/camera/core/impl/w;", "sessionConfig", "", "b", "(Landroidx/camera/core/impl/w;)Z", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0350a implements a {
        C0350a() {
        }

        @Override // e1.a
        public boolean b(w sessionConfig) {
            s.i(sessionConfig, "sessionConfig");
            return false;
        }
    }

    /* JADX INFO: renamed from: e1.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FeatureCombinationQuery.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0001¨\u0006\u000f"}, d2 = {"Le1/a$b;", "", "<init>", "()V", "Landroidx/camera/core/impl/d0;", "Landroid/util/Size;", "resolution", "Lb1/f0;", "dynamicRange", "Landroidx/camera/core/impl/w$b;", "a", "(Landroidx/camera/core/impl/d0;Landroid/util/Size;Lb1/f0;)Landroidx/camera/core/impl/w$b;", "Le1/a;", "NO_OP_FEATURE_COMBINATION_QUERY", "Le1/a;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f24627a = new Companion();

        /* JADX INFO: renamed from: e1.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FeatureCombinationQuery.kt */
        @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"e1/a$b$a", "Landroidx/camera/core/impl/DeferrableSurface;", "Lcom/google/common/util/concurrent/f;", "Landroid/view/Surface;", "o", "()Lcom/google/common/util/concurrent/f;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0351a extends DeferrableSurface {
            C0351a(Size size, int i11) {
                super(size, i11);
            }

            @Override // androidx.camera.core.impl.DeferrableSurface
            protected f<Surface> o() {
                f<Surface> fVarP = n.p(null);
                s.h(fVarP, "immediateFuture(...)");
                return fVarP;
            }
        }

        private Companion() {
        }

        public final w.b a(d0<?> d0Var, Size resolution, f0 dynamicRange) {
            s.i(d0Var, "<this>");
            s.i(resolution, "resolution");
            s.i(dynamicRange, "dynamicRange");
            C0351a c0351a = new C0351a(resolution, d0Var.o());
            Class<?> clsB = c.INSTANCE.b(d0Var).b();
            if (clsB != null) {
                c0351a.p(clsB);
            }
            w.b bVarM = w.b.q(d0Var, resolution).m(c0351a, dynamicRange);
            s.h(bVarM, "addSurface(...)");
            return bVarM;
        }
    }

    static w.b a(d0<?> d0Var, Size size, f0 f0Var) {
        return INSTANCE.a(d0Var, size, f0Var);
    }

    boolean b(w sessionConfig);
}
