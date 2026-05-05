package kotlin;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import d8.EmittableButton;
import d8.EmittableImage;
import d8.k;
import d8.t;
import h8.EmittableLazyListItem;
import h8.EmittableLazyVerticalGridListItem;
import h8.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k8.b;
import k8.f;
import k8.g;
import k8.h;
import k8.j;
import kotlin.InterfaceC1919g1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.z;
import l6.i;
import l6.l;
import m8.Alignment;
import m8.EmittableBox;
import m8.EmittableColumn;
import m8.EmittableRow;
import m8.EmittableSpacer;
import m8.PaddingModifier;
import m8.m;
import q8.EmittableText;
import z30.p;

/* JADX INFO: renamed from: f8.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RemoteViewsTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\u001aP\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0018\u001a\u00020\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0016\u0010\u001b\u001a\u00020\u001a*\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001e\u001a\u00020\u001d*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010!\u001a\u00020\u001d*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020 H\u0000¢\u0006\u0004\b!\u0010\"\u001a!\u0010$\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010#\u001a\u00020\u0002H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0016\u0010'\u001a\u00020\u0002*\u00020&H\u0000ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a\u0016\u0010*\u001a\u00020\u0002*\u00020)H\u0000ø\u0001\u0000¢\u0006\u0004\b*\u0010(\u001a\u0013\u0010,\u001a\u00020\u0002*\u00020+H\u0000¢\u0006\u0004\b,\u0010-\u001a#\u0010/\u001a\u00020\u001d*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100\u001a#\u00102\u001a\u00020\u001d*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103\u001a#\u00105\u001a\u00020\u001d*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106\u001a\u001d\u00107\u001a\u00020\u001d2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b7\u00108\u001a#\u0010:\u001a\u00020\u001d*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;\u001a#\u0010=\u001a\u00020\u001d*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>\u001a#\u0010@\u001a\u00020\u001d*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010A\u001a1\u0010D\u001a\u00020\u001d*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010C\u001a\u00020B2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0004\bD\u0010E\u001a+\u0010I\u001a\u00020\u001d*\u00020\r2\u0006\u0010F\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\r2\u0006\u0010H\u001a\u00020\u0002H\u0000¢\u0006\u0004\bI\u0010J\u001a\u0013\u0010K\u001a\u00020\r*\u00020\rH\u0002¢\u0006\u0004\bK\u0010L\"*\u0010U\u001a\u0004\u0018\u00010M8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bI\u0010N\u0012\u0004\bS\u0010T\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R\"\u0018\u0010X\u001a\u00020M*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010W\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Y"}, d2 = {"Landroid/content/Context;", "context", "", "appWidgetId", "Lf8/a1;", "element", "Lf8/l0;", "layoutConfiguration", "rootViewIndex", "Ll6/l;", "layoutSize", "Landroid/content/ComponentName;", "actionBroadcastReceiver", "Landroid/widget/RemoteViews;", "n", "(Landroid/content/Context;ILf8/a1;Lf8/l0;IJLandroid/content/ComponentName;)Landroid/widget/RemoteViews;", "Lf8/m1;", "translationContext", "", "Ld8/k;", "children", "m", "(Lf8/m1;Ljava/util/List;I)Landroid/widget/RemoteViews;", "views", "c", "(Ljava/util/List;)Landroid/widget/RemoteViews;", "", "k", "(J)Ljava/lang/String;", "Ll30/j0;", "l", "(Landroid/widget/RemoteViews;Lf8/m1;Ld8/k;)V", "Lf8/y;", "t", "(Landroid/widget/RemoteViews;Lf8/m1;Lf8/y;)V", "layoutId", "f", "(Lf8/m1;I)Landroid/widget/RemoteViews;", "Lm8/a$b;", "j", "(I)I", "Lm8/a$c;", "i", "Lm8/a;", "h", "(Lm8/a;)I", "Lm8/f;", "p", "(Landroid/widget/RemoteViews;Lf8/m1;Lm8/f;)V", "Lm8/h;", "s", "(Landroid/widget/RemoteViews;Lf8/m1;Lm8/h;)V", "Lm8/g;", "r", "(Landroid/widget/RemoteViews;Lf8/m1;Lm8/g;)V", "b", "(Ljava/util/List;)V", "Lf8/s;", "o", "(Landroid/widget/RemoteViews;Lf8/m1;Lf8/s;)V", "Ld8/l;", "q", "(Landroid/widget/RemoteViews;Lf8/m1;Ld8/l;)V", "Lm8/i;", "u", "(Landroid/widget/RemoteViews;Lf8/m1;Lm8/i;)V", "Lf8/k0;", "parentDef", "g", "(Landroid/widget/RemoteViews;Lf8/m1;Lf8/k0;Ljava/util/List;)V", "viewId", "childView", "stableId", "a", "(Landroid/widget/RemoteViews;ILandroid/widget/RemoteViews;I)V", "d", "(Landroid/widget/RemoteViews;)Landroid/widget/RemoteViews;", "", "Ljava/lang/Boolean;", "getForceRtl", "()Ljava/lang/Boolean;", "setForceRtl", "(Ljava/lang/Boolean;)V", "getForceRtl$annotations", "()V", "forceRtl", "e", "(Landroid/content/Context;)Z", "isRtl", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1910d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f27600a;

    /* JADX INFO: renamed from: f8.d1$a */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends u implements p<PaddingModifier, t.b, PaddingModifier> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f27601b = new a();

        public a() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PaddingModifier invoke(PaddingModifier paddingModifier, t.b bVar) {
            return bVar instanceof PaddingModifier ? bVar : paddingModifier;
        }
    }

    public static final void a(RemoteViews remoteViews, int i11, RemoteViews remoteViews2, int i12) {
        if (Build.VERSION.SDK_INT >= 31) {
            C1907c1.f27590a.a(remoteViews, i11, remoteViews2, i12);
        } else {
            remoteViews.addView(i11, remoteViews2);
        }
    }

    private static final void b(List<? extends k> list) {
        int i11;
        if (list == null || !list.isEmpty()) {
            i11 = 0;
            for (k kVar : list) {
                if ((kVar instanceof C1962x) && ((C1962x) kVar).i() && (i11 = i11 + 1) < 0) {
                    kotlin.collections.u.w();
                }
            }
        } else {
            i11 = 0;
        }
        if (!(i11 <= 1)) {
            throw new IllegalStateException("When using GlanceModifier.selectableGroup(), no more than one RadioButton may be checked at a time.");
        }
    }

    private static final RemoteViews c(List<? extends RemoteViews> list) {
        int size = list.size();
        if (size == 1) {
            return list.get(0);
        }
        if (size == 2) {
            return new RemoteViews(list.get(0), list.get(1));
        }
        throw new IllegalArgumentException("There must be between 1 and 2 views.");
    }

    private static final RemoteViews d(RemoteViews remoteViews) {
        return Build.VERSION.SDK_INT >= 28 ? C1904b1.f27587a.a(remoteViews) : remoteViews.clone();
    }

    private static final boolean e(Context context) {
        Boolean bool = f27600a;
        return bool != null ? bool.booleanValue() : context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static final RemoteViews f(TranslationContext translationContext, int i11) {
        return new RemoteViews(translationContext.getContext().getPackageName(), i11);
    }

    public static final void g(RemoteViews remoteViews, TranslationContext translationContext, InsertedViewInfo insertedViewInfo, List<? extends k> list) {
        int i11 = 0;
        for (Object obj : kotlin.collections.u.b1(list, 10)) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            l(remoteViews, translationContext.d(insertedViewInfo, i11), (k) obj);
            i11 = i12;
        }
    }

    public static final int h(Alignment alignment) {
        return i(alignment.getVertical()) | j(alignment.getHorizontal());
    }

    public static final int i(int i11) {
        Alignment.c.Companion companion = Alignment.c.INSTANCE;
        if (Alignment.c.g(i11, companion.c())) {
            return 48;
        }
        if (Alignment.c.g(i11, companion.a())) {
            return 80;
        }
        if (Alignment.c.g(i11, companion.b())) {
            return 16;
        }
        Log.w("GlanceAppWidget", "Unknown vertical alignment: " + ((Object) Alignment.c.i(i11)));
        return 48;
    }

    public static final int j(int i11) {
        Alignment.b.Companion companion = Alignment.b.INSTANCE;
        if (Alignment.b.g(i11, companion.c())) {
            return 8388611;
        }
        if (Alignment.b.g(i11, companion.b())) {
            return 8388613;
        }
        if (Alignment.b.g(i11, companion.a())) {
            return 1;
        }
        Log.w("GlanceAppWidget", "Unknown horizontal alignment: " + ((Object) Alignment.b.i(i11)));
        return 8388611;
    }

    public static final String k(long j11) {
        if (j11 == l.INSTANCE.a()) {
            return "Unspecified";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) i.n(l.j(j11)));
        sb2.append('x');
        sb2.append((Object) i.n(l.i(j11)));
        return sb2.toString();
    }

    public static final void l(RemoteViews remoteViews, TranslationContext translationContext, k kVar) {
        if (kVar instanceof EmittableBox) {
            p(remoteViews, translationContext, (EmittableBox) kVar);
            return;
        }
        if (kVar instanceof EmittableButton) {
            q(remoteViews, translationContext, (EmittableButton) kVar);
            return;
        }
        if (kVar instanceof EmittableRow) {
            s(remoteViews, translationContext, (EmittableRow) kVar);
            return;
        }
        if (kVar instanceof EmittableColumn) {
            r(remoteViews, translationContext, (EmittableColumn) kVar);
            return;
        }
        if (kVar instanceof EmittableText) {
            k8.l.c(remoteViews, translationContext, (EmittableText) kVar);
            return;
        }
        if (kVar instanceof EmittableLazyListItem) {
            g.c(remoteViews, translationContext, (EmittableLazyListItem) kVar);
            return;
        }
        if (kVar instanceof h8.a) {
            g.a(remoteViews, translationContext, (h8.a) kVar);
            return;
        }
        if (kVar instanceof C1952s) {
            o(remoteViews, translationContext, (C1952s) kVar);
            return;
        }
        if (kVar instanceof C1954t) {
            k8.a.a(remoteViews, translationContext, (C1954t) kVar);
            return;
        }
        if (kVar instanceof EmittableSpacer) {
            u(remoteViews, translationContext, (EmittableSpacer) kVar);
            return;
        }
        if (kVar instanceof C1966z) {
            k8.k.a(remoteViews, translationContext, (C1966z) kVar);
            return;
        }
        if (kVar instanceof EmittableImage) {
            f.e(remoteViews, translationContext, (EmittableImage) kVar);
            return;
        }
        if (kVar instanceof C1960w) {
            k8.i.a(remoteViews, translationContext, (C1960w) kVar);
            return;
        }
        if (kVar instanceof C1956u) {
            b.a(remoteViews, translationContext, (C1956u) kVar);
            return;
        }
        if (kVar instanceof d) {
            h.b(remoteViews, translationContext, (d) kVar);
            return;
        }
        if (kVar instanceof EmittableLazyVerticalGridListItem) {
            h.d(remoteViews, translationContext, (EmittableLazyVerticalGridListItem) kVar);
            return;
        }
        if (kVar instanceof C1962x) {
            j.a(remoteViews, translationContext, (C1962x) kVar);
        } else {
            if (kVar instanceof EmittableSizeBox) {
                t(remoteViews, translationContext, (EmittableSizeBox) kVar);
                return;
            }
            throw new IllegalArgumentException("Unknown element type " + kVar.getClass().getCanonicalName());
        }
    }

    public static final RemoteViews m(TranslationContext translationContext, List<? extends k> list, int i11) {
        if (list == null || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!(((k) it.next()) instanceof EmittableSizeBox)) {
                    k kVar = (k) kotlin.collections.u.T0(list);
                    RemoteViewsInfo remoteViewsInfoA = C1942o0.a(translationContext, kVar.getModifier(), i11);
                    RemoteViews remoteViews = remoteViewsInfoA.getRemoteViews();
                    l(remoteViews, translationContext.g(remoteViewsInfoA), kVar);
                    return remoteViews;
                }
            }
        }
        Object objS0 = kotlin.collections.u.s0(list);
        s.g(objS0, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
        InterfaceC1919g1 sizeMode = ((EmittableSizeBox) objS0).getSizeMode();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
        for (k kVar2 : list) {
            s.g(kVar2, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
            long size = ((EmittableSizeBox) kVar2).getSize();
            RemoteViewsInfo remoteViewsInfoA2 = C1942o0.a(translationContext, kVar2.getModifier(), i11);
            RemoteViews remoteViews2 = remoteViewsInfoA2.getRemoteViews();
            l(remoteViews2, translationContext.h(remoteViewsInfoA2, size), kVar2);
            arrayList.add(z.a(C1914f.r(size), remoteViews2));
        }
        if (sizeMode instanceof InterfaceC1919g1.c) {
            return (RemoteViews) ((l30.s) kotlin.collections.u.T0(arrayList)).d();
        }
        boolean z11 = true;
        if (!(sizeMode instanceof InterfaceC1919g1.b ? true : s.e(sizeMode, InterfaceC1919g1.a.f27750a))) {
            throw new NoWhenBranchMatchedException();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return C1902b.f27584a.a(r0.s(arrayList));
        }
        if (arrayList.size() != 1 && arrayList.size() != 2) {
            z11 = false;
        }
        if (!z11) {
            throw new IllegalArgumentException("unsupported views size");
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add((RemoteViews) ((l30.s) it2.next()).d());
        }
        return c(arrayList2);
    }

    public static final RemoteViews n(Context context, int i11, RemoteViewsRoot remoteViewsRoot, C1933l0 c1933l0, int i12, long j11, ComponentName componentName) {
        return m(new TranslationContext(context, i11, e(context), c1933l0, -1, false, null, null, null, j11, 0, 0, false, null, componentName, 15840, null), remoteViewsRoot.b(), i12);
    }

    private static final void o(RemoteViews remoteViews, TranslationContext translationContext, C1952s c1952s) {
        RemoteViews remoteViewsD;
        if (c1952s.b().isEmpty()) {
            remoteViewsD = c1952s.i();
        } else {
            if (c1952s.h() == -1) {
                throw new IllegalStateException("To add children to an `AndroidRemoteViews`, its `containerViewId` must be set.");
            }
            remoteViewsD = d(c1952s.i());
            remoteViewsD.removeAllViews(c1952s.h());
            int i11 = 0;
            for (Object obj : c1952s.b()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.u.x();
                }
                k kVar = (k) obj;
                RemoteViewsInfo remoteViewsInfoA = C1942o0.a(translationContext, kVar.getModifier(), i11);
                RemoteViews remoteViews2 = remoteViewsInfoA.getRemoteViews();
                l(remoteViews2, translationContext.g(remoteViewsInfoA), kVar);
                a(remoteViewsD, c1952s.h(), remoteViews2, i11);
                i11 = i12;
            }
        }
        InsertedViewInfo insertedViewInfoD = C1942o0.d(remoteViews, translationContext, EnumC1951r0.Frame, c1952s.getModifier());
        C1920h.e(translationContext, remoteViews, c1952s.getModifier(), insertedViewInfoD);
        remoteViews.removeAllViews(insertedViewInfoD.getMainViewId());
        a(remoteViews, insertedViewInfoD.getMainViewId(), remoteViewsD, 0);
    }

    private static final void p(RemoteViews remoteViews, TranslationContext translationContext, EmittableBox emittableBox) {
        InsertedViewInfo insertedViewInfoC = C1942o0.c(remoteViews, translationContext, EnumC1951r0.Box, emittableBox.b().size(), emittableBox.getModifier(), Alignment.b.d(emittableBox.getContentAlignment().getHorizontal()), Alignment.c.d(emittableBox.getContentAlignment().getVertical()));
        C1920h.e(translationContext, remoteViews, emittableBox.getModifier(), insertedViewInfoC);
        for (k kVar : emittableBox.b()) {
            kVar.e(kVar.getModifier().a(new C1899a(emittableBox.getContentAlignment())));
        }
        g(remoteViews, translationContext, insertedViewInfoC, emittableBox.b());
    }

    private static final void q(RemoteViews remoteViews, TranslationContext translationContext, EmittableButton emittableButton) {
        if (Build.VERSION.SDK_INT < 31) {
            throw new IllegalStateException("Buttons in Android R and below are emulated using a EmittableBox containing the text.");
        }
        InsertedViewInfo insertedViewInfoD = C1942o0.d(remoteViews, translationContext, EnumC1951r0.Button, emittableButton.getModifier());
        k8.l.a(remoteViews, translationContext, insertedViewInfoD.getMainViewId(), emittableButton.getText(), emittableButton.getStyle(), emittableButton.getMaxLines(), 16);
        float f11 = 16;
        emittableButton.e(C1944p.a(C1908d.a(emittableButton.getModifier(), emittableButton.getEnabled()), i.j(f11)));
        if (emittableButton.getModifier().f(null, a.f27601b) == null) {
            emittableButton.e(m.c(emittableButton.getModifier(), i.j(f11), i.j(8)));
        }
        C1920h.e(translationContext, remoteViews, emittableButton.getModifier(), insertedViewInfoD);
    }

    private static final void r(RemoteViews remoteViews, TranslationContext translationContext, EmittableColumn emittableColumn) {
        InsertedViewInfo insertedViewInfoC = C1942o0.c(remoteViews, translationContext, (Build.VERSION.SDK_INT < 31 || !C1965y0.a(emittableColumn.getModifier())) ? EnumC1951r0.Column : EnumC1951r0.RadioColumn, emittableColumn.b().size(), emittableColumn.getModifier(), Alignment.b.d(emittableColumn.getHorizontalAlignment()), null);
        androidx.core.widget.l.h(remoteViews, insertedViewInfoC.getMainViewId(), h(new Alignment(emittableColumn.getHorizontalAlignment(), emittableColumn.getVerticalAlignment(), null)));
        C1920h.e(translationContext.a(), remoteViews, emittableColumn.getModifier(), insertedViewInfoC);
        g(remoteViews, translationContext, insertedViewInfoC, emittableColumn.b());
        if (C1965y0.a(emittableColumn.getModifier())) {
            b(emittableColumn.b());
        }
    }

    private static final void s(RemoteViews remoteViews, TranslationContext translationContext, EmittableRow emittableRow) {
        InsertedViewInfo insertedViewInfoC = C1942o0.c(remoteViews, translationContext, (Build.VERSION.SDK_INT < 31 || !C1965y0.a(emittableRow.getModifier())) ? EnumC1951r0.Row : EnumC1951r0.RadioRow, emittableRow.b().size(), emittableRow.getModifier(), null, Alignment.c.d(emittableRow.getVerticalAlignment()));
        androidx.core.widget.l.h(remoteViews, insertedViewInfoC.getMainViewId(), h(new Alignment(emittableRow.getHorizontalAlignment(), emittableRow.getVerticalAlignment(), null)));
        C1920h.e(translationContext.a(), remoteViews, emittableRow.getModifier(), insertedViewInfoC);
        g(remoteViews, translationContext, insertedViewInfoC, emittableRow.b());
        if (C1965y0.a(emittableRow.getModifier())) {
            b(emittableRow.b());
        }
    }

    public static final void t(RemoteViews remoteViews, TranslationContext translationContext, EmittableSizeBox emittableSizeBox) {
        if (emittableSizeBox.b().size() <= 1) {
            k kVar = (k) kotlin.collections.u.u0(emittableSizeBox.b());
            if (kVar != null) {
                l(remoteViews, translationContext, kVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Size boxes can only have at most one child " + emittableSizeBox.b().size() + ". The normalization of the composition tree failed.").toString());
    }

    private static final void u(RemoteViews remoteViews, TranslationContext translationContext, EmittableSpacer emittableSpacer) {
        C1920h.e(translationContext, remoteViews, emittableSpacer.getModifier(), C1942o0.d(remoteViews, translationContext, EnumC1951r0.Frame, emittableSpacer.getModifier()));
    }
}
