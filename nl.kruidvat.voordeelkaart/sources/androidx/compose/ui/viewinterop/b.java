package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.compose.ui.platform.k2;
import androidx.compose.ui.platform.t3;
import androidx.compose.ui.viewinterop.b;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.a0;
import androidx.core.view.b0;
import androidx.core.view.z;
import androidx.view.C1400h1;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import f70.o0;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3818e0;
import kotlin.C2375b0;
import kotlin.C2396g1;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3880n;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import n5.f1;
import n5.q1;
import n5.r1;
import n5.s1;
import o4.m;
import u5.i0;
import u5.w;
import v4.f0;
import v4.l1;
import v4.w3;

/* JADX INFO: compiled from: AndroidViewHolder.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u0000 ç\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0084\u0001B9\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u001f\u0010!\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0014¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u001a¢\u0006\u0004\b#\u0010\u001cJ7\u0010)\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020$H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001aH\u0014¢\u0006\u0004\b1\u0010\u001cJ\u000f\u00102\u001a\u00020\u001aH\u0014¢\u0006\u0004\b2\u0010\u001cJ%\u00108\u001a\u0004\u0018\u0001072\b\u00104\u001a\u0004\u0018\u0001032\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0016¢\u0006\u0004\b<\u0010=J)\u0010@\u001a\u00020$2\u0006\u0010:\u001a\u00020\u000e2\b\u0010>\u001a\u0004\u0018\u0001052\u0006\u0010?\u001a\u00020$H\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u001a¢\u0006\u0004\bB\u0010\u001cJ\u0017\u0010D\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\nH\u0014¢\u0006\u0004\bD\u0010EJ\u0019\u0010H\u001a\u00020$2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020$H\u0016¢\u0006\u0004\bJ\u0010KJ/\u0010N\u001a\u00020$2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bP\u0010QJ/\u0010R\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010SJ\u001f\u0010T\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010UJG\u0010[\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\n2\u0006\u0010W\u001a\u00020\n2\u0006\u0010X\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n2\u0006\u0010M\u001a\u00020\n2\u0006\u0010Z\u001a\u000203H\u0016¢\u0006\u0004\b[\u0010\\J?\u0010]\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\n2\u0006\u0010W\u001a\u00020\n2\u0006\u0010X\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n2\u0006\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\b]\u0010^J7\u0010a\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\n2\u0006\u0010`\u001a\u00020\n2\u0006\u0010Z\u001a\u0002032\u0006\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\ba\u0010bJ/\u0010f\u001a\u00020$2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020c2\u0006\u0010e\u001a\u00020c2\u0006\u0010Z\u001a\u00020$H\u0016¢\u0006\u0004\bf\u0010gJ'\u0010h\u001a\u00020$2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020c2\u0006\u0010e\u001a\u00020cH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020$H\u0016¢\u0006\u0004\bj\u0010KJ\u001f\u0010n\u001a\u00020l2\u0006\u0010k\u001a\u00020\u000e2\u0006\u0010m\u001a\u00020lH\u0016¢\u0006\u0004\bn\u0010oJ'\u0010s\u001a\u00020\n2\u0006\u0010p\u001a\u00020\n2\u0006\u0010q\u001a\u00020\n2\u0006\u0010r\u001a\u00020\nH\u0002¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020l2\u0006\u0010m\u001a\u00020lH\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u00020w2\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zJ6\u0010\u0080\u0001\u001a\u00020{*\u00020{2\u0006\u0010|\u001a\u00020\n2\u0006\u0010}\u001a\u00020\n2\u0006\u0010~\u001a\u00020\n2\u0006\u0010\u007f\u001a\u00020\nH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010\u0082\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010\u0083\u0001R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000f\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0005\b\u0086\u0001\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R@\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0089\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0089\u00018\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0094\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R?\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0089\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0089\u00018\u0006@DX\u0086\u000e¢\u0006\u0017\n\u0005\b\u001d\u0010\u008c\u0001\u001a\u0006\b\u0095\u0001\u0010\u008e\u0001\"\u0006\b\u0096\u0001\u0010\u0090\u0001R?\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0089\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0089\u00018\u0006@DX\u0086\u000e¢\u0006\u0017\n\u0005\bR\u0010\u008c\u0001\u001a\u0006\b\u0098\u0001\u0010\u008e\u0001\"\u0006\b\u0099\u0001\u0010\u0090\u0001R3\u0010¡\u0001\u001a\u00030\u009b\u00012\b\u0010\u008a\u0001\u001a\u00030\u009b\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\bT\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R8\u0010¨\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u009b\u0001\u0012\u0004\u0012\u00020\u001a\u0018\u00010¢\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\ba\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R3\u0010¯\u0001\u001a\u00030©\u00012\b\u0010\u008a\u0001\u001a\u00030©\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b[\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R8\u0010²\u0001\u001a\u0012\u0012\u0005\u0012\u00030©\u0001\u0012\u0004\u0012\u00020\u001a\u0018\u00010¢\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u001b\u0010£\u0001\u001a\u0006\b°\u0001\u0010¥\u0001\"\u0006\b±\u0001\u0010§\u0001R7\u0010¹\u0001\u001a\u0005\u0018\u00010³\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010³\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b]\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R7\u0010À\u0001\u001a\u0005\u0018\u00010º\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010º\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\bN\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R\u0017\u0010Ã\u0001\u001a\u0002038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001a\u0010Ç\u0001\u001a\u00030Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001a\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R1\u0010Ì\u0001\u001a\u001b\u0012\u0007\u0012\u0005\u0018\u00010Ê\u0001\u0012\u0004\u0012\u00020\u001a\u0018\u00010¢\u0001j\u0005\u0018\u0001`Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010£\u0001R\u001e\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010\u008c\u0001R\u001e\u0010Ð\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010\u008c\u0001R7\u0010Ó\u0001\u001a\u0011\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001a\u0018\u00010¢\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\by\u0010£\u0001\u001a\u0006\bÑ\u0001\u0010¥\u0001\"\u0006\bÒ\u0001\u0010§\u0001R\u0015\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bu\u0010Â\u0001R\u0018\u0010Ô\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010\u0082\u0001R\u0019\u0010Ö\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010\u0082\u0001R\u0017\u0010Ù\u0001\u001a\u00030×\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bs\u0010Ø\u0001R\u0018\u0010Ú\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b#\u0010\u0093\u0001R\u001d\u0010à\u0001\u001a\u00030Û\u00018\u0006¢\u0006\u0010\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R\u0016\u0010â\u0001\u001a\u00020$8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bá\u0001\u0010KR\u0018\u0010æ\u0001\u001a\u00030ã\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bä\u0001\u0010å\u0001¨\u0006è\u0001"}, d2 = {"Landroidx/compose/ui/viewinterop/b;", "Landroid/view/ViewGroup;", "Landroidx/core/view/z;", "Lz3/n;", "Ln5/r1;", "Landroidx/core/view/b0;", "Landroid/content/Context;", "context", "Lz3/e0;", "parentContext", "", "compositeKeyHash", "Lg5/b;", "dispatcher", "Landroid/view/View;", "view", "Ln5/q1;", "owner", "<init>", "(Landroid/content/Context;Lz3/e0;ILg5/b;Landroid/view/View;Ln5/q1;)V", "Landroidx/compose/ui/viewinterop/InteropView;", "getInteropView", "()Landroid/view/View;", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "Ll30/j0;", "l", "()V", "g", "a", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "F", "", "changed", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "disallowIntercept", "requestDisallowInterceptTouchEvent", "(Z)V", "onAttachedToWindow", "onDetachedFromWindow", "", "location", "Landroid/graphics/Rect;", "dirty", "Landroid/view/ViewParent;", "invalidateChildInParent", "([ILandroid/graphics/Rect;)Landroid/view/ViewParent;", "child", "target", "onDescendantInvalidated", "(Landroid/view/View;Landroid/view/View;)V", "rectangle", "immediate", "requestChildRectangleOnScreen", "(Landroid/view/View;Landroid/graphics/Rect;Z)Z", "C", "visibility", "onWindowVisibilityChanged", "(I)V", "Landroid/graphics/Region;", "region", "gatherTransparentRegion", "(Landroid/graphics/Region;)Z", "shouldDelayChildPressedState", "()Z", "axes", "type", "n", "(Landroid/view/View;Landroid/view/View;II)Z", "getNestedScrollAxes", "()I", "h", "(Landroid/view/View;Landroid/view/View;II)V", "i", "(Landroid/view/View;I)V", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "consumed", "k", "(Landroid/view/View;IIIII[I)V", "m", "(Landroid/view/View;IIIII)V", "dx", "dy", "j", "(Landroid/view/View;II[II)V", "", "velocityX", "velocityY", "onNestedFling", "(Landroid/view/View;FFZ)Z", "onNestedPreFling", "(Landroid/view/View;FF)Z", "isNestedScrollingEnabled", "v", "Landroidx/core/view/WindowInsetsCompat;", "insets", "onApplyWindowInsets", "(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;", "min", "max", "preferred", "E", "(III)I", "B", "(Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;", "Landroidx/core/view/WindowInsetsAnimationCompat$a;", "bounds", "A", "(Landroidx/core/view/WindowInsetsAnimationCompat$a;)Landroidx/core/view/WindowInsetsAnimationCompat$a;", "Le7/d;", "left", "top", "right", "bottom", "z", "(Le7/d;IIII)Le7/d;", "I", "Lg5/b;", "c", "Landroid/view/View;", "getView", "d", "Ln5/q1;", "Lkotlin/Function0;", "value", "e", "Lz30/a;", "getUpdate", "()Lz30/a;", "setUpdate", "(Lz30/a;)V", "update", "f", "Z", "hasUpdateBlock", "getReset", "setReset", "reset", "getRelease", "setRelease", "release", "Lo4/m;", "Lo4/m;", "getModifier", "()Lo4/m;", "setModifier", "(Lo4/m;)V", "modifier", "Lkotlin/Function1;", "Lz30/l;", "getOnModifierChanged$ui", "()Lz30/l;", "setOnModifierChanged$ui", "(Lz30/l;)V", "onModifierChanged", "Ll6/e;", "Ll6/e;", "getDensity", "()Ll6/e;", "setDensity", "(Ll6/e;)V", "density", "getOnDensityChanged$ui", "setOnDensityChanged$ui", "onDensityChanged", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "setLifecycleOwner", "(Landroidx/lifecycle/LifecycleOwner;)V", "lifecycleOwner", "Lba/h;", "Lba/h;", "getSavedStateRegistryOwner", "()Lba/h;", "setSavedStateRegistryOwner", "(Lba/h;)V", "savedStateRegistryOwner", "o", "[I", "position", "Ll6/s;", "p", "J", "size", "q", "Landroidx/core/view/WindowInsetsCompat;", "Lu4/g;", "Landroidx/compose/ui/viewinterop/BringIntoViewRequester;", "bringIntoViewRequester", "x", "runUpdate", "y", "runInvalidate", "getOnRequestDisallowInterceptTouchEvent$ui", "setOnRequestDisallowInterceptTouchEvent$ui", "onRequestDisallowInterceptTouchEvent", "lastWidthMeasureSpec", m20.a.f49006c, "lastHeightMeasureSpec", "Landroidx/core/view/a0;", "Landroidx/core/view/a0;", "nestedScrollingParentHelper", "isDrawing", "Ln5/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Ln5/j0;", "getLayoutNode", "()Ln5/j0;", "layoutNode", "m1", "isValidOwnerScope", "Ln5/s1;", "getSnapshotObserver", "()Ln5/s1;", "snapshotObserver", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class b extends ViewGroup implements z, InterfaceC3880n, r1, b0 {
    public static final int M = 8;
    private static final z30.l<b, j0> N = C0051b.f5039b;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private z30.l<? super Boolean, j0> onRequestDisallowInterceptTouchEvent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final int[] location;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int lastWidthMeasureSpec;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private int lastHeightMeasureSpec;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final a0 nestedScrollingParentHelper;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private boolean isDrawing;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final n5.j0 layoutNode;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int compositeKeyHash;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final g5.b dispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final q1 owner;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> update;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean hasUpdateBlock;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> reset;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> release;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private o4.m modifier;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super o4.m, j0> onModifierChanged;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private l6.e density;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super l6.e, j0> onDensityChanged;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private LifecycleOwner lifecycleOwner;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private ba.h savedStateRegistryOwner;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int[] position;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private WindowInsetsCompat insets;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super u4.g, j0> bringIntoViewRequester;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> runUpdate;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> runInvalidate;

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/ui/viewinterop/b$a", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Landroidx/core/view/WindowInsetsAnimationCompat;", "animation", "Landroidx/core/view/WindowInsetsAnimationCompat$a;", "bounds", "e", "(Landroidx/core/view/WindowInsetsAnimationCompat;Landroidx/core/view/WindowInsetsAnimationCompat$a;)Landroidx/core/view/WindowInsetsAnimationCompat$a;", "Landroidx/core/view/WindowInsetsCompat;", "insets", "", "runningAnimations", "d", "(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends WindowInsetsAnimationCompat.Callback {
        a() {
            super(1);
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public WindowInsetsCompat d(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
            return b.this.B(insets);
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public WindowInsetsAnimationCompat.a e(WindowInsetsAnimationCompat animation, WindowInsetsAnimationCompat.a bounds) {
            return b.this.A(bounds);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/viewinterop/b;", "it", "Ll30/j0;", "b", "(Landroidx/compose/ui/viewinterop/b;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0051b extends u implements z30.l<b, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0051b f5039b = new C0051b();

        C0051b() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(z30.a aVar) {
            aVar.invoke();
        }

        public final void b(b bVar) {
            Handler handler = bVar.getHandler();
            final z30.a aVar = bVar.runUpdate;
            handler.post(new Runnable() { // from class: androidx.compose.ui.viewinterop.c
                @Override // java.lang.Runnable
                public final void run() {
                    b.C0051b.c(aVar);
                }
            });
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(b bVar) {
            b(bVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo4/m;", "it", "Ll30/j0;", "a", "(Lo4/m;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends u implements z30.l<o4.m, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n5.j0 f5040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o4.m f5041c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(n5.j0 j0Var, o4.m mVar) {
            super(1);
            this.f5040b = j0Var;
            this.f5041c = mVar;
        }

        public final void a(o4.m mVar) {
            this.f5040b.p(mVar.x(this.f5041c));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(o4.m mVar) {
            a(mVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll6/e;", "it", "Ll30/j0;", "a", "(Ll6/e;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends u implements z30.l<l6.e, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n5.j0 f5042b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(n5.j0 j0Var) {
            super(1);
            this.f5042b = j0Var;
        }

        public final void a(l6.e eVar) {
            this.f5042b.b(eVar);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(l6.e eVar) {
            a(eVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/q1;", "owner", "Ll30/j0;", "a", "(Ln5/q1;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends u implements z30.l<q1, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n5.j0 f5044c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(n5.j0 j0Var) {
            super(1);
            this.f5044c = j0Var;
        }

        public final void a(q1 q1Var) {
            androidx.compose.ui.platform.r rVar = q1Var instanceof androidx.compose.ui.platform.r ? (androidx.compose.ui.platform.r) q1Var : null;
            if (rVar != null) {
                rVar.o0(b.this, this.f5044c);
            }
            ViewParent parent = b.this.getView().getParent();
            b bVar = b.this;
            if (parent != bVar) {
                bVar.addView(bVar.getView());
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(q1 q1Var) {
            a(q1Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/q1;", "owner", "Ll30/j0;", "a", "(Ln5/q1;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends u implements z30.l<q1, j0> {
        g() {
            super(1);
        }

        public final void a(q1 q1Var) {
            if (o4.i.isViewFocusFixEnabled && b.this.hasFocus()) {
                q1Var.getFocusOwner().C(true);
            }
            androidx.compose.ui.platform.r rVar = q1Var instanceof androidx.compose.ui.platform.r ? (androidx.compose.ui.platform.r) q1Var : null;
            if (rVar != null) {
                rVar.a1(b.this);
            }
            b.this.removeAllViewsInLayout();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(q1 q1Var) {
            a(q1Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends u implements z30.l<x4.f, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n5.j0 f5053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f5054d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(n5.j0 j0Var, b bVar) {
            super(1);
            this.f5053c = j0Var;
            this.f5054d = bVar;
        }

        public final void a(x4.f fVar) {
            b bVar = b.this;
            n5.j0 j0Var = this.f5053c;
            b bVar2 = this.f5054d;
            l1 l1VarE = fVar.getDrawContext().e();
            if (bVar.getView().getVisibility() != 8) {
                bVar.isDrawing = true;
                q1 owner = j0Var.getOwner();
                androidx.compose.ui.platform.r rVar = owner instanceof androidx.compose.ui.platform.r ? (androidx.compose.ui.platform.r) owner : null;
                if (rVar != null) {
                    rVar.y0(bVar2, f0.d(l1VarE));
                }
                bVar.isDrawing = false;
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(x4.f fVar) {
            a(fVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll5/a0;", "it", "Ll30/j0;", "a", "(Ll5/a0;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends u implements z30.l<InterfaceC2371a0, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n5.j0 f5056c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(n5.j0 j0Var) {
            super(1);
            this.f5056c = j0Var;
        }

        public final void a(InterfaceC2371a0 interfaceC2371a0) {
            WindowInsets windowInsetsX;
            androidx.compose.ui.viewinterop.d.f(b.this, this.f5056c);
            b.this.owner.j(b.this);
            int i11 = b.this.position[0];
            int i12 = b.this.position[1];
            b.this.getView().getLocationOnScreen(b.this.position);
            long j11 = b.this.size;
            b.this.size = interfaceC2371a0.b();
            WindowInsetsCompat windowInsetsCompat = b.this.insets;
            if (windowInsetsCompat != null) {
                if ((i11 == b.this.position[0] && i12 == b.this.position[1] && l6.s.e(j11, b.this.size)) || (windowInsetsX = b.this.B(windowInsetsCompat).x()) == null) {
                    return;
                }
                b.this.getView().dispatchApplyWindowInsets(windowInsetsX);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC2371a0 interfaceC2371a0) {
            a(interfaceC2371a0);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "Lu4/g;", "Ll30/j0;", "Landroidx/compose/ui/viewinterop/BringIntoViewRequester;", "it", "a", "(Lz30/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class l extends u implements z30.l<z30.l<? super u4.g, ? extends j0>, j0> {
        l() {
            super(1);
        }

        public final void a(z30.l<? super u4.g, j0> lVar) {
            b.this.bringIntoViewRequester = lVar;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(z30.l<? super u4.g, ? extends j0> lVar) {
            a(lVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", f = "AndroidViewHolder.android.kt", l = {633, 635}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f5060c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f5061d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(boolean z11, b bVar, long j11, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f5059b = z11;
            this.f5060c = bVar;
            this.f5061d = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new m(this.f5059b, this.f5060c, this.f5061d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
        
            if (r11 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
        
            if (r11 == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r10.f5058a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r11)
                goto L5e
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                l30.v.b(r11)
                r6 = r10
                goto L3f
            L1f:
                l30.v.b(r11)
                boolean r11 = r10.f5059b
                if (r11 != 0) goto L45
                androidx.compose.ui.viewinterop.b r11 = r10.f5060c
                g5.b r4 = androidx.compose.ui.viewinterop.b.c(r11)
                l6.z$a r11 = l6.z.INSTANCE
                long r5 = r11.a()
                long r7 = r10.f5061d
                r10.f5058a = r3
                r9 = r10
                java.lang.Object r11 = r4.a(r5, r7, r9)
                r6 = r9
                if (r11 != r0) goto L3f
                goto L5d
            L3f:
                l6.z r11 = (l6.z) r11
                r11.getPackedValue()
                goto L63
            L45:
                r6 = r10
                androidx.compose.ui.viewinterop.b r11 = r6.f5060c
                g5.b r1 = androidx.compose.ui.viewinterop.b.c(r11)
                r11 = r2
                long r2 = r6.f5061d
                l6.z$a r4 = l6.z.INSTANCE
                long r4 = r4.a()
                r6.f5058a = r11
                java.lang.Object r11 = r1.a(r2, r4, r6)
                if (r11 != r0) goto L5e
            L5d:
                return r0
            L5e:
                l6.z r11 = (l6.z) r11
                r11.getPackedValue()
            L63:
                l30.j0 r11 = l30.j0.f45804a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.viewinterop.b.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", f = "AndroidViewHolder.android.kt", l = {644}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class n extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5062a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f5064c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(long j11, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f5064c = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new n(this.f5064c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((n) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f5062a;
            if (i11 == 0) {
                v.b(obj);
                g5.b bVar = b.this.dispatcher;
                long j11 = this.f5064c;
                this.f5062a = 1;
                if (bVar.c(j11, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class q extends u implements z30.a<j0> {
        q() {
            super(0);
        }

        public final void a() {
            b.this.getLayoutNode().Q0();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class r extends u implements z30.a<j0> {
        r() {
            super(0);
        }

        public final void a() {
            if (b.this.hasUpdateBlock && b.this.isAttachedToWindow()) {
                ViewParent parent = b.this.getView().getParent();
                b bVar = b.this;
                if (parent == bVar) {
                    s1 snapshotObserver = bVar.getSnapshotObserver();
                    snapshotObserver.observer.k(b.this, b.N, b.this.getUpdate());
                }
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    public b(Context context, AbstractC3818e0 abstractC3818e0, int i11, g5.b bVar, View view, q1 q1Var) {
        super(context);
        this.compositeKeyHash = i11;
        this.dispatcher = bVar;
        this.view = view;
        this.owner = q1Var;
        if (abstractC3818e0 != null) {
            t3.i(this, abstractC3818e0);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        ViewCompat.A0(this, new a());
        ViewCompat.u0(this, this);
        this.update = s.f5069b;
        this.reset = p.f5066b;
        this.release = o.f5065b;
        m.Companion companion = o4.m.INSTANCE;
        this.modifier = companion;
        this.density = l6.g.b(1.0f, 0.0f, 2, null);
        this.position = new int[2];
        this.size = l6.s.INSTANCE.a();
        this.runUpdate = new r();
        this.runInvalidate = new q();
        this.location = new int[2];
        this.lastWidthMeasureSpec = Integer.MIN_VALUE;
        this.lastHeightMeasureSpec = Integer.MIN_VALUE;
        this.nestedScrollingParentHelper = new a0(this);
        n5.j0 j0Var = new n5.j0(false, 0, 3, null);
        j0Var.U1(this);
        o4.m mVarX = C2396g1.a(s4.k.b(h5.j0.a(w.c(g5.d.a(companion, androidx.compose.ui.viewinterop.d.f5071a, bVar), true, i.f5051b), this), new j(j0Var, this)), new k(j0Var)).x(new androidx.compose.ui.viewinterop.f(new l()));
        j0Var.f(i11);
        j0Var.p(this.modifier.x(mVarX));
        this.onModifierChanged = new d(j0Var, mVarX);
        j0Var.b(this.density);
        this.onDensityChanged = new e(j0Var);
        j0Var.a2(new f(j0Var));
        j0Var.b2(new g());
        j0Var.n(new h(j0Var));
        this.layoutNode = j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowInsetsAnimationCompat.a A(WindowInsetsAnimationCompat.a bounds) {
        f1 f1VarA0 = this.layoutNode.a0();
        if (f1VarA0.d()) {
            long jD = l6.p.d(C2375b0.h(f1VarA0));
            int i11 = l6.o.i(jD);
            if (i11 < 0) {
                i11 = 0;
            }
            int iJ = l6.o.j(jD);
            int i12 = iJ < 0 ? 0 : iJ;
            long jB = C2375b0.f(f1VarA0).b();
            int i13 = (int) (jB >> 32);
            int i14 = (int) (jB & 4294967295L);
            long jB2 = f1VarA0.b();
            long jD2 = l6.p.d(f1VarA0.u0(u4.e.e((4294967295L & ((long) Float.floatToRawIntBits((int) (jB2 & 4294967295L)))) | (((long) Float.floatToRawIntBits((int) (jB2 >> 32))) << 32))));
            int i15 = i13 - l6.o.i(jD2);
            if (i15 < 0) {
                i15 = 0;
            }
            int iJ2 = i14 - l6.o.j(jD2);
            int i16 = iJ2 >= 0 ? iJ2 : 0;
            if (i11 != 0 || i12 != 0 || i15 != 0 || i16 != 0) {
                int i17 = i11;
                int i18 = i15;
                return new WindowInsetsAnimationCompat.a(z(bounds.a(), i17, i12, i18, i16), z(bounds.b(), i17, i12, i18, i16));
            }
        }
        return bounds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowInsetsCompat B(WindowInsetsCompat insets) {
        if (insets.m()) {
            f1 f1VarA0 = this.layoutNode.a0();
            if (f1VarA0.d()) {
                long jD = l6.p.d(C2375b0.h(f1VarA0));
                int i11 = l6.o.i(jD);
                if (i11 < 0) {
                    i11 = 0;
                }
                int iJ = l6.o.j(jD);
                if (iJ < 0) {
                    iJ = 0;
                }
                long jB = C2375b0.f(f1VarA0).b();
                int i12 = (int) (jB >> 32);
                int i13 = (int) (jB & 4294967295L);
                long jB2 = f1VarA0.b();
                long jD2 = l6.p.d(f1VarA0.u0(u4.e.e((((long) Float.floatToRawIntBits((int) (jB2 & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (jB2 >> 32))) << 32))));
                int i14 = i12 - l6.o.i(jD2);
                if (i14 < 0) {
                    i14 = 0;
                }
                int iJ2 = i13 - l6.o.j(jD2);
                int i15 = iJ2 < 0 ? 0 : iJ2;
                if (i11 != 0 || iJ != 0 || i14 != 0 || i15 != 0) {
                    return insets.n(i11, iJ, i14, i15);
                }
            }
        }
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(z30.a aVar) {
        aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int E(int min, int max, int preferred) {
        return (preferred >= 0 || min == max) ? View.MeasureSpec.makeMeasureSpec(f40.k.n(preferred, min, max), WXVideoFileObject.FILE_SIZE_LIMIT) : (preferred != -2 || max == Integer.MAX_VALUE) ? (preferred != -1 || max == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(max, WXVideoFileObject.FILE_SIZE_LIMIT) : View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s1 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            k5.a.c("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.owner.getSnapshotObserver();
    }

    private final e7.d z(e7.d dVar, int i11, int i12, int i13, int i14) {
        int i15 = dVar.f25006a - i11;
        if (i15 < 0) {
            i15 = 0;
        }
        int i16 = dVar.f25007b - i12;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = dVar.f25008c - i13;
        if (i17 < 0) {
            i17 = 0;
        }
        int i18 = dVar.f25009d - i14;
        return e7.d.b(i15, i16, i17, i18 >= 0 ? i18 : 0);
    }

    public final void C() {
        if (!this.isDrawing) {
            this.layoutNode.Q0();
            return;
        }
        View view = this.view;
        final z30.a<j0> aVar = this.runInvalidate;
        view.postOnAnimation(new Runnable() { // from class: androidx.compose.ui.viewinterop.a
            @Override // java.lang.Runnable
            public final void run() {
                b.D(aVar);
            }
        });
    }

    public final void F() {
        int i11;
        int i12 = this.lastWidthMeasureSpec;
        if (i12 == Integer.MIN_VALUE || (i11 = this.lastHeightMeasureSpec) == Integer.MIN_VALUE) {
            return;
        }
        measure(i12, i11);
    }

    @Override // kotlin.InterfaceC3880n
    public void a() {
        this.release.invoke();
    }

    @Override // kotlin.InterfaceC3880n
    public void g() {
        this.reset.invoke();
        removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        getLocationInWindow(this.location);
        int[] iArr = this.location;
        int i11 = iArr[0];
        region.op(i11, iArr[1], i11 + getWidth(), this.location[1] + getHeight(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final l6.e getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: getInteropView, reason: from getter */
    public final View getView() {
        return this.view;
    }

    public final n5.j0 getLayoutNode() {
        return this.layoutNode;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final o4.m getModifier() {
        return this.modifier;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.nestedScrollingParentHelper.a();
    }

    public final z30.l<l6.e, j0> getOnDensityChanged$ui() {
        return this.onDensityChanged;
    }

    public final z30.l<o4.m, j0> getOnModifierChanged$ui() {
        return this.onModifierChanged;
    }

    public final z30.l<Boolean, j0> getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.onRequestDisallowInterceptTouchEvent;
    }

    public final z30.a<j0> getRelease() {
        return this.release;
    }

    public final z30.a<j0> getReset() {
        return this.reset;
    }

    public final ba.h getSavedStateRegistryOwner() {
        return this.savedStateRegistryOwner;
    }

    public final z30.a<j0> getUpdate() {
        return this.update;
    }

    public final View getView() {
        return this.view;
    }

    @Override // androidx.core.view.y
    public void h(View child, View target, int axes, int type) {
        this.nestedScrollingParentHelper.c(child, target, axes, type);
    }

    @Override // androidx.core.view.y
    public void i(View target, int type) {
        this.nestedScrollingParentHelper.d(target, type);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] location, Rect dirty) {
        super.invalidateChildInParent(location, dirty);
        C();
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.view.isNestedScrollingEnabled();
    }

    @Override // androidx.core.view.y
    public void j(View target, int dx2, int dy2, int[] consumed, int type) {
        if (isNestedScrollingEnabled()) {
            g5.b bVar = this.dispatcher;
            float fG = androidx.compose.ui.viewinterop.d.g(dx2);
            long jD = bVar.d(u4.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.d.g(dy2))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32)), androidx.compose.ui.viewinterop.d.i(type));
            consumed[0] = k2.b(Float.intBitsToFloat((int) (jD >> 32)));
            consumed[1] = k2.b(Float.intBitsToFloat((int) (jD & 4294967295L)));
        }
    }

    @Override // androidx.core.view.z
    public void k(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, int[] consumed) {
        if (isNestedScrollingEnabled()) {
            g5.b bVar = this.dispatcher;
            float fG = androidx.compose.ui.viewinterop.d.g(dxConsumed);
            long jE = u4.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.d.g(dyConsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32));
            float fG2 = androidx.compose.ui.viewinterop.d.g(dxUnconsumed);
            long jB = bVar.b(jE, u4.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.d.g(dyUnconsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG2) << 32)), androidx.compose.ui.viewinterop.d.i(type));
            consumed[0] = k2.b(Float.intBitsToFloat((int) (jB >> 32)));
            consumed[1] = k2.b(Float.intBitsToFloat((int) (jB & 4294967295L)));
        }
    }

    @Override // kotlin.InterfaceC3880n
    public void l() {
        if (this.view.getParent() != this) {
            addView(this.view);
        } else {
            this.reset.invoke();
        }
    }

    @Override // androidx.core.view.y
    public void m(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        if (isNestedScrollingEnabled()) {
            g5.b bVar = this.dispatcher;
            float fG = androidx.compose.ui.viewinterop.d.g(dxConsumed);
            long jE = u4.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.d.g(dyConsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32));
            float fG2 = androidx.compose.ui.viewinterop.d.g(dxUnconsumed);
            bVar.b(jE, u4.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.d.g(dyUnconsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG2) << 32)), androidx.compose.ui.viewinterop.d.i(type));
        }
    }

    @Override // n5.r1
    public boolean m1() {
        return isAttachedToWindow();
    }

    @Override // androidx.core.view.y
    public boolean n(View child, View target, int axes, int type) {
        return ((axes & 2) == 0 && (axes & 1) == 0) ? false : true;
    }

    @Override // androidx.core.view.b0
    public WindowInsetsCompat onApplyWindowInsets(View v11, WindowInsetsCompat insets) {
        this.insets = new WindowInsetsCompat(insets);
        return B(insets);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.runUpdate.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View child, View target) {
        super.onDescendantInvalidated(child, target);
        C();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().i(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        this.view.layout(0, 0, r11 - l11, b11 - t11);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
            return;
        }
        if (this.view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        this.view.measure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(this.view.getMeasuredWidth(), this.view.getMeasuredHeight());
        this.lastWidthMeasureSpec = widthMeasureSpec;
        this.lastHeightMeasureSpec = heightMeasureSpec;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float velocityX, float velocityY, boolean consumed) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        f70.k.d(this.dispatcher.e(), null, null, new m(consumed, this, l6.a0.a(androidx.compose.ui.viewinterop.d.h(velocityX), androidx.compose.ui.viewinterop.d.h(velocityY)), null), 3, null);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float velocityX, float velocityY) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        f70.k.d(this.dispatcher.e(), null, null, new n(l6.a0.a(androidx.compose.ui.viewinterop.d.h(velocityX), androidx.compose.ui.viewinterop.d.h(velocityY)), null), 3, null);
        return false;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View child, Rect rectangle, boolean immediate) {
        z30.l<? super u4.g, j0> lVar = this.bringIntoViewRequester;
        if (lVar == null) {
            return true;
        }
        lVar.invoke(rectangle != null ? w3.e(rectangle) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        z30.l<? super Boolean, j0> lVar = this.onRequestDisallowInterceptTouchEvent;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(disallowIntercept));
        }
        super.requestDisallowInterceptTouchEvent(disallowIntercept);
    }

    public final void setDensity(l6.e eVar) {
        if (eVar != this.density) {
            this.density = eVar;
            z30.l<? super l6.e, j0> lVar = this.onDensityChanged;
            if (lVar != null) {
                lVar.invoke(eVar);
            }
        }
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != this.lifecycleOwner) {
            this.lifecycleOwner = lifecycleOwner;
            C1400h1.b(this, lifecycleOwner);
        }
    }

    public final void setModifier(o4.m mVar) {
        if (mVar != this.modifier) {
            this.modifier = mVar;
            z30.l<? super o4.m, j0> lVar = this.onModifierChanged;
            if (lVar != null) {
                lVar.invoke(mVar);
            }
        }
    }

    public final void setOnDensityChanged$ui(z30.l<? super l6.e, j0> lVar) {
        this.onDensityChanged = lVar;
    }

    public final void setOnModifierChanged$ui(z30.l<? super o4.m, j0> lVar) {
        this.onModifierChanged = lVar;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(z30.l<? super Boolean, j0> lVar) {
        this.onRequestDisallowInterceptTouchEvent = lVar;
    }

    protected final void setRelease(z30.a<j0> aVar) {
        this.release = aVar;
    }

    protected final void setReset(z30.a<j0> aVar) {
        this.reset = aVar;
    }

    public final void setSavedStateRegistryOwner(ba.h hVar) {
        if (hVar != this.savedStateRegistryOwner) {
            this.savedStateRegistryOwner = hVar;
            ba.l.b(this, hVar);
        }
    }

    protected final void setUpdate(z30.a<j0> aVar) {
        this.update = aVar;
        this.hasUpdateBlock = true;
        this.runUpdate.invoke();
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class o extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f5065b = new o();

        o() {
            super(0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class p extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p f5066b = new p();

        p() {
            super(0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class s extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final s f5069b = new s();

        s() {
            super(0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J)\u0010\u000f\u001a\u00020\u000e*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J)\u0010\u0016\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"androidx/compose/ui/viewinterop/b$h", "Ll5/v0;", "", OTUXParamsKeys.OT_UX_HEIGHT, "c", "(I)I", OTUXParamsKeys.OT_UX_WIDTH, "b", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "a", "(Ll5/w;Ljava/util/List;I)I", "d", "i", "j", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n5.j0 f5047b;

        /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.b$h$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0052b extends u implements z30.l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f5049b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ n5.j0 f5050c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0052b(b bVar, n5.j0 j0Var) {
                super(1);
                this.f5049b = bVar;
                this.f5050c = j0Var;
            }

            public final void a(AbstractC2444s1.a aVar) {
                androidx.compose.ui.viewinterop.d.f(this.f5049b, this.f5050c);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        h(n5.j0 j0Var) {
            this.f5047b = j0Var;
        }

        private final int b(int width) {
            b bVar = b.this;
            ViewGroup.LayoutParams layoutParams = bVar.getLayoutParams();
            kotlin.jvm.internal.s.f(layoutParams);
            bVar.measure(bVar.E(0, width, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return b.this.getMeasuredHeight();
        }

        private final int c(int height) {
            b bVar = b.this;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            b bVar2 = b.this;
            ViewGroup.LayoutParams layoutParams = bVar2.getLayoutParams();
            kotlin.jvm.internal.s.f(layoutParams);
            bVar.measure(iMakeMeasureSpec, bVar2.E(0, height, layoutParams.height));
            return b.this.getMeasuredWidth();
        }

        @Override // kotlin.InterfaceC2455v0
        public int a(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            return c(i11);
        }

        @Override // kotlin.InterfaceC2455v0
        public int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            return c(i11);
        }

        @Override // kotlin.InterfaceC2455v0
        public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            if (b.this.getChildCount() == 0) {
                return InterfaceC2461x0.U1(interfaceC2461x0, l6.c.n(j11), l6.c.m(j11), null, a.f5048b, 4, null);
            }
            if (l6.c.n(j11) != 0) {
                b.this.getChildAt(0).setMinimumWidth(l6.c.n(j11));
            }
            if (l6.c.m(j11) != 0) {
                b.this.getChildAt(0).setMinimumHeight(l6.c.m(j11));
            }
            b bVar = b.this;
            int iN = l6.c.n(j11);
            int iL = l6.c.l(j11);
            ViewGroup.LayoutParams layoutParams = b.this.getLayoutParams();
            kotlin.jvm.internal.s.f(layoutParams);
            int iE = bVar.E(iN, iL, layoutParams.width);
            b bVar2 = b.this;
            int iM = l6.c.m(j11);
            int iK = l6.c.k(j11);
            ViewGroup.LayoutParams layoutParams2 = b.this.getLayoutParams();
            kotlin.jvm.internal.s.f(layoutParams2);
            bVar.measure(iE, bVar2.E(iM, iK, layoutParams2.height));
            return InterfaceC2461x0.U1(interfaceC2461x0, b.this.getMeasuredWidth(), b.this.getMeasuredHeight(), null, new C0052b(b.this, this.f5047b), 4, null);
        }

        @Override // kotlin.InterfaceC2455v0
        public int i(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            return b(i11);
        }

        @Override // kotlin.InterfaceC2455v0
        public int j(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            return b(i11);
        }

        /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends u implements z30.l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f5048b = new a();

            a() {
                super(1);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }

            public final void a(AbstractC2444s1.a aVar) {
            }
        }
    }

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 0, 0})
    static final class i extends u implements z30.l<i0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f5051b = new i();

        i() {
            super(1);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
            a(i0Var);
            return j0.f45804a;
        }

        public final void a(i0 i0Var) {
        }
    }
}
