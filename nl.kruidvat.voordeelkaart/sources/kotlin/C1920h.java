package kotlin;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.widget.l;
import androidx.glance.appwidget.action.c;
import com.adyen.threeds2.R;
import d8.AndroidResourceImageProvider;
import d8.a0;
import d8.d;
import d8.t;
import d8.x;
import e8.ActionModifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import m8.PaddingInDp;
import m8.PaddingModifier;
import m8.j;
import m8.q;
import n8.SemanticsModifier;
import r8.FixedColorProvider;
import r8.ResourceColorProvider;
import r8.d;
import v4.t1;
import z30.p;

/* JADX INFO: renamed from: f8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplyModifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a/\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010\"\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\"\u001a\u0010'\u001a\u00020$*\u0004\u0018\u00010 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lf8/m1;", "translationContext", "Landroid/widget/RemoteViews;", "rv", "Ld8/t;", "modifiers", "Lf8/k0;", "viewDef", "Ll30/j0;", "e", "(Lf8/m1;Landroid/widget/RemoteViews;Ld8/t;Lf8/k0;)V", "Ld8/a0;", "", "m", "(Ld8/a0;)I", "Lm8/q;", "widthModifier", "Lm8/j;", "heightModifier", "i", "(Lf8/m1;Landroid/widget/RemoteViews;Lm8/q;Lm8/j;Lf8/k0;)V", "Landroid/content/Context;", "context", "modifier", "viewId", "h", "(Landroid/content/Context;Landroid/widget/RemoteViews;Lm8/q;I)V", "g", "(Landroid/content/Context;Landroid/widget/RemoteViews;Lm8/j;I)V", "Ld8/d;", "b", "(Landroid/content/Context;Landroid/widget/RemoteViews;Ld8/d;Lf8/k0;)V", "Lr8/d;", "radius", "f", "(Landroid/widget/RemoteViews;ILr8/d;)V", "", "l", "(Lr8/d;)Z", "isFixed", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1920h {

    /* JADX INFO: renamed from: f8.h$a */
    /* JADX INFO: compiled from: ApplyModifiers.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27752a;

        static {
            int[] iArr = new int[a0.values().length];
            try {
                iArr[a0.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a0.Invisible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a0.Gone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27752a = iArr;
        }
    }

    /* JADX INFO: renamed from: f8.h$b */
    /* JADX INFO: compiled from: ApplyModifiers.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ll30/j0;", "<anonymous parameter 0>", "Ld8/t$b;", "modifier", "a", "(Ll30/j0;Ld8/t$b;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements p<j0, t.b, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0<ActionModifier> f27753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n0<q> f27754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n0<j> f27755d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f27756e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ RemoteViews f27757f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ InsertedViewInfo f27758g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ n0<PaddingModifier> f27759h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ n0<a0> f27760i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ n0<d> f27761j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ TranslationContext f27762k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ n0<ClipToOutlineModifier> f27763l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ n0<EnabledModifier> f27764m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ n0<SemanticsModifier> f27765n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n0<ActionModifier> n0Var, n0<q> n0Var2, n0<j> n0Var3, Context context, RemoteViews remoteViews, InsertedViewInfo insertedViewInfo, n0<PaddingModifier> n0Var4, n0<a0> n0Var5, n0<d> n0Var6, TranslationContext translationContext, n0<ClipToOutlineModifier> n0Var7, n0<EnabledModifier> n0Var8, n0<SemanticsModifier> n0Var9) {
            super(2);
            this.f27753b = n0Var;
            this.f27754c = n0Var2;
            this.f27755d = n0Var3;
            this.f27756e = context;
            this.f27757f = remoteViews;
            this.f27758g = insertedViewInfo;
            this.f27759h = n0Var4;
            this.f27760i = n0Var5;
            this.f27761j = n0Var6;
            this.f27762k = translationContext;
            this.f27763l = n0Var7;
            this.f27764m = n0Var8;
            this.f27765n = n0Var9;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
        /* JADX WARN: Type inference failed for: r4v3, types: [T, r8.d] */
        /* JADX WARN: Type inference failed for: r4v5, types: [T, d8.a0] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(l30.j0 r3, d8.t.b r4) {
            /*
                r2 = this;
                boolean r3 = r4 instanceof e8.ActionModifier
                java.lang.String r0 = "GlanceAppWidget"
                if (r3 == 0) goto L16
                kotlin.jvm.internal.n0<e8.c> r3 = r2.f27753b
                T r3 = r3.f45123a
                if (r3 == 0) goto L11
                java.lang.String r3 = "More than one clickable defined on the same GlanceModifier, only the last one will be used."
                android.util.Log.w(r0, r3)
            L11:
                kotlin.jvm.internal.n0<e8.c> r3 = r2.f27753b
                r3.f45123a = r4
                return
            L16:
                boolean r3 = r4 instanceof m8.q
                if (r3 == 0) goto L1f
                kotlin.jvm.internal.n0<m8.q> r3 = r2.f27754c
                r3.f45123a = r4
                return
            L1f:
                boolean r3 = r4 instanceof m8.j
                if (r3 == 0) goto L28
                kotlin.jvm.internal.n0<m8.j> r3 = r2.f27755d
                r3.f45123a = r4
                return
            L28:
                boolean r3 = r4 instanceof d8.d
                if (r3 == 0) goto L38
                android.content.Context r3 = r2.f27756e
                android.widget.RemoteViews r0 = r2.f27757f
                d8.d r4 = (d8.d) r4
                f8.k0 r1 = r2.f27758g
                kotlin.C1920h.a(r3, r0, r4, r1)
                return
            L38:
                boolean r3 = r4 instanceof m8.PaddingModifier
                if (r3 == 0) goto L53
                kotlin.jvm.internal.n0<m8.n> r3 = r2.f27759h
                T r0 = r3.f45123a
                m8.n r0 = (m8.PaddingModifier) r0
                if (r0 == 0) goto L4d
                r1 = r4
                m8.n r1 = (m8.PaddingModifier) r1
                m8.n r0 = r0.b(r1)
                if (r0 != 0) goto L50
            L4d:
                r0 = r4
                m8.n r0 = (m8.PaddingModifier) r0
            L50:
                r3.f45123a = r0
                return
            L53:
                boolean r3 = r4 instanceof d8.b0
                if (r3 == 0) goto L62
                kotlin.jvm.internal.n0<d8.a0> r3 = r2.f27760i
                d8.b0 r4 = (d8.b0) r4
                d8.a0 r4 = r4.b()
                r3.f45123a = r4
                return
            L62:
                boolean r3 = r4 instanceof kotlin.CornerRadiusModifier
                if (r3 == 0) goto L71
                kotlin.jvm.internal.n0<r8.d> r3 = r2.f27761j
                f8.q r4 = (kotlin.CornerRadiusModifier) r4
                r8.d r4 = r4.getRadius()
                r3.f45123a = r4
                return
            L71:
                boolean r3 = r4 instanceof kotlin.C1899a
                if (r3 != 0) goto La9
                boolean r3 = r4 instanceof kotlin.ClipToOutlineModifier
                if (r3 == 0) goto L7e
                kotlin.jvm.internal.n0<f8.k> r3 = r2.f27763l
                r3.f45123a = r4
                return
            L7e:
                boolean r3 = r4 instanceof kotlin.EnabledModifier
                if (r3 == 0) goto L87
                kotlin.jvm.internal.n0<f8.a0> r3 = r2.f27764m
                r3.f45123a = r4
                return
            L87:
                boolean r3 = r4 instanceof n8.SemanticsModifier
                if (r3 == 0) goto L90
                kotlin.jvm.internal.n0<n8.b> r3 = r2.f27765n
                r3.f45123a = r4
                return
            L90:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r1 = "Unknown modifier '"
                r3.append(r1)
                r3.append(r4)
                java.lang.String r4 = "', nothing done."
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                android.util.Log.w(r0, r3)
            La9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C1920h.b.a(l30.j0, d8.t$b):void");
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(j0 j0Var, t.b bVar) {
            a(j0Var, bVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Context context, RemoteViews remoteViews, d8.d dVar, InsertedViewInfo insertedViewInfo) {
        int mainViewId = insertedViewInfo.getMainViewId();
        if (dVar instanceof d.BackgroundModifier) {
            d(remoteViews, mainViewId, (d.BackgroundModifier) dVar);
        } else if (dVar instanceof d.BackgroundModifier) {
            c(remoteViews, mainViewId, context, (d.BackgroundModifier) dVar);
        }
    }

    private static final void c(RemoteViews remoteViews, int i11, Context context, d.BackgroundModifier backgroundModifier) {
        r8.a colorProvider = backgroundModifier.getColorProvider();
        if (colorProvider instanceof FixedColorProvider) {
            l.w(remoteViews, i11, t1.j(((FixedColorProvider) colorProvider).getColor()));
            return;
        }
        if (colorProvider instanceof ResourceColorProvider) {
            l.y(remoteViews, i11, ((ResourceColorProvider) colorProvider).getResId());
            return;
        }
        if (!(colorProvider instanceof l8.b)) {
            Log.w("GlanceAppWidget", "Unexpected background color modifier: " + colorProvider);
            return;
        }
        if (Build.VERSION.SDK_INT < 31) {
            l.w(remoteViews, i11, t1.j(colorProvider.a(context)));
        } else {
            l8.b bVar = (l8.b) colorProvider;
            l.x(remoteViews, i11, t1.j(bVar.b()), t1.j(bVar.c()));
        }
    }

    private static final void d(RemoteViews remoteViews, int i11, d.BackgroundModifier backgroundModifier) {
        x imageProvider = backgroundModifier.getImageProvider();
        if (imageProvider instanceof AndroidResourceImageProvider) {
            l.z(remoteViews, i11, ((AndroidResourceImageProvider) imageProvider).getResId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, d8.a0] */
    public static final void e(TranslationContext translationContext, RemoteViews remoteViews, t tVar, InsertedViewInfo insertedViewInfo) {
        List list;
        Context context = translationContext.getContext();
        n0 n0Var = new n0();
        n0 n0Var2 = new n0();
        n0 n0Var3 = new n0();
        n0 n0Var4 = new n0();
        n0 n0Var5 = new n0();
        n0Var5.f45123a = a0.Visible;
        n0 n0Var6 = new n0();
        n0 n0Var7 = new n0();
        n0 n0Var8 = new n0();
        n0 n0Var9 = new n0();
        tVar.f(j0.f45804a, new b(n0Var6, n0Var, n0Var2, context, remoteViews, insertedViewInfo, n0Var3, n0Var5, n0Var4, translationContext, n0Var8, n0Var7, n0Var9));
        i(translationContext, remoteViews, (q) n0Var.f45123a, (j) n0Var2.f45123a, insertedViewInfo);
        ActionModifier actionModifier = (ActionModifier) n0Var6.f45123a;
        if (actionModifier != null) {
            c.a(translationContext, remoteViews, actionModifier.getAction(), insertedViewInfo.getMainViewId());
        }
        r8.d dVar = (r8.d) n0Var4.f45123a;
        if (dVar != null) {
            f(remoteViews, insertedViewInfo.getMainViewId(), dVar);
        }
        PaddingModifier paddingModifier = (PaddingModifier) n0Var3.f45123a;
        if (paddingModifier != null) {
            PaddingInDp paddingInDpE = paddingModifier.c(context.getResources()).e(translationContext.getIsRtl());
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            remoteViews.setViewPadding(insertedViewInfo.getMainViewId(), C1943o1.f(paddingInDpE.getLeft(), displayMetrics), C1943o1.f(paddingInDpE.getTop(), displayMetrics), C1943o1.f(paddingInDpE.getRight(), displayMetrics), C1943o1.f(paddingInDpE.getBottom(), displayMetrics));
        }
        ClipToOutlineModifier clipToOutlineModifier = (ClipToOutlineModifier) n0Var8.f45123a;
        if (clipToOutlineModifier != null && Build.VERSION.SDK_INT >= 31) {
            remoteViews.setBoolean(insertedViewInfo.getMainViewId(), "setClipToOutline", clipToOutlineModifier.getClip());
        }
        EnabledModifier enabledModifier = (EnabledModifier) n0Var7.f45123a;
        if (enabledModifier != null) {
            remoteViews.setBoolean(insertedViewInfo.getMainViewId(), "setEnabled", enabledModifier.getEnabled());
        }
        SemanticsModifier semanticsModifier = (SemanticsModifier) n0Var9.f45123a;
        if (semanticsModifier != null && (list = (List) semanticsModifier.getConfiguration().c(n8.d.f51544a.a())) != null) {
            remoteViews.setContentDescription(insertedViewInfo.getMainViewId(), kotlin.collections.u.C0(list, null, null, null, 0, null, null, 63, null));
        }
        remoteViews.setViewVisibility(insertedViewInfo.getMainViewId(), m((a0) n0Var5.f45123a));
    }

    private static final void f(RemoteViews remoteViews, int i11, r8.d dVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            C1917g.f27717a.a(remoteViews, i11, dVar);
        } else {
            Log.w("GlanceAppWidget", "Cannot set the rounded corner of views before Api 31.");
        }
    }

    public static final void g(Context context, RemoteViews remoteViews, j jVar, int i11) {
        r8.d dVar = jVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 31) {
            if (i12 >= 33 || !kotlin.collections.u.q(d.e.f64818a, d.b.f64816a).contains(dVar)) {
                C1917g.f27717a.b(remoteViews, i11, dVar);
                return;
            }
            return;
        }
        if (kotlin.collections.u.q(d.e.f64818a, d.c.f64817a, d.b.f64816a).contains(C1942o0.h(dVar, context))) {
            return;
        }
        throw new IllegalArgumentException("Using a height of " + dVar + " requires a complex layout before API 31");
    }

    public static final void h(Context context, RemoteViews remoteViews, q qVar, int i11) {
        r8.d dVar = qVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 31) {
            if (i12 >= 33 || !kotlin.collections.u.q(d.e.f64818a, d.b.f64816a).contains(dVar)) {
                C1917g.f27717a.c(remoteViews, i11, dVar);
                return;
            }
            return;
        }
        if (kotlin.collections.u.q(d.e.f64818a, d.c.f64817a, d.b.f64816a).contains(C1942o0.h(dVar, context))) {
            return;
        }
        throw new IllegalArgumentException("Using a width of " + dVar + " requires a complex layout before API 31");
    }

    private static final void i(TranslationContext translationContext, RemoteViews remoteViews, q qVar, j jVar, InsertedViewInfo insertedViewInfo) {
        Context context = translationContext.getContext();
        if (C1942o0.f(insertedViewInfo)) {
            if (qVar != null) {
                h(context, remoteViews, qVar, insertedViewInfo.getMainViewId());
            }
            if (jVar != null) {
                g(context, remoteViews, jVar, insertedViewInfo.getMainViewId());
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            throw new IllegalStateException("There is currently no valid use case where a complex view is used on Android S");
        }
        r8.d dVar = qVar != null ? qVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : null;
        r8.d dVar2 = jVar != null ? jVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : null;
        if (l(dVar) || l(dVar2)) {
            boolean z11 = (dVar instanceof d.c) || (dVar instanceof d.b);
            boolean z12 = (dVar2 instanceof d.c) || (dVar2 instanceof d.b);
            int iB = C1943o1.b(remoteViews, translationContext, C1957u0.L0, (z11 && z12) ? C1959v0.f28251xa : z11 ? C1959v0.f28263ya : z12 ? C1959v0.f28275za : C1959v0.Aa, null, 8, null);
            if (dVar instanceof d.a) {
                l.v(remoteViews, iB, j((d.a) dVar, context));
            } else if (dVar instanceof d.C1016d) {
                l.v(remoteViews, iB, k((d.C1016d) dVar, context));
            } else {
                if (!((s.e(dVar, d.b.f64816a) ? true : s.e(dVar, d.c.f64817a) ? true : s.e(dVar, d.e.f64818a)) || dVar == null)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            j0 j0Var = j0.f45804a;
            if (dVar2 instanceof d.a) {
                l.r(remoteViews, iB, j((d.a) dVar2, context));
            } else if (dVar2 instanceof d.C1016d) {
                l.r(remoteViews, iB, k((d.C1016d) dVar2, context));
            } else {
                if (!((s.e(dVar2, d.b.f64816a) ? true : s.e(dVar2, d.c.f64817a) ? true : s.e(dVar2, d.e.f64818a)) || dVar2 == null)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    private static final int j(d.a aVar, Context context) {
        return C1943o1.e(aVar.getDp(), context);
    }

    private static final int k(d.C1016d c1016d, Context context) {
        return context.getResources().getDimensionPixelSize(c1016d.a());
    }

    private static final boolean l(r8.d dVar) {
        boolean z11 = true;
        if (dVar instanceof d.a ? true : dVar instanceof d.C1016d) {
            return true;
        }
        if (!(s.e(dVar, d.b.f64816a) ? true : s.e(dVar, d.c.f64817a) ? true : s.e(dVar, d.e.f64818a)) && dVar != null) {
            z11 = false;
        }
        if (z11) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int m(a0 a0Var) {
        int i11 = a.f27752a[a0Var.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 4;
        }
        if (i11 == 3) {
            return 8;
        }
        throw new NoWhenBranchMatchedException();
    }
}
