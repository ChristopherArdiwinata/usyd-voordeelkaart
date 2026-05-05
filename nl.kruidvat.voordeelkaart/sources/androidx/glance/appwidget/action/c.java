package androidx.glance.appwidget.action;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import e8.LambdaAction;
import e8.d;
import e8.e;
import e8.g;
import g8.h;
import g8.i;
import g8.j;
import g8.k;
import g8.m;
import g8.n;
import g8.o;
import g8.p;
import g8.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TranslationContext;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.s;
import l30.z;
import z30.l;

/* JADX INFO: compiled from: ApplyAction.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001aI\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010 \u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lf8/m1;", "translationContext", "Landroid/widget/RemoteViews;", "rv", "Le8/a;", "action", "", "viewId", "Ll30/j0;", "a", "(Lf8/m1;Landroid/widget/RemoteViews;Le8/a;I)V", "Lkotlin/Function1;", "Le8/d;", "editParams", "mutability", "Landroid/app/PendingIntent;", "f", "(Le8/a;Lf8/m1;ILz30/l;I)Landroid/app/PendingIntent;", "Landroid/content/Intent;", "d", "(Le8/a;Lf8/m1;ILz30/l;)Landroid/content/Intent;", "Lg8/d;", "b", "(Lg8/d;)Lz30/l;", "Lg8/g;", "c", "(Lg8/g;Lf8/m1;)Landroid/content/Intent;", "Lg8/m;", "h", "(Lg8/m;Lf8/m1;)Landroid/content/Intent;", "Le8/h;", "params", "i", "(Le8/h;Lf8/m1;Le8/d;)Landroid/content/Intent;", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: ApplyAction.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Le8/d;", "params", "a", "(Le8/d;)Le8/d;"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements l<e8.d, e8.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g8.d f7310b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g8.d dVar) {
            super(1);
            this.f7310b = dVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e8.d invoke(e8.d dVar) {
            if (Build.VERSION.SDK_INT >= 31) {
                return dVar;
            }
            g gVarC = e.c(dVar);
            gVarC.d(r.a(), Boolean.valueOf(!this.f7310b.c()));
            return gVarC;
        }
    }

    public static final void a(TranslationContext translationContext, RemoteViews remoteViews, e8.a aVar, int i11) {
        Integer actionTargetId = translationContext.getActionTargetId();
        if (actionTargetId != null) {
            i11 = actionTargetId.intValue();
        }
        int i12 = i11;
        try {
            try {
                if (translationContext.getIsLazyCollectionDescendant()) {
                    Intent intentE = e(aVar, translationContext, i12, null, 8, null);
                    if (!(aVar instanceof g8.d) || Build.VERSION.SDK_INT < 31) {
                        remoteViews.setOnClickFillInIntent(i12, intentE);
                        return;
                    } else {
                        androidx.glance.appwidget.action.b.f7309a.b(remoteViews, i12, intentE);
                        return;
                    }
                }
                PendingIntent pendingIntentG = g(aVar, translationContext, i12, null, 0, 24, null);
                if (!(aVar instanceof g8.d) || Build.VERSION.SDK_INT < 31) {
                    remoteViews.setOnClickPendingIntent(i12, pendingIntentG);
                } else {
                    androidx.glance.appwidget.action.b.f7309a.a(remoteViews, i12, pendingIntentG);
                }
            } catch (Throwable th2) {
                th = th2;
                Log.e("GlanceAppWidget", "Unrecognized Action: " + aVar, th);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static final l<e8.d, e8.d> b(g8.d dVar) {
        return new a(dVar);
    }

    private static final Intent c(g8.g gVar, TranslationContext translationContext) {
        if (gVar instanceof j) {
            return new Intent().setComponent(((j) gVar).c());
        }
        if (gVar instanceof i) {
            return new Intent(translationContext.getContext(), ((i) gVar).c());
        }
        if (gVar instanceof k) {
            return ((k) gVar).c();
        }
        if (!(gVar instanceof h)) {
            throw new NoWhenBranchMatchedException();
        }
        h hVar = (h) gVar;
        return new Intent(hVar.c()).setComponent(hVar.d());
    }

    private static final Intent d(e8.a aVar, TranslationContext translationContext, int i11, l<? super e8.d, ? extends e8.d> lVar) {
        if (aVar instanceof e8.h) {
            e8.h hVar = (e8.h) aVar;
            Intent intentI = i(hVar, translationContext, lVar.invoke(hVar.getParameters()));
            if (intentI.getData() == null) {
                intentI.setData(g8.b.e(translationContext, i11, g8.c.CALLBACK, null, 8, null));
            }
            return intentI;
        }
        if (aVar instanceof m) {
            m mVar = (m) aVar;
            return g8.b.c(h(mVar, translationContext), translationContext, i11, mVar.b() ? g8.c.FOREGROUND_SERVICE : g8.c.SERVICE, null, 8, null);
        }
        if (aVar instanceof g8.g) {
            return g8.b.c(c((g8.g) aVar, translationContext), translationContext, i11, g8.c.BROADCAST, null, 8, null);
        }
        if (aVar instanceof d) {
            d dVar = (d) aVar;
            return g8.b.c(ActionCallbackBroadcastReceiver.INSTANCE.a(translationContext.getContext(), dVar.c(), translationContext.getAppWidgetId(), lVar.invoke(dVar.getParameters())), translationContext, i11, g8.c.BROADCAST, null, 8, null);
        }
        if (aVar instanceof LambdaAction) {
            if (translationContext.getActionBroadcastReceiver() != null) {
                return g8.b.c(g8.e.f31484a.a(translationContext.getActionBroadcastReceiver(), ((LambdaAction) aVar).getKey(), translationContext.getAppWidgetId()), translationContext, i11, g8.c.BROADCAST, null, 8, null);
            }
            throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
        }
        if (aVar instanceof g8.d) {
            g8.d dVar2 = (g8.d) aVar;
            return d(dVar2.d(), translationContext, i11, b(dVar2));
        }
        throw new IllegalStateException(("Cannot create fill-in Intent for action type: " + aVar).toString());
    }

    static /* synthetic */ Intent e(e8.a aVar, TranslationContext translationContext, int i11, l lVar, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            lVar = b.f7311b;
        }
        return d(aVar, translationContext, i11, lVar);
    }

    private static final PendingIntent f(e8.a aVar, TranslationContext translationContext, int i11, l<? super e8.d, ? extends e8.d> lVar, int i12) {
        if (aVar instanceof e8.h) {
            e8.h hVar = (e8.h) aVar;
            e8.d dVarInvoke = lVar.invoke(hVar.getParameters());
            Context context = translationContext.getContext();
            Intent intentI = i(hVar, translationContext, dVarInvoke);
            if (intentI.getData() == null) {
                intentI.setData(g8.b.e(translationContext, i11, g8.c.CALLBACK, null, 8, null));
            }
            j0 j0Var = j0.f45804a;
            return PendingIntent.getActivity(context, 0, intentI, i12 | 134217728, hVar.getActivityOptions());
        }
        if (aVar instanceof m) {
            m mVar = (m) aVar;
            Intent intentH = h(mVar, translationContext);
            if (intentH.getData() == null) {
                intentH.setData(g8.b.e(translationContext, i11, g8.c.CALLBACK, null, 8, null));
            }
            return (!mVar.b() || Build.VERSION.SDK_INT < 26) ? PendingIntent.getService(translationContext.getContext(), 0, intentH, i12 | 134217728) : androidx.glance.appwidget.action.a.f7308a.a(translationContext.getContext(), intentH);
        }
        if (aVar instanceof g8.g) {
            Context context2 = translationContext.getContext();
            Intent intentC = c((g8.g) aVar, translationContext);
            if (intentC.getData() == null) {
                intentC.setData(g8.b.e(translationContext, i11, g8.c.CALLBACK, null, 8, null));
            }
            j0 j0Var2 = j0.f45804a;
            return PendingIntent.getBroadcast(context2, 0, intentC, i12 | 134217728);
        }
        if (aVar instanceof d) {
            Context context3 = translationContext.getContext();
            d dVar = (d) aVar;
            Intent intentA = ActionCallbackBroadcastReceiver.INSTANCE.a(translationContext.getContext(), dVar.c(), translationContext.getAppWidgetId(), lVar.invoke(dVar.getParameters()));
            intentA.setData(g8.b.e(translationContext, i11, g8.c.CALLBACK, null, 8, null));
            j0 j0Var3 = j0.f45804a;
            return PendingIntent.getBroadcast(context3, 0, intentA, i12 | 134217728);
        }
        if (aVar instanceof LambdaAction) {
            if (translationContext.getActionBroadcastReceiver() == null) {
                throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
            }
            Context context4 = translationContext.getContext();
            LambdaAction lambdaAction = (LambdaAction) aVar;
            Intent intentA2 = g8.e.f31484a.a(translationContext.getActionBroadcastReceiver(), lambdaAction.getKey(), translationContext.getAppWidgetId());
            intentA2.setData(g8.b.d(translationContext, i11, g8.c.CALLBACK, lambdaAction.getKey()));
            j0 j0Var4 = j0.f45804a;
            return PendingIntent.getBroadcast(context4, 0, intentA2, i12 | 134217728);
        }
        if (!(aVar instanceof g8.d)) {
            throw new IllegalStateException(("Cannot create PendingIntent for action type: " + aVar).toString());
        }
        g8.d dVar2 = (g8.d) aVar;
        e8.a aVarD = dVar2.d();
        l<e8.d, e8.d> lVarB = b(dVar2);
        if (Build.VERSION.SDK_INT >= 31 && !(dVar2.d() instanceof LambdaAction)) {
            i12 = 33554432;
        }
        return f(aVarD, translationContext, i11, lVarB, i12);
    }

    static /* synthetic */ PendingIntent g(e8.a aVar, TranslationContext translationContext, int i11, l lVar, int i12, int i13, Object obj) {
        if ((i13 & 8) != 0) {
            lVar = C0086c.f7312b;
        }
        if ((i13 & 16) != 0) {
            i12 = 67108864;
        }
        return f(aVar, translationContext, i11, lVar, i12);
    }

    private static final Intent h(m mVar, TranslationContext translationContext) {
        if (mVar instanceof o) {
            return new Intent().setComponent(((o) mVar).c());
        }
        if (mVar instanceof n) {
            return new Intent(translationContext.getContext(), ((n) mVar).c());
        }
        if (mVar instanceof p) {
            return ((p) mVar).c();
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final Intent i(e8.h hVar, TranslationContext translationContext, e8.d dVar) {
        Intent intentC;
        if (hVar instanceof e8.k) {
            intentC = new Intent().setComponent(((e8.k) hVar).c());
        } else if (hVar instanceof e8.j) {
            intentC = new Intent(translationContext.getContext(), ((e8.j) hVar).c());
        } else {
            if (!(hVar instanceof g8.l)) {
                throw new IllegalStateException(("Action type not defined in app widget package: " + hVar).toString());
            }
            intentC = ((g8.l) hVar).c();
        }
        Map<d.a<? extends Object>, Object> mapA = dVar.a();
        ArrayList arrayList = new ArrayList(mapA.size());
        for (Map.Entry<d.a<? extends Object>, Object> entry : mapA.entrySet()) {
            arrayList.add(z.a(entry.getKey().getName(), entry.getValue()));
        }
        s[] sVarArr = (s[]) arrayList.toArray(new s[0]);
        intentC.putExtras(j7.c.b((s[]) Arrays.copyOf(sVarArr, sVarArr.length)));
        return intentC;
    }

    /* JADX INFO: compiled from: ApplyAction.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Le8/d;", "it", "a", "(Le8/d;)Le8/d;"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements l<e8.d, e8.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f7311b = new b();

        b() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e8.d invoke(e8.d dVar) {
            return dVar;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.action.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApplyAction.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Le8/d;", "it", "a", "(Le8/d;)Le8/d;"}, k = 3, mv = {1, 8, 0})
    static final class C0086c extends u implements l<e8.d, e8.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0086c f7312b = new C0086c();

        C0086c() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e8.d invoke(e8.d dVar) {
            return dVar;
        }
    }
}
