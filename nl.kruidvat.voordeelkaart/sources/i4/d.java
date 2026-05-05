package i4;

import com.adyen.threeds2.R;
import f2.t0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ManagedRetainedValuesStore.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\"\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, d2 = {"Li4/d;", "Li4/f;", "<init>", "()V", "Ll30/j0;", "f", "a", "b", "e", "d", "", "Z", "isEnabled", "isDisposed", "c", "isContentComposed", "Lj4/b;", "", "Lf2/t0;", "keptExitedValues", "()Z", "isRetainingExitedValues", "runtime-retain"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f36550e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isDisposed;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isContentComposed;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean isEnabled = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> keptExitedValues = j4.b.c(null, 1, null);

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void f() {
        /*
            r15 = this;
            f2.t0<java.lang.Object, java.lang.Object> r0 = r15.keptExitedValues
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L6b
            r3 = 0
            r4 = r3
        Ld:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L66
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L64
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L60
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r10 instanceof f2.q0
            if (r11 == 0) goto L57
            java.lang.String r11 = "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>"
            kotlin.jvm.internal.s.g(r10, r11)
            f2.q0 r10 = (f2.q0) r10
            java.lang.Object[] r11 = r10.content
            int r10 = r10._size
            r12 = r3
        L47:
            if (r12 >= r10) goto L60
            r13 = r11[r12]
            boolean r14 = r13 instanceof i4.e
            if (r14 == 0) goto L54
            i4.e r13 = (i4.e) r13
            r13.a()
        L54:
            int r12 = r12 + 1
            goto L47
        L57:
            boolean r11 = r10 instanceof i4.e
            if (r11 == 0) goto L60
            i4.e r10 = (i4.e) r10
            r10.a()
        L60:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L64:
            if (r7 != r8) goto L6b
        L66:
            if (r4 == r2) goto L6b
            int r4 = r4 + 1
            goto Ld
        L6b:
            f2.t0<java.lang.Object, java.lang.Object> r0 = r15.keptExitedValues
            j4.b.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.d.f():void");
    }

    public final void a() {
        this.isEnabled = false;
        f();
    }

    public final void b() {
        this.isDisposed = true;
        a();
    }

    public final boolean c() {
        return this.isEnabled && !this.isContentComposed;
    }

    public void d() {
        if (this.isDisposed) {
            return;
        }
        if (this.isContentComposed) {
            j4.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
        }
        f();
        this.isContentComposed = true;
    }

    public void e() {
        if (this.isDisposed) {
            return;
        }
        if (!this.isContentComposed) {
            j4.a.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
        }
        if (!j4.b.d(this.keptExitedValues)) {
            j4.a.a("Attempted to start retaining exited values with pending exited values");
        }
        this.isContentComposed = false;
    }
}
