package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import java.util.concurrent.CancellationException;
import kotlin.InterfaceC3838h;
import kotlin.Metadata;

/* JADX INFO: compiled from: LifecycleRetainedValuesStoreOwner.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0002\r\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u0003R \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/platform/h2;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "viewId", "Landroidx/compose/ui/platform/h2$b;", "t", "(I)Landroidx/compose/ui/platform/h2$b;", "Ll30/j0;", "s", "Lf2/j0;", "Lf2/q0;", "b", "Lf2/j0;", "scopes", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h2 extends androidx.view.d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f2.j0<f2.q0<b>> scopes = f2.r.c();

    /* JADX INFO: compiled from: LifecycleRetainedValuesStoreOwner.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/h2$a;", "", "Lkotlin/Function0;", "Ll30/j0;", "action", "Lz3/h;", "a", "(Lz30/a;)Lz3/h;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a {
        InterfaceC3838h a(z30.a<l30.j0> action);
    }

    /* JADX INFO: compiled from: LifecycleRetainedValuesStoreOwner.android.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010!\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\n\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/ui/platform/h2$b;", "", "<init>", "()V", "Ll30/j0;", "h", "Landroidx/compose/ui/platform/h2$a;", "frameEndScheduler", "i", "(Landroidx/compose/ui/platform/h2$a;)V", "d", "e", "Landroidx/compose/ui/platform/g2;", "a", "Landroidx/compose/ui/platform/g2;", "_retainedValuesStore", "Li4/f;", "b", "Li4/f;", "()Li4/f;", "retainedValuesStore", "", "c", "Z", "()Z", "g", "(Z)V", "isInUse", "Lz3/h;", "value", "Lz3/h;", "f", "(Lz3/h;)V", "endRetainCancellationHandle", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final g2 _retainedValuesStore;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final i4.f retainedValuesStore;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean isInUse;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private InterfaceC3838h endRetainCancellationHandle;

        /* JADX INFO: compiled from: LifecycleRetainedValuesStoreOwner.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
            a() {
                super(0);
            }

            public final void a() {
                b.this._retainedValuesStore.b();
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        public b() {
            g2 g2Var = new g2(null, 1, null);
            this._retainedValuesStore = g2Var;
            this.retainedValuesStore = g2Var;
        }

        private final void f(InterfaceC3838h interfaceC3838h) {
            InterfaceC3838h interfaceC3838h2 = this.endRetainCancellationHandle;
            if (interfaceC3838h2 != null) {
                interfaceC3838h2.cancel();
            }
            this.endRetainCancellationHandle = interfaceC3838h;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final i4.f getRetainedValuesStore() {
            return this.retainedValuesStore;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsInUse() {
            return this.isInUse;
        }

        public final void d() {
            f(null);
            this._retainedValuesStore.a();
        }

        public final void e() {
            this.isInUse = false;
        }

        public final void g(boolean z11) {
            this.isInUse = z11;
        }

        public final void h() {
            if (this._retainedValuesStore.c()) {
                f(null);
            } else {
                this._retainedValuesStore.d();
            }
        }

        public final void i(a frameEndScheduler) {
            InterfaceC3838h interfaceC3838hA;
            if (this._retainedValuesStore.c()) {
                try {
                    interfaceC3838hA = frameEndScheduler.a(new a());
                } catch (CancellationException unused) {
                    this._retainedValuesStore.b();
                    interfaceC3838hA = null;
                }
                f(interfaceC3838hA);
            }
        }
    }

    @Override // androidx.view.d1
    protected void s() {
        f2.j0<f2.q0<b>> j0Var = this.scopes;
        int[] iArr = j0Var.keys;
        Object[] objArr = j0Var.values;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        int i14 = (i11 << 3) + i13;
                        int i15 = iArr[i14];
                        f2.q0 q0Var = (f2.q0) objArr[i14];
                        Object[] objArr2 = q0Var.content;
                        int i16 = q0Var._size;
                        for (int i17 = 0; i17 < i16; i17++) {
                            ((b) objArr2[i17]).d();
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final b t(int viewId) {
        Object obj;
        f2.j0<f2.q0<b>> j0Var = this.scopes;
        f2.q0<b> q0VarB = j0Var.b(viewId);
        if (q0VarB == null) {
            q0VarB = new f2.q0<>(1);
            j0Var.r(viewId, q0VarB);
        }
        f2.q0<b> q0Var = q0VarB;
        Object[] objArr = q0Var.content;
        int i11 = q0Var._size;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                obj = null;
                break;
            }
            obj = objArr[i12];
            if (!((b) obj).getIsInUse()) {
                break;
            }
            i12++;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            bVar = new b();
            q0Var.n(bVar);
        }
        bVar.g(true);
        return bVar;
    }
}
