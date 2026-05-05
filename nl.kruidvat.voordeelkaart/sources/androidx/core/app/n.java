package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.m;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotificationCompatBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class n implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Notification.Builder f6399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m.e f6400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f6401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RemoteViews f6402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<Bundle> f6403f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f6404g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RemoteViews f6406i;

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class a {
        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static String e(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder g(Notification.Builder builder, boolean z11) {
            return builder.setGroupSummary(z11);
        }

        static Notification.Builder h(Notification.Builder builder, boolean z11) {
            return builder.setLocalOnly(z11);
        }

        static Notification.Builder i(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class b {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i11) {
            return builder.setColor(i11);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i11) {
            return builder.setVisibility(i11);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class c {
        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class d {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z11) {
            return builder.setAllowGeneratedReplies(z11);
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class e {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i11) {
            return builder.setBadgeIconType(i11);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z11) {
            return builder.setColorized(z11);
        }

        static Notification.Builder d(Notification.Builder builder, int i11) {
            return builder.setGroupAlertBehavior(i11);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j11) {
            return builder.setTimeoutAfter(j11);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class f {
        static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i11) {
            return builder.setSemanticAction(i11);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z11) {
            return builder.setAllowSystemGeneratedContextualActions(z11);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z11) {
            return builder.setContextual(z11);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z11) {
            return builder.setAuthenticationRequired(z11);
        }

        static Notification.Builder b(Notification.Builder builder, int i11) {
            return builder.setForegroundServiceBehavior(i11);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static final class i {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.setShortCriticalText(str);
        }
    }

    n(m.e eVar) {
        int i11;
        this.f6400c = eVar;
        Context context = eVar.f6358a;
        this.f6398a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f6399b = e.a(context, eVar.L);
        } else {
            this.f6399b = new Notification.Builder(eVar.f6358a);
        }
        Notification notification = eVar.S;
        this.f6399b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f6367j).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f6362e).setContentText(eVar.f6363f).setContentInfo(eVar.f6369l).setContentIntent(eVar.f6365h).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f6366i, (notification.flags & 128) != 0).setNumber(eVar.f6370m).setProgress(eVar.f6378u, eVar.f6379v, eVar.f6380w);
        Notification.Builder builder = this.f6399b;
        IconCompat iconCompat = eVar.f6368k;
        c.b(builder, iconCompat == null ? null : iconCompat.o(context));
        this.f6399b.setSubText(eVar.f6375r).setUsesChronometer(eVar.f6373p).setPriority(eVar.f6371n);
        m.g gVar = eVar.f6374q;
        if (gVar instanceof m.f) {
            Iterator<m.a> it = ((m.f) gVar).h().iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        } else {
            Iterator<m.a> it2 = eVar.f6359b.iterator();
            while (it2.hasNext()) {
                b(it2.next());
            }
        }
        Bundle bundle = eVar.E;
        if (bundle != null) {
            this.f6404g.putAll(bundle);
        }
        int i12 = Build.VERSION.SDK_INT;
        this.f6401d = eVar.I;
        this.f6402e = eVar.J;
        this.f6399b.setShowWhen(eVar.f6372o);
        a.h(this.f6399b, eVar.A);
        a.f(this.f6399b, eVar.f6381x);
        a.i(this.f6399b, eVar.f6383z);
        a.g(this.f6399b, eVar.f6382y);
        this.f6405h = eVar.P;
        b.b(this.f6399b, eVar.D);
        b.c(this.f6399b, eVar.F);
        b.f(this.f6399b, eVar.G);
        b.d(this.f6399b, eVar.H);
        b.e(this.f6399b, notification.sound, notification.audioAttributes);
        List listE = i12 < 28 ? e(g(eVar.f6360c), eVar.V) : eVar.V;
        if (listE != null && !listE.isEmpty()) {
            Iterator it3 = listE.iterator();
            while (it3.hasNext()) {
                b.a(this.f6399b, (String) it3.next());
            }
        }
        this.f6406i = eVar.K;
        if (eVar.f6361d.size() > 0) {
            Bundle bundle2 = eVar.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i13 = 0; i13 < eVar.f6361d.size(); i13++) {
                bundle4.putBundle(Integer.toString(i13), o.a(eVar.f6361d.get(i13)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f6404g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i14 = Build.VERSION.SDK_INT;
        Object obj = eVar.U;
        if (obj != null) {
            c.c(this.f6399b, obj);
        }
        this.f6399b.setExtras(eVar.E);
        d.e(this.f6399b, eVar.f6377t);
        RemoteViews remoteViews = eVar.I;
        if (remoteViews != null) {
            d.c(this.f6399b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.J;
        if (remoteViews2 != null) {
            d.b(this.f6399b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.K;
        if (remoteViews3 != null) {
            d.d(this.f6399b, remoteViews3);
        }
        if (i14 >= 26) {
            e.b(this.f6399b, eVar.M);
            e.e(this.f6399b, eVar.f6376s);
            e.f(this.f6399b, eVar.N);
            e.g(this.f6399b, eVar.O);
            e.d(this.f6399b, eVar.P);
            if (eVar.C) {
                e.c(this.f6399b, eVar.B);
            }
            if (!TextUtils.isEmpty(eVar.L)) {
                this.f6399b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i14 >= 28) {
            Iterator<t> it4 = eVar.f6360c.iterator();
            while (it4.hasNext()) {
                f.a(this.f6399b, it4.next().h());
            }
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 29) {
            g.a(this.f6399b, eVar.R);
            g.b(this.f6399b, m.d.a(null));
        }
        if (i15 >= 31 && (i11 = eVar.Q) != 0) {
            h.b(this.f6399b, i11);
        }
        if (i15 >= 36) {
            i.a(this.f6399b, eVar.f6364g);
        }
        if (eVar.T) {
            if (this.f6400c.f6382y) {
                this.f6405h = 2;
            } else {
                this.f6405h = 1;
            }
            this.f6399b.setVibrate(null);
            this.f6399b.setSound(null);
            int i16 = notification.defaults & (-4);
            notification.defaults = i16;
            this.f6399b.setDefaults(i16);
            if (i15 >= 26) {
                if (TextUtils.isEmpty(this.f6400c.f6381x)) {
                    a.f(this.f6399b, "silent");
                }
                e.d(this.f6399b, this.f6405h);
            }
        }
    }

    private void b(m.a aVar) {
        IconCompat iconCompatD = aVar.d();
        Notification.Action.Builder builderA = c.a(iconCompatD != null ? iconCompatD.n() : null, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : v.b(aVar.e())) {
                a.c(builderA, remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i11 = Build.VERSION.SDK_INT;
        d.a(builderA, aVar.b());
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i11 >= 28) {
            f.b(builderA, aVar.f());
        }
        if (i11 >= 29) {
            g.c(builderA, aVar.j());
        }
        if (i11 >= 31) {
            h.a(builderA, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(builderA, bundle);
        a.a(this.f6399b, a.d(builderA));
    }

    private static List<String> e(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        f2.b bVar = new f2.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List<String> g(List<t> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<t> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().g());
        }
        return arrayList;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.l
    public Notification.Builder a() {
        return this.f6399b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsF;
        RemoteViews remoteViewsD;
        m.g gVar = this.f6400c.f6374q;
        if (gVar != null) {
            gVar.b(this);
        }
        RemoteViews remoteViewsE = gVar != null ? gVar.e(this) : null;
        Notification notificationD = d();
        if (remoteViewsE != null) {
            notificationD.contentView = remoteViewsE;
        } else {
            RemoteViews remoteViews = this.f6400c.I;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (gVar != null && (remoteViewsD = gVar.d(this)) != null) {
            notificationD.bigContentView = remoteViewsD;
        }
        if (gVar != null && (remoteViewsF = this.f6400c.f6374q.f(this)) != null) {
            notificationD.headsUpContentView = remoteViewsF;
        }
        if (gVar != null && (bundleA = m.a(notificationD)) != null) {
            gVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f6399b.build();
        }
        Notification notificationBuild = this.f6399b.build();
        if (this.f6405h != 0) {
            if (a.e(notificationBuild) != null && (notificationBuild.flags & 512) != 0 && this.f6405h == 2) {
                h(notificationBuild);
            }
            if (a.e(notificationBuild) != null && (notificationBuild.flags & 512) == 0 && this.f6405h == 1) {
                h(notificationBuild);
            }
        }
        return notificationBuild;
    }

    Context f() {
        return this.f6398a;
    }
}
