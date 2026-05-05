package kotlin;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n2.s2;

/* JADX INFO: renamed from: x2.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrefetchScheduler.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0001\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\"\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lx2/y2;", "a", "(Lz3/q;I)Lx2/y2;", "x2/z2$a", "Lx2/z2$a;", "getRobolectricImpl$annotations", "()V", "RobolectricImpl", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3721z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f85665a;

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    static {
        /*
            java.lang.String r0 = android.os.Build.FINGERPRINT
            if (r0 == 0) goto L1d
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.s.h(r0, r1)
            java.lang.String r1 = "robolectric"
            boolean r0 = kotlin.jvm.internal.s.e(r0, r1)
            if (r0 == 0) goto L1d
            x2.z2$a r0 = new x2.z2$a
            r0.<init>()
            goto L1e
        L1d:
            r0 = 0
        L1e:
            kotlin.C3721z2.f85665a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3721z2.<clinit>():void");
    }

    public static final InterfaceC3717y2 a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1141871251, i11, -1, "androidx.compose.foundation.lazy.layout.rememberDefaultPrefetchScheduler (PrefetchScheduler.android.kt:36)");
        }
        InterfaceC3717y2 interfaceC3717y2 = f85665a;
        if (interfaceC3717y2 != null) {
            interfaceC3901q.Y(1345554384);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(1345603457);
            View view = (View) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.h());
            boolean zX = interfaceC3901q.X(view);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                int i12 = s2.f50789a;
                Object tag = view.getTag(i12);
                objE = tag instanceof InterfaceC3717y2 ? (InterfaceC3717y2) tag : null;
                if (objE == null) {
                    objE = new ViewOnAttachStateChangeListenerC3617b(view);
                    view.setTag(i12, objE);
                }
                interfaceC3901q.w(objE);
            }
            interfaceC3717y2 = (InterfaceC3717y2) objE;
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3717y2;
    }

    /* JADX INFO: renamed from: x2.z2$a */
    /* JADX INFO: compiled from: PrefetchScheduler.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"x2/z2$a", "Lx2/y2;", "Lx2/w2;", "prefetchRequest", "Ll30/j0;", "a", "(Lx2/w2;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3717y2 {
        a() {
        }

        @Override // kotlin.InterfaceC3717y2
        public void a(InterfaceC3709w2 prefetchRequest) {
        }
    }
}
