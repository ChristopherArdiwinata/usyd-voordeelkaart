package kotlin;

import android.os.Build;
import android.os.Trace;
import androidx.compose.runtime.snapshots.b;
import androidx.compose.runtime.snapshots.g;
import b6.m;
import com.adyen.threeds2.R;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.Metadata;
import l30.j0;
import l6.e;
import l6.u;
import x5.TextStyle;
import x5.b0;
import x5.c4;
import x5.s;
import z30.a;

/* JADX INFO: compiled from: BasicText.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\"\u001a\u0010#\u001a\u00020\u00128@X\u0081\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"", "text", "Lx5/b4;", "style", "Lb6/m$b;", "fontFamilyResolver", "Ll30/j0;", "d", "(Ljava/lang/String;Lx5/b4;Lb6/m$b;Lz3/q;I)V", "Lx5/e;", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "e", "(Lx5/e;Lx5/b4;Lb6/m$b;Ljava/util/List;Lz3/q;I)V", "", "textLength", "", "j", "(I)Z", "Lz3/l3;", "Ljava/util/concurrent/Executor;", "a", "Lz3/l3;", "getLocalBackgroundTextMeasurementExecutor", "()Lz3/l3;", "LocalBackgroundTextMeasurementExecutor", "b", "Ljava/lang/Boolean;", "backingCoreCountSatisfactory", "i", "()Z", "getCoreCountSatisfactory$annotations", "()V", "coreCountSatisfactory", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<Executor> f11916a = C3881n0.j(new a() { // from class: c3.n0
        @Override // z30.a
        public final Object invoke() {
            return p0.h();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f11917b;

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f A[Catch: RejectedExecutionException -> 0x009c, TryCatch #0 {RejectedExecutionException -> 0x009c, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x0066, B:24:0x0071, B:26:0x0083, B:29:0x0097, B:28:0x008b, B:21:0x006c, B:13:0x004f), top: B:37:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final java.lang.String r8, final x5.TextStyle r9, final b6.m.b r10, kotlin.InterfaceC3901q r11, int r12) {
        /*
            boolean r0 = kotlin.C3804c0.m()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:68)"
            r2 = 1589371739(0x5ebbe35b, float:6.7693825E18)
            kotlin.C3804c0.q(r2, r12, r0, r1)
        Lf:
            z3.l3<java.util.concurrent.Executor> r0 = kotlin.p0.f11916a
            java.lang.Object r0 = r11.Q(r0)
            java.util.concurrent.Executor r0 = (java.util.concurrent.Executor) r0
            if (r0 == 0) goto La0
            int r1 = r8.length()
            boolean r1 = j(r1)
            if (r1 == 0) goto La0
            r1 = 1254274527(0x4ac2b5df, float:6380271.5)
            r11.Y(r1)
            z3.l3 r1 = androidx.compose.ui.platform.c1.n()
            java.lang.Object r1 = r11.Q(r1)
            r4 = r1
            l6.u r4 = (l6.u) r4
            z3.l3 r1 = androidx.compose.ui.platform.c1.h()
            java.lang.Object r1 = r11.Q(r1)
            r6 = r1
            l6.e r6 = (l6.e) r6
            r1 = r12 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r2 = 0
            r3 = 1
            r5 = 32
            if (r1 <= r5) goto L4f
            boolean r1 = r11.X(r9)     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            if (r1 != 0) goto L53
        L4f:
            r1 = r12 & 48
            if (r1 != r5) goto L55
        L53:
            r1 = r3
            goto L56
        L55:
            r1 = r2
        L56:
            int r5 = r4.ordinal()     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            boolean r5 = r11.d(r5)     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            r1 = r1 | r5
            r5 = r12 & 14
            r5 = r5 ^ 6
            r7 = 4
            if (r5 <= r7) goto L6c
            boolean r5 = r11.X(r8)     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            if (r5 != 0) goto L70
        L6c:
            r12 = r12 & 6
            if (r12 != r7) goto L71
        L70:
            r2 = r3
        L71:
            r12 = r1 | r2
            boolean r1 = r11.X(r6)     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            r12 = r12 | r1
            boolean r1 = r11.G(r10)     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            r12 = r12 | r1
            java.lang.Object r1 = r11.E()     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            if (r12 != 0) goto L8b
            z3.q$a r12 = kotlin.InterfaceC3901q.INSTANCE     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            java.lang.Object r12 = r12.a()     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            if (r1 != r12) goto L97
        L8b:
            c3.o0 r2 = new c3.o0     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            r5 = r8
            r3 = r9
            r7 = r10
            r2.<init>()     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            r11.w(r2)     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            r1 = r2
        L97:
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
            r0.execute(r1)     // Catch: java.util.concurrent.RejectedExecutionException -> L9c
        L9c:
            r11.R()
            goto La7
        La0:
            r8 = 1250991751(0x4a909e87, float:4738883.5)
            r11.Y(r8)
            goto L9c
        La7:
            boolean r8 = kotlin.C3804c0.m()
            if (r8 == 0) goto Lb0
            kotlin.C3804c0.p()
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.p0.d(java.lang.String, x5.b4, b6.m$b, z3.q, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f A[Catch: RejectedExecutionException -> 0x00a2, TryCatch #0 {RejectedExecutionException -> 0x00a2, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x006b, B:24:0x0076, B:26:0x0088, B:29:0x009d, B:28:0x0090, B:21:0x0071, B:13:0x004f), top: B:37:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final x5.e r9, final x5.TextStyle r10, final b6.m.b r11, final java.util.List<x5.e.Range<x5.Placeholder>> r12, kotlin.InterfaceC3901q r13, int r14) {
        /*
            boolean r0 = kotlin.C3804c0.m()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:102)"
            r2 = -650368117(0xffffffffd93c2b8b, float:-3.3103232E15)
            kotlin.C3804c0.q(r2, r14, r0, r1)
        Lf:
            z3.l3<java.util.concurrent.Executor> r0 = kotlin.p0.f11916a
            java.lang.Object r0 = r13.Q(r0)
            java.util.concurrent.Executor r0 = (java.util.concurrent.Executor) r0
            if (r0 == 0) goto La6
            int r1 = r9.length()
            boolean r1 = j(r1)
            if (r1 == 0) goto La6
            r1 = -518761746(0xffffffffe11452ee, float:-1.7100586E20)
            r13.Y(r1)
            z3.l3 r1 = androidx.compose.ui.platform.c1.n()
            java.lang.Object r1 = r13.Q(r1)
            r4 = r1
            l6.u r4 = (l6.u) r4
            z3.l3 r1 = androidx.compose.ui.platform.c1.h()
            java.lang.Object r1 = r13.Q(r1)
            r7 = r1
            l6.e r7 = (l6.e) r7
            r1 = r14 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r2 = 0
            r3 = 1
            r5 = 32
            if (r1 <= r5) goto L4f
            boolean r1 = r13.X(r10)     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            if (r1 != 0) goto L53
        L4f:
            r1 = r14 & 48
            if (r1 != r5) goto L55
        L53:
            r1 = r3
            goto L56
        L55:
            r1 = r2
        L56:
            int r5 = r4.ordinal()     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            boolean r5 = r13.d(r5)     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            r1 = r1 | r5
            boolean r5 = r13.G(r12)     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            r1 = r1 | r5
            r5 = r14 & 14
            r5 = r5 ^ 6
            r6 = 4
            if (r5 <= r6) goto L71
            boolean r5 = r13.X(r9)     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            if (r5 != 0) goto L75
        L71:
            r14 = r14 & 6
            if (r14 != r6) goto L76
        L75:
            r2 = r3
        L76:
            r14 = r1 | r2
            boolean r1 = r13.X(r7)     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            r14 = r14 | r1
            boolean r1 = r13.G(r11)     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            r14 = r14 | r1
            java.lang.Object r1 = r13.E()     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            if (r14 != 0) goto L90
            z3.q$a r14 = kotlin.InterfaceC3901q.INSTANCE     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            java.lang.Object r14 = r14.a()     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            if (r1 != r14) goto L9d
        L90:
            c3.m0 r2 = new c3.m0     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            r6 = r9
            r3 = r10
            r8 = r11
            r5 = r12
            r2.<init>()     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            r13.w(r2)     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            r1 = r2
        L9d:
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.util.concurrent.RejectedExecutionException -> La2
            r0.execute(r1)     // Catch: java.util.concurrent.RejectedExecutionException -> La2
        La2:
            r13.R()
            goto Lad
        La6:
            r9 = -523310345(0xffffffffe0ceeaf7, float:-1.1928001E20)
            r13.Y(r9)
            goto La2
        Lad:
            boolean r9 = kotlin.C3804c0.m()
            if (r9 == 0) goto Lb6
            kotlin.C3804c0.p()
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.p0.e(x5.e, x5.b4, b6.m$b, java.util.List, z3.q, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(TextStyle textStyle, u uVar, String str, e eVar, m.b bVar) {
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            b bVarO = g.Companion.o(g.INSTANCE, null, null, 3, null);
            try {
                g gVarL = bVarO.l();
                try {
                    b0.b(str, c4.d(textStyle, uVar), kotlin.collections.u.n(), eVar, bVar, null, 32, null).a();
                    j0 j0Var = j0.f45804a;
                    bVarO.s(gVarL);
                    bVarO.C().a();
                    bVarO.d();
                } catch (Throwable th2) {
                    bVarO.s(gVarL);
                    throw th2;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(TextStyle textStyle, u uVar, List list, x5.e eVar, e eVar2, m.b bVar) {
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            b bVarO = g.Companion.o(g.INSTANCE, null, null, 3, null);
            try {
                g gVarL = bVarO.l();
                try {
                    TextStyle textStyleD = c4.d(textStyle, uVar);
                    if (list == null) {
                        list = kotlin.collections.u.n();
                    }
                    new s(eVar, textStyleD, list, eVar2, bVar).a();
                    j0 j0Var = j0.f45804a;
                    bVarO.s(gVarL);
                    bVarO.C().a();
                    bVarO.d();
                } catch (Throwable th2) {
                    bVarO.s(gVarL);
                    throw th2;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor h() {
        return null;
    }

    public static final boolean i() {
        if (f11917b == null) {
            f11917b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
        }
        Boolean bool = f11917b;
        kotlin.jvm.internal.s.f(bool);
        return bool.booleanValue();
    }

    public static final boolean j(int i11) {
        return Build.VERSION.SDK_INT >= 28 && i11 >= 8 && i11 < 1000 && i();
    }
}
