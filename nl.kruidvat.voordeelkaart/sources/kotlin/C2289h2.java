package kotlin;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import com.adyen.threeds2.R;
import kotlin.AbstractC3818e0;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.s0;
import kr.b;
import kr.c;
import l30.j0;
import z30.p;

/* JADX INFO: renamed from: ix.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RememberComposeBitmapDescriptor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000\"\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\nX\u008a\u0084\u0002"}, d2 = {"", "", "keys", "Lkotlin/Function0;", "Ll30/j0;", "content", "Lkr/b;", "c", "([Ljava/lang/Object;Lz30/p;Lz3/q;I)Lkr/b;", "Landroid/view/ViewGroup;", "parent", "Lz3/e0;", "compositionContext", "e", "(Landroid/view/ViewGroup;Lz3/e0;Lz30/p;)Lkr/b;", "currentContent", "maps-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2289h2 {
    public static final b c(Object[] keys, p<? super InterfaceC3901q, ? super Integer, j0> content, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(keys, "keys");
        s.i(content, "content");
        interfaceC3901q.D(1029749567);
        if (C3804c0.m()) {
            C3804c0.q(1029749567, i11, -1, "com.google.maps.android.compose.rememberComposeBitmapDescriptor (RememberComposeBitmapDescriptor.kt:22)");
        }
        Object objQ = interfaceC3901q.Q(AndroidCompositionLocals_androidKt.h());
        s.g(objQ, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) objQ;
        AbstractC3818e0 abstractC3818e0E = C3873m.e(interfaceC3901q, 0);
        InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(content, interfaceC3901q, (i11 >> 3) & 14);
        s0 s0Var = new s0(4);
        s0Var.a(viewGroup);
        s0Var.a(abstractC3818e0E);
        s0Var.a(d(interfaceC3928t5P));
        s0Var.b(keys);
        Object[] objArrD = s0Var.d(new Object[s0Var.c()]);
        interfaceC3901q.D(-568225417);
        boolean zX = false;
        for (Object obj : objArrD) {
            zX |= interfaceC3901q.X(obj);
        }
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = e(viewGroup, abstractC3818e0E, d(interfaceC3928t5P));
            interfaceC3901q.w(objE);
        }
        interfaceC3901q.W();
        b bVar = (b) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p<InterfaceC3901q, Integer, j0> d(InterfaceC3928t5<? extends p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
        return (p) interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b e(ViewGroup viewGroup, AbstractC3818e0 abstractC3818e0, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
        Canvas canvas = new Canvas();
        Context context = viewGroup.getContext();
        s.h(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setParentCompositionContext(abstractC3818e0);
        composeView.setContent(pVar);
        viewGroup.addView(composeView);
        composeView.draw(canvas);
        composeView.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), Integer.MIN_VALUE));
        composeView.layout(0, 0, composeView.getMeasuredWidth(), composeView.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(composeView.getMeasuredWidth(), composeView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        s.h(bitmapCreateBitmap, "createBitmap(...)");
        composeView.draw(new Canvas(bitmapCreateBitmap));
        viewGroup.removeView(composeView);
        b bVarA = c.a(bitmapCreateBitmap);
        s.h(bVarA, "fromBitmap(...)");
        return bVarA;
    }
}
