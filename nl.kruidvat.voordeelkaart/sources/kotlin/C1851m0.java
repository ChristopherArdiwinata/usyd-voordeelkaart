package kotlin;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.TaskStackBuilder;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelStore;
import androidx.view.b0;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import i70.g;
import i70.p0;
import j9.h;
import j9.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC1837i2;
import kotlin.C1840j1;
import kotlin.C1851m0;
import kotlin.C1886v1;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.z;
import m20.a;
import w60.k;
import z30.l;

/* JADX INFO: renamed from: e9.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 22\u00020\u0001:\u0003uqlB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ5\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00140\u00122\u0006\u0010\u0016\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0003¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J#\u0010*\u001a\u00060)R\u00020\u00002\u000e\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0'H\u0000¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0017¢\u0006\u0004\b,\u0010\u000eJ!\u0010-\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b-\u0010.J)\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0019H\u0007¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\bH\u0017¢\u0006\u0004\b4\u0010\u000eJ\u0019\u00106\u001a\u00020\"2\b\b\u0001\u00105\u001a\u00020\u0006H\u0017¢\u0006\u0004\b6\u00107J)\u00109\u001a\u00020\"2\b\b\u0001\u00105\u001a\u00020\u00062\u000e\u00108\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\bH\u0000¢\u0006\u0004\b;\u0010\u000eJ\u0019\u0010>\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010<H\u0017¢\u0006\u0004\b>\u0010?J'\u0010A\u001a\u0004\u0018\u00010\u001c2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\bA\u0010BJ3\u0010D\u001a\u0004\u0018\u00010\u001c*\u00020\u001c2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\b2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\bD\u0010EJ\u0019\u0010G\u001a\u00020\"2\b\b\u0001\u0010F\u001a\u00020\u0006H\u0017¢\u0006\u0004\bG\u00107J)\u0010H\u001a\u00020\"2\b\b\u0001\u0010F\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\bH\u0010:J3\u0010I\u001a\u00020\"2\b\b\u0001\u0010F\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\bI\u0010JJ=\u0010K\u001a\u00020\"2\b\b\u0001\u0010F\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\bK\u0010LJ#\u0010O\u001a\u00020\"2\u0006\u0010N\u001a\u00020M2\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0000¢\u0006\u0004\bO\u0010PJ\u0017\u0010S\u001a\u00020\"2\u0006\u0010R\u001a\u00020QH\u0017¢\u0006\u0004\bS\u0010TJ!\u0010U\u001a\u00020\"2\u0006\u0010R\u001a\u00020Q2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\bU\u0010VJ/\u0010W\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\bW\u0010XJ9\u0010Z\u001a\u00020\"\"\b\b\u0000\u0010Y*\u00020\u00012\u0006\u0010/\u001a\u00028\u00002\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\bZ\u0010[J\u000f\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\b_\u0010`J\u001f\u0010b\u001a\u00020\"2\u000e\u0010a\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\"2\u0006\u0010e\u001a\u00020dH\u0017¢\u0006\u0004\bf\u0010gJ\u0017\u0010j\u001a\u00020\"2\u0006\u0010i\u001a\u00020hH\u0017¢\u0006\u0004\bj\u0010kR\u0017\u0010\u0003\u001a\u00020\u00028G¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0014\u0010s\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001a\u0010y\u001a\u00020t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0086\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010\u000b\u001a\u0005\b\u0083\u0001\u0010\u000e\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008c\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u000bR\u001f\u0010\u0090\u0001\u001a\u00020~8VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b;\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0017\u0010\u0093\u0001\u001a\u00020\u00068BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R,\u0010\u0095\u0001\u001a\u00030\u0094\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u00018W@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R#\u0010\u009f\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009c\u00010\u009b\u00010\u009a\u00018F¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R,\u0010¦\u0001\u001a\u00030 \u00012\b\u0010¡\u0001\u001a\u00030 \u00018V@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010©\u0001\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001R\u001a\u0010¬\u0001\u001a\u0005\u0018\u00010\u009c\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R\u001c\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u00ad\u00018F¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010²\u0001\u001a\u0005\u0018\u00010\u009c\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010«\u0001¨\u0006³\u0001"}, d2 = {"Le9/m0;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "destinationId", "", "inclusive", "saveState", "Z", "(IZZ)Z", "i0", "()Z", "j0", "", "deepLink", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "newTask", a.f49006c, "([I[Landroid/os/Bundle;Z)Z", "", "q", "([I)Ljava/lang/String;", "Le9/j1;", "node", "Le9/v1;", "navOptions", "Le9/i2$a;", "navigatorExtras", "Ll30/j0;", "N", "(Le9/j1;Landroid/os/Bundle;Le9/v1;Le9/i2$a;)V", "k0", "()V", "Le9/i2;", "navigator", "Le9/m0$b;", "l", "(Le9/i2;)Le9/m0$b;", "V", "W", "(IZ)Z", "route", "X", "(Ljava/lang/String;ZZ)Z", "j", "(Ljava/lang/String;)Z", "U", "graphResId", "d0", "(I)V", "startDestinationArgs", "e0", "(ILandroid/os/Bundle;)V", "i", "Landroid/content/Intent;", "intent", "C", "(Landroid/content/Intent;)Z", "matchingDest", "m", "(ILe9/j1;)Le9/j1;", "searchChildren", "o", "(Le9/j1;IZLe9/j1;)Le9/j1;", "resId", "J", "K", i.f21760u, "(ILandroid/os/Bundle;Le9/v1;)V", "M", "(ILandroid/os/Bundle;Le9/v1;Le9/i2$a;)V", "Le9/h1;", "request", "l0", "(Le9/h1;Landroid/os/Bundle;)V", "Le9/l1;", "directions", "O", "(Le9/l1;)V", i.f21752m, "(Le9/l1;Le9/v1;)V", "R", "(Ljava/lang/String;Le9/v1;Le9/i2$a;)V", "T", "Q", "(Ljava/lang/Object;Le9/v1;Le9/i2$a;)V", "Le9/g1;", "k", "()Le9/g1;", "c0", "()Landroid/os/Bundle;", "navState", "b0", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "g0", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "h0", "(Landroidx/lifecycle/ViewModelStore;)V", "a", "Landroid/content/Context;", "r", "()Landroid/content/Context;", "Lj9/v;", "b", "Lj9/v;", "impl", "Lj9/h;", "c", "Lj9/h;", "x", "()Lj9/h;", "navContext", "Landroid/app/Activity;", "d", "Landroid/app/Activity;", "activity", "Le9/u1;", "e", "Le9/u1;", "inflater", "f", "getDeepLinkHandled$navigation_runtime_release", "setDeepLinkHandled$navigation_runtime_release", "(Z)V", "deepLinkHandled", "Landroidx/activity/b0;", "g", "Landroidx/activity/b0;", "onBackPressedCallback", "h", "enableOnBackPressedCallback", "Ll30/m;", "y", "()Le9/u1;", "navInflater", "v", "()I", "destinationCountOnBackStack", "Le9/n1;", "graph", "w", "()Le9/n1;", "f0", "(Le9/n1;)V", "Li70/p0;", "", "Le9/d0;", "B", "()Li70/p0;", "visibleEntries", "Le9/j2;", "value", "z", "()Le9/j2;", "setNavigatorProvider", "(Le9/j2;)V", "navigatorProvider", "u", "()Le9/j1;", "currentDestination", "s", "()Le9/d0;", "currentBackStackEntry", "Li70/g;", "t", "()Li70/g;", "currentBackStackEntryFlow", "A", "previousBackStackEntry", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C1851m0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f25176k = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v impl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final h navContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Activity activity;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private C1883u1 inflater;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean deepLinkHandled;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b0 onBackPressedCallback;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean enableOnBackPressedCallback;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final m navInflater;

    /* JADX INFO: renamed from: e9.m0$b */
    /* JADX INFO: compiled from: NavController.android.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0090\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\u000e\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u000bR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Le9/m0$b;", "Le9/k2;", "Le9/i2;", "Le9/j1;", "navigator", "<init>", "(Le9/m0;Le9/i2;)V", "Le9/d0;", "backStackEntry", "Ll30/j0;", "l", "(Le9/d0;)V", "q", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "b", "(Le9/j1;Landroid/os/Bundle;)Le9/d0;", "popUpTo", "", "saveState", "i", "(Le9/d0;Z)V", "j", "entry", "f", "k", "g", "Le9/i2;", "r", "()Le9/i2;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public class b extends AbstractC1845k2 {

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final AbstractC1837i2<? extends C1840j1> navigator;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ C1851m0 f25187h;

        public b(C1851m0 c1851m0, AbstractC1837i2<? extends C1840j1> navigator) {
            s.i(navigator, "navigator");
            this.f25187h = c1851m0;
            this.navigator = navigator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 s(b bVar, C1815d0 c1815d0) {
            super.f(c1815d0);
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 t(b bVar, C1815d0 c1815d0, boolean z11) {
            super.i(c1815d0, z11);
            return j0.f45804a;
        }

        @Override // kotlin.AbstractC1845k2
        public C1815d0 b(C1840j1 destination, Bundle arguments) {
            s.i(destination, "destination");
            return this.f25187h.impl.t(destination, arguments);
        }

        @Override // kotlin.AbstractC1845k2
        public void f(final C1815d0 entry) {
            s.i(entry, "entry");
            this.f25187h.impl.d0(this, entry, new z30.a() { // from class: e9.n0
                @Override // z30.a
                public final Object invoke() {
                    return C1851m0.b.s(this.f25190a, entry);
                }
            });
        }

        @Override // kotlin.AbstractC1845k2
        public void i(final C1815d0 popUpTo, final boolean saveState) {
            s.i(popUpTo, "popUpTo");
            this.f25187h.impl.l0(this, popUpTo, saveState, new z30.a() { // from class: e9.o0
                @Override // z30.a
                public final Object invoke() {
                    return C1851m0.b.t(this.f25204a, popUpTo, saveState);
                }
            });
        }

        @Override // kotlin.AbstractC1845k2
        public void j(C1815d0 popUpTo, boolean saveState) {
            s.i(popUpTo, "popUpTo");
            super.j(popUpTo, saveState);
        }

        @Override // kotlin.AbstractC1845k2
        public void k(C1815d0 entry) {
            s.i(entry, "entry");
            super.k(entry);
            this.f25187h.impl.z0(entry);
        }

        @Override // kotlin.AbstractC1845k2
        public void l(C1815d0 backStackEntry) {
            s.i(backStackEntry, "backStackEntry");
            this.f25187h.impl.A0(this, backStackEntry);
        }

        public final void q(C1815d0 backStackEntry) {
            s.i(backStackEntry, "backStackEntry");
            super.l(backStackEntry);
        }

        public final AbstractC1837i2<? extends C1840j1> r() {
            return this.navigator;
        }
    }

    /* JADX INFO: renamed from: e9.m0$c */
    /* JADX INFO: compiled from: NavController.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Le9/m0$c;", "", "Le9/m0;", "controller", "Le9/j1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "Ll30/j0;", "a", "(Le9/m0;Le9/j1;Landroid/os/Bundle;)V", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface c {
        void a(C1851m0 controller, C1840j1 destination, Bundle arguments);
    }

    /* JADX INFO: renamed from: e9.m0$d */
    /* JADX INFO: compiled from: NavController.android.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"e9/m0$d", "Landroidx/activity/b0;", "Ll30/j0;", "handleOnBackPressed", "()V", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends b0 {
        d() {
            super(false);
        }

        @Override // androidx.view.b0
        public void handleOnBackPressed() {
            C1851m0.this.V();
        }
    }

    public C1851m0(Context context) {
        Object next;
        s.i(context, "context");
        this.context = context;
        this.impl = new v(this, new z30.a() { // from class: e9.g0
            @Override // z30.a
            public final Object invoke() {
                return C1851m0.H(this.f25117a);
            }
        });
        this.navContext = new h(context);
        Iterator it = k.n(context, new l() { // from class: e9.h0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C1851m0.h((Context) obj);
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.activity = (Activity) next;
        this.onBackPressedCallback = new d();
        this.enableOnBackPressedCallback = true;
        this.impl.X().b(new C1872r1(this.impl.X()));
        this.impl.X().b(new C1810c(this.context));
        this.navInflater = n.b(new z30.a() { // from class: e9.i0
            @Override // z30.a
            public final Object invoke() {
                return C1851m0.I(this.f25137a);
            }
        });
    }

    private final boolean D(int[] deepLink, Bundle[] args, boolean newTask) {
        C1840j1 c1840j1K;
        C1856n1 c1856n1;
        int i11 = 0;
        if (newTask) {
            if (!this.impl.K().isEmpty()) {
                C1856n1 c1856n1W = this.impl.get_graph();
                s.f(c1856n1W);
                a0(this, c1856n1W.n(), true, false, 4, null);
            }
            while (i11 < deepLink.length) {
                int i12 = deepLink[i11];
                int i13 = i11 + 1;
                Bundle bundle = args[i11];
                final C1840j1 c1840j1N = n(this, i12, null, 2, null);
                if (c1840j1N == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + C1840j1.INSTANCE.d(this.navContext, i12) + " cannot be found from the current destination " + u());
                }
                N(c1840j1N, bundle, C1892x1.a(new l() { // from class: e9.j0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C1851m0.E(c1840j1N, this, (C1889w1) obj);
                    }
                }), null);
                i11 = i13;
            }
            this.deepLinkHandled = true;
            return true;
        }
        C1856n1 c1856n1W2 = this.impl.get_graph();
        int length = deepLink.length;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = deepLink[i14];
            Bundle bundle2 = args[i14];
            if (i14 == 0) {
                c1840j1K = this.impl.get_graph();
            } else {
                s.f(c1856n1W2);
                c1840j1K = c1856n1W2.K(i15);
            }
            if (c1840j1K == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + C1840j1.INSTANCE.d(this.navContext, i15) + " cannot be found in graph " + c1856n1W2);
            }
            if (i14 == deepLink.length - 1) {
                C1886v1.a aVar = new C1886v1.a();
                C1856n1 c1856n1W3 = this.impl.get_graph();
                s.f(c1856n1W3);
                N(c1840j1K, bundle2, C1886v1.a.k(aVar, c1856n1W3.n(), true, false, 4, null).b(0).c(0).a(), null);
            } else if (c1840j1K instanceof C1856n1) {
                while (true) {
                    c1856n1 = (C1856n1) c1840j1K;
                    s.f(c1856n1);
                    if (!(c1856n1.K(c1856n1.Q()) instanceof C1856n1)) {
                        break;
                    }
                    c1840j1K = c1856n1.K(c1856n1.Q());
                }
                c1856n1W2 = c1856n1;
            }
        }
        this.deepLinkHandled = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(C1840j1 c1840j1, C1851m0 c1851m0, C1889w1 navOptions) {
        s.i(navOptions, "$this$navOptions");
        navOptions.a(new l() { // from class: e9.k0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C1851m0.F((C1814d) obj);
            }
        });
        if (c1840j1 instanceof C1856n1) {
            Iterator<C1840j1> it = C1840j1.INSTANCE.e(c1840j1).iterator();
            while (true) {
                if (it.hasNext()) {
                    C1840j1 next = it.next();
                    C1840j1 c1840j1U = c1851m0.u();
                    if (s.e(next, c1840j1U != null ? c1840j1U.getParent() : null)) {
                        break;
                    }
                } else if (f25176k) {
                    navOptions.c(C1856n1.INSTANCE.d(c1851m0.w()).n(), new l() { // from class: e9.l0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C1851m0.G((C1849l2) obj);
                        }
                    });
                }
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(C1814d anim) {
        s.i(anim, "$this$anim");
        anim.e(0);
        anim.f(0);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(C1849l2 popUpTo) {
        s.i(popUpTo, "$this$popUpTo");
        popUpTo.c(true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(C1851m0 c1851m0) {
        c1851m0.k0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1883u1 I(C1851m0 c1851m0) {
        C1883u1 c1883u1 = c1851m0.inflater;
        return c1883u1 == null ? new C1883u1(c1851m0.context, c1851m0.impl.X()) : c1883u1;
    }

    private final void N(C1840j1 node, Bundle args, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        this.impl.f0(node, args, navOptions, navigatorExtras);
    }

    public static /* synthetic */ void S(C1851m0 c1851m0, Object obj, C1886v1 c1886v1, AbstractC1837i2.a aVar, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i11 & 2) != 0) {
            c1886v1 = null;
        }
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        c1851m0.Q(obj, c1886v1, aVar);
    }

    public static /* synthetic */ void T(C1851m0 c1851m0, String str, C1886v1 c1886v1, AbstractC1837i2.a aVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i11 & 2) != 0) {
            c1886v1 = null;
        }
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        c1851m0.R(str, c1886v1, aVar);
    }

    public static /* synthetic */ boolean Y(C1851m0 c1851m0, String str, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        return c1851m0.X(str, z11, z12);
    }

    private final boolean Z(int destinationId, boolean inclusive, boolean saveState) {
        return this.impl.s0(destinationId, inclusive, saveState);
    }

    static /* synthetic */ boolean a0(C1851m0 c1851m0, int i11, boolean z11, boolean z12, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i12 & 4) != 0) {
            z12 = false;
        }
        return c1851m0.Z(i11, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context h(Context it) {
        s.i(it, "it");
        if (it instanceof ContextWrapper) {
            return ((ContextWrapper) it).getBaseContext();
        }
        return null;
    }

    private final boolean i0() {
        l30.s[] sVarArr;
        int i11 = 0;
        if (!this.deepLinkHandled) {
            return false;
        }
        Activity activity = this.activity;
        s.f(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        s.f(extras);
        int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        s.f(intArray);
        List<Integer> listP1 = kotlin.collections.n.p1(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        if (listP1.size() < 2) {
            return false;
        }
        int iIntValue = ((Number) u.N(listP1)).intValue();
        if (parcelableArrayList != null) {
        }
        C1840j1 c1840j1P = p(this, w(), iIntValue, false, null, 4, null);
        if (c1840j1P instanceof C1856n1) {
            iIntValue = C1856n1.INSTANCE.d((C1856n1) c1840j1P).n();
        }
        C1840j1 c1840j1U = u();
        if (c1840j1U == null || iIntValue != c1840j1U.n()) {
            return false;
        }
        C1828g1 c1828g1K = k();
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        Bundle bundleA = ba.i.a(bundleB);
        s.f(intent);
        ba.i.n(bundleA, "android-support-nav:controller:deepLinkIntent", intent);
        Bundle bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        if (bundle != null) {
            ba.i.b(bundleA, bundle);
        }
        c1828g1K.i(bundleB);
        for (Object obj : listP1) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            c1828g1K.e(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i11) : null);
            i11 = i12;
        }
        c1828g1K.f().i();
        Activity activity2 = this.activity;
        if (activity2 == null) {
            return true;
        }
        activity2.finish();
        return true;
    }

    private final boolean j0() {
        l30.s[] sVarArr;
        Bundle bundleD;
        C1840j1 c1840j1U = u();
        s.f(c1840j1U);
        int iN = c1840j1U.n();
        for (C1856n1 parent = c1840j1U.getParent(); parent != null; parent = parent.getParent()) {
            if (parent.Q() != iN) {
                Map mapI = r0.i();
                if (mapI.isEmpty()) {
                    sVarArr = new l30.s[0];
                } else {
                    ArrayList arrayList = new ArrayList(mapI.size());
                    for (Map.Entry entry : mapI.entrySet()) {
                        arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
                    }
                    sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
                }
                Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
                Bundle bundleA = ba.i.a(bundleB);
                Activity activity = this.activity;
                if (activity != null) {
                    s.f(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.activity;
                        s.f(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.activity;
                            s.f(activity3);
                            Intent intent = activity3.getIntent();
                            s.h(intent, "getIntent(...)");
                            ba.i.n(bundleA, "android-support-nav:controller:deepLinkIntent", intent);
                            C1856n1 c1856n1T = this.impl.T();
                            Activity activity4 = this.activity;
                            s.f(activity4);
                            Intent intent2 = activity4.getIntent();
                            s.h(intent2, "getIntent(...)");
                            C1840j1.b bVarT = c1856n1T.T(C1863p0.a(intent2), true, true, c1856n1T);
                            if ((bVarT != null ? bVarT.getMatchingArgs() : null) != null && (bundleD = bVarT.getDestination().d(bVarT.getMatchingArgs())) != null) {
                                ba.i.b(bundleA, bundleD);
                            }
                        }
                    }
                }
                C1828g1.k(new C1828g1(this), parent.n(), null, 2, null).i(bundleB).f().i();
                Activity activity5 = this.activity;
                if (activity5 != null) {
                    activity5.finish();
                }
                return true;
            }
            iN = parent.n();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void k0() {
        /*
            r3 = this;
            androidx.activity.b0 r0 = r3.onBackPressedCallback
            boolean r1 = r3.enableOnBackPressedCallback
            if (r1 == 0) goto Le
            int r1 = r3.v()
            r2 = 1
            if (r1 <= r2) goto Le
            goto Lf
        Le:
            r2 = 0
        Lf:
            r0.setEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1851m0.k0():void");
    }

    public static /* synthetic */ C1840j1 n(C1851m0 c1851m0, int i11, C1840j1 c1840j1, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestination");
        }
        if ((i12 & 2) != 0) {
            c1840j1 = null;
        }
        return c1851m0.m(i11, c1840j1);
    }

    public static /* synthetic */ C1840j1 p(C1851m0 c1851m0, C1840j1 c1840j1, int i11, boolean z11, C1840j1 c1840j12, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestinationComprehensive");
        }
        if ((i12 & 4) != 0) {
            c1840j12 = null;
        }
        return c1851m0.o(c1840j1, i11, z11, c1840j12);
    }

    private final String q(int[] deepLink) {
        return this.impl.I(deepLink);
    }

    private final int v() {
        kotlin.collections.m<C1815d0> mVarK = this.impl.K();
        int i11 = 0;
        if (mVarK != null && mVarK.isEmpty()) {
            return 0;
        }
        Iterator<C1815d0> it = mVarK.iterator();
        while (it.hasNext()) {
            if (!(it.next().getDestination() instanceof C1856n1) && (i11 = i11 + 1) < 0) {
                u.w();
            }
        }
        return i11;
    }

    public C1815d0 A() {
        return this.impl.S();
    }

    public final p0<List<C1815d0>> B() {
        return this.impl.U();
    }

    public boolean C(Intent intent) {
        int[] intArray;
        l30.s[] sVarArr;
        C1856n1 c1856n1T;
        C1840j1.b bVarT;
        l30.s[] sVarArr2;
        Bundle bundle;
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        ArrayList arrayList = null;
        if (extras != null) {
            try {
                intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
            } catch (Exception e11) {
                Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e11);
                intArray = null;
            }
        } else {
            intArray = null;
        }
        ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList2 = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList2.add(z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList2.toArray(new l30.s[0]);
        }
        Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        ba.i.a(bundleB);
        Bundle bundle2 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
        if (bundle2 != null) {
            ba.i.b(ba.i.a(bundleB), bundle2);
        }
        if ((intArray == null || intArray.length == 0) && (bVarT = (c1856n1T = this.impl.T()).T(C1863p0.a(intent), true, true, c1856n1T)) != null) {
            C1840j1 destination = bVarT.getDestination();
            int[] iArrG = C1840j1.g(destination, null, 1, null);
            Bundle bundleD = destination.d(bVarT.getMatchingArgs());
            if (bundleD != null) {
                ba.i.b(ba.i.a(bundleB), bundleD);
            }
            intArray = iArrG;
        } else {
            arrayList = parcelableArrayList;
        }
        if (intArray == null || intArray.length == 0) {
            return false;
        }
        String strQ = q(intArray);
        if (strQ != null) {
            j9.b.INSTANCE.a("NavController", "Could not find destination " + strQ + " in the navigation graph, ignoring the deep link from " + intent);
            return false;
        }
        ba.i.n(ba.i.a(bundleB), "android-support-nav:controller:deepLinkIntent", intent);
        int length = intArray.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i11 = 0; i11 < length; i11++) {
            Map mapI2 = r0.i();
            if (mapI2.isEmpty()) {
                sVarArr2 = new l30.s[0];
            } else {
                ArrayList arrayList3 = new ArrayList(mapI2.size());
                for (Map.Entry entry2 : mapI2.entrySet()) {
                    arrayList3.add(z.a((String) entry2.getKey(), entry2.getValue()));
                }
                sVarArr2 = (l30.s[]) arrayList3.toArray(new l30.s[0]);
            }
            Bundle bundleB2 = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr2, sVarArr2.length));
            Bundle bundleA = ba.i.a(bundleB2);
            ba.i.b(bundleA, bundleB);
            if (arrayList != null && (bundle = (Bundle) arrayList.get(i11)) != null) {
                ba.i.b(bundleA, bundle);
            }
            bundleArr[i11] = bundleB2;
        }
        int flags = intent.getFlags();
        int i12 = 268435456 & flags;
        if (i12 == 0 || (flags & 32768) != 0) {
            return D(intArray, bundleArr, i12 != 0);
        }
        intent.addFlags(32768);
        TaskStackBuilder taskStackBuilderB = TaskStackBuilder.f(this.context).b(intent);
        s.h(taskStackBuilderB, "addNextIntentWithParentStack(...)");
        taskStackBuilderB.i();
        Activity activity = this.activity;
        if (activity != null) {
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
        return true;
    }

    public void J(int resId) {
        K(resId, null);
    }

    public void K(int resId, Bundle args) {
        L(resId, args, null);
    }

    public void L(int resId, Bundle args, C1886v1 navOptions) {
        M(resId, args, navOptions, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void M(int r11, android.os.Bundle r12, kotlin.C1886v1 r13, kotlin.AbstractC1837i2.a r14) {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1851m0.M(int, android.os.Bundle, e9.v1, e9.i2$a):void");
    }

    public void O(InterfaceC1848l1 directions) {
        s.i(directions, "directions");
        L(directions.getActionId(), directions.getArguments(), null);
    }

    public void P(InterfaceC1848l1 directions, C1886v1 navOptions) {
        s.i(directions, "directions");
        L(directions.getActionId(), directions.getArguments(), navOptions);
    }

    public final <T> void Q(T route, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        s.i(route, "route");
        this.impl.g0(route, navOptions, navigatorExtras);
    }

    public final void R(String route, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        s.i(route, "route");
        this.impl.h0(route, navOptions, navigatorExtras);
    }

    public boolean U() {
        Intent intent;
        if (v() != 1) {
            return V();
        }
        Activity activity = this.activity;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        return (extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) != null ? i0() : j0();
    }

    public boolean V() {
        return this.impl.m0();
    }

    public boolean W(int destinationId, boolean inclusive) {
        return this.impl.n0(destinationId, inclusive);
    }

    public final boolean X(String route, boolean inclusive, boolean saveState) {
        s.i(route, "route");
        return this.impl.p0(route, inclusive, saveState);
    }

    public void b0(Bundle navState) {
        if (navState != null) {
            navState.setClassLoader(this.context.getClassLoader());
        }
        this.impl.B0(navState);
        if (navState != null) {
            Boolean boolG = ba.b.g(ba.b.a(navState), "android-support-nav:controller:deepLinkHandled");
            this.deepLinkHandled = boolG != null ? boolG.booleanValue() : false;
        }
    }

    public Bundle c0() {
        l30.s[] sVarArr;
        Bundle bundleG0 = this.impl.G0();
        if (this.deepLinkHandled) {
            if (bundleG0 == null) {
                Map mapI = r0.i();
                if (mapI.isEmpty()) {
                    sVarArr = new l30.s[0];
                } else {
                    ArrayList arrayList = new ArrayList(mapI.size());
                    for (Map.Entry entry : mapI.entrySet()) {
                        arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
                    }
                    sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
                }
                bundleG0 = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
                ba.i.a(bundleG0);
            }
            ba.i.c(ba.i.a(bundleG0), "android-support-nav:controller:deepLinkHandled", this.deepLinkHandled);
        }
        return bundleG0;
    }

    public void d0(int graphResId) {
        this.impl.I0(y().b(graphResId), null);
    }

    public void e0(int graphResId, Bundle startDestinationArgs) {
        this.impl.I0(y().b(graphResId), startDestinationArgs);
    }

    public void f0(C1856n1 graph) {
        s.i(graph, "graph");
        this.impl.H0(graph);
    }

    public void g0(LifecycleOwner owner) {
        s.i(owner, "owner");
        this.impl.J0(owner);
    }

    public void h0(ViewModelStore viewModelStore) {
        s.i(viewModelStore, "viewModelStore");
        this.impl.K0(viewModelStore);
    }

    public final boolean i() {
        Activity activity;
        if (this.deepLinkHandled || (activity = this.activity) == null) {
            return false;
        }
        s.f(activity);
        return C(activity.getIntent());
    }

    public final boolean j(String route) {
        s.i(route, "route");
        return this.impl.p(route);
    }

    public C1828g1 k() {
        return new C1828g1(this);
    }

    public final b l(AbstractC1837i2<? extends C1840j1> navigator) {
        s.i(navigator, "navigator");
        return new b(this, navigator);
    }

    public final void l0(C1832h1 request, Bundle args) {
        s.i(request, "request");
        s.i(args, "args");
        Intent intent = new Intent();
        intent.setDataAndType(request.getUri(), request.getMimeType());
        intent.setAction(request.getAction());
        ba.i.n(ba.i.a(args), "android-support-nav:controller:deepLinkIntent", intent);
    }

    public final C1840j1 m(int destinationId, C1840j1 matchingDest) {
        return this.impl.D(destinationId, matchingDest);
    }

    public final C1840j1 o(C1840j1 c1840j1, int i11, boolean z11, C1840j1 c1840j12) {
        s.i(c1840j1, "<this>");
        return this.impl.G(c1840j1, i11, z11, c1840j12);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public C1815d0 s() {
        return this.impl.M();
    }

    public final g<C1815d0> t() {
        return i70.i.a(this.impl.V());
    }

    public C1840j1 u() {
        return this.impl.N();
    }

    public C1856n1 w() {
        return this.impl.O();
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final h getNavContext() {
        return this.navContext;
    }

    public C1883u1 y() {
        return (C1883u1) this.navInflater.getValue();
    }

    public C1841j2 z() {
        return this.impl.get_navigatorProvider();
    }
}
