package o3;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import e6.LocaleList;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3881n0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import x5.z3;

/* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001aU\u0010\u0017\u001a\u00020\u0015*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"J\u0010)\u001a$\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040 8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010(\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lo3/k0;", "selectedTextType", "Le6/e;", "localeList", "Lo3/w;", "h", "(Lo3/k0;Le6/e;Lz3/q;I)Lo3/w;", "Lo3/x1;", "", "text", "Lx5/z3;", "selection", "", "g", "(Lo3/x1;Ljava/lang/CharSequence;J)Z", "Le3/a;", "Landroid/content/Context;", "context", "editable", "platformSelectionBehaviors", "Lkotlin/Function1;", "Ll30/j0;", "child", "f", "(Le3/a;Landroid/content/Context;ZLjava/lang/CharSequence;Lx5/z3;Lo3/w;Lz30/l;)V", "Lz3/l3;", "Lp30/h;", "a", "Lz3/l3;", "getLocalTextClassifierCoroutineContext", "()Lz3/l3;", "LocalTextClassifierCoroutineContext", "Lkotlin/Function4;", "b", "Lz30/r;", "getPlatformSelectionBehaviorsFactory", "()Lz30/r;", "setPlatformSelectionBehaviorsFactory", "(Lz30/r;)V", "getPlatformSelectionBehaviorsFactory$annotations", "()V", "PlatformSelectionBehaviorsFactory", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<p30.h> f55824a = C3881n0.j(new z30.a() { // from class: o3.f0
        @Override // z30.a
        public final Object invoke() {
            return h0.c();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.r<? super p30.h, ? super Context, ? super k0, ? super LocaleList, ? extends w> f55825b = new z30.r() { // from class: o3.g0
        @Override // z30.r
        public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
            return h0.d((p30.h) obj, (Context) obj2, (k0) obj3, (LocaleList) obj4);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final p30.h c() {
        return f70.e1.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b0 d(p30.h hVar, Context context, k0 k0Var, LocaleList localeList) {
        return new b0(hVar, context, k0Var, localeList);
    }

    public static final void f(e3.a aVar, Context context, boolean z11, CharSequence charSequence, z3 z3Var, w wVar, z30.l<? super e3.a, l30.j0> lVar) {
        if (Build.VERSION.SDK_INT >= 28 && charSequence != null && z3Var != null && wVar != null && (wVar instanceof b0)) {
            ((b0) wVar).l(aVar, charSequence, z3Var.getPackedValue(), lVar);
            d3.e.b(aVar, context, z11, charSequence, z3Var.getPackedValue());
            return;
        }
        lVar.invoke(aVar);
        if (charSequence == null || z3Var == null) {
            return;
        }
        d3.e.b(aVar, context, z11, charSequence, z3Var.getPackedValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(TextClassificationResult textClassificationResult, CharSequence charSequence, long j11) {
        return z3.g(j11, textClassificationResult.getSelection()) && kotlin.jvm.internal.s.e(charSequence, textClassificationResult.getText());
    }

    public static final w h(k0 k0Var, LocaleList localeList, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(430530635);
        if (C3804c0.m()) {
            C3804c0.q(430530635, i11, -1, "androidx.compose.foundation.text.selection.rememberPlatformSelectionBehaviors (PlatformSelectionBehaviors.android.kt:95)");
        }
        if (Build.VERSION.SDK_INT < 28) {
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return null;
        }
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        p30.h hVar = (p30.h) interfaceC3901q.Q(f55824a);
        boolean zX = interfaceC3901q.X(hVar) | interfaceC3901q.X(context) | ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.d(k0Var.ordinal())) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(localeList)) || (i11 & 48) == 32);
        w wVarE = interfaceC3901q.E();
        if (zX || wVarE == InterfaceC3901q.INSTANCE.a()) {
            wVarE = f55825b.f(hVar, context, k0Var, localeList);
            interfaceC3901q.w(wVarE);
        }
        w wVar = (w) wVarE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return wVar;
    }
}
