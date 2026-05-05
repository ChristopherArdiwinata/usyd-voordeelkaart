package a2;

import a2.k;
import android.content.Context;
import androidx.view.LifecycleOwner;
import b1.a2;
import b1.r;
import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l1.n;
import z30.l;

/* JADX INFO: compiled from: ProcessCameraProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0016\u0010\u0015\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0013\"\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001f"}, d2 = {"La2/k;", "Lb1/r;", "La2/g;", "lifecycleCameraProvider", "<init>", "(La2/g;)V", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/f;", "Ljava/lang/Void;", "e", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/f;", "Ll30/j0;", "f", "()V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lb1/s;", "cameraSelector", "", "Lb1/a2;", "useCases", "Lb1/i;", "d", "(Landroidx/lifecycle/LifecycleOwner;Lb1/s;[Lb1/a2;)Lb1/i;", "a", "La2/g;", "", "()I", "configImplType", "b", "camera-lifecycle_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k f532c = new k(new g());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g lifecycleCameraProvider;

    /* JADX INFO: renamed from: a2.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"La2/k$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/f;", "La2/k;", "c", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/f;", "sAppInstance", "La2/k;", "camera-lifecycle_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k d(Void r02) {
            return k.f532c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k e(l lVar, Object obj) {
            return (k) lVar.invoke(obj);
        }

        public final com.google.common.util.concurrent.f<k> c(Context context) {
            s.i(context, "context");
            n7.g.g(context);
            com.google.common.util.concurrent.f fVarE = k.f532c.e(context);
            final l lVar = new l() { // from class: a2.i
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return k.Companion.d((Void) obj);
                }
            };
            com.google.common.util.concurrent.f<k> fVarX = n.x(fVarE, new p0.a() { // from class: a2.j
                @Override // p0.a
                public final Object apply(Object obj) {
                    return k.Companion.e(lVar, obj);
                }
            }, k1.a.a());
            s.h(fVarX, "transform(...)");
            return fVarX;
        }

        private Companion() {
        }
    }

    private k(g gVar) {
        this.lifecycleCameraProvider = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.google.common.util.concurrent.f<Void> e(Context context) {
        return this.lifecycleCameraProvider.v(context, null);
    }

    @Override // b1.r
    /* JADX INFO: renamed from: a */
    public int getConfigImplType() {
        return this.lifecycleCameraProvider.getConfigImplType();
    }

    public final b1.i d(LifecycleOwner lifecycleOwner, b1.s cameraSelector, a2... useCases) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(cameraSelector, "cameraSelector");
        s.i(useCases, "useCases");
        return this.lifecycleCameraProvider.n(lifecycleOwner, cameraSelector, (a2[]) Arrays.copyOf(useCases, useCases.length));
    }

    public final void f() {
        this.lifecycleCameraProvider.E();
    }
}
