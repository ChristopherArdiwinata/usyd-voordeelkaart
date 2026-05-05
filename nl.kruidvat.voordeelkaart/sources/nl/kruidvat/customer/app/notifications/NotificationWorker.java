package nl.kruidvat.customer.app.notifications;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.core.app.m;
import androidx.core.app.p;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.b;
import androidx.work.c;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.notifications.NotificationWorker;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import s80.d;
import s80.f;

/* JADX INFO: compiled from: NotificationWorker.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u000e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u000e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u000e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\u001d\u001a\u00060\u001aR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lnl/kruidvat/customer/app/notifications/NotificationWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Ll30/j0;", "l", "()V", "Landroidx/work/c$a;", "r", "()Landroidx/work/c$a;", "", "e", "Ll30/m;", "A", "()Ljava/lang/String;", OTUXParamsKeys.OT_UX_TITLE, "f", "z", "text", "g", "y", "group", "Lnl/kruidvat/customer/app/notifications/NotificationWorker$b;", "h", "Lnl/kruidvat/customer/app/notifications/NotificationWorker$b;", "notificationBroadcastReceiver", "i", "b", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class NotificationWorker extends Worker {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f52974j = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m title;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final m text;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final m group;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b notificationBroadcastReceiver;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.notifications.NotificationWorker$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NotificationWorker.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lnl/kruidvat/customer/app/notifications/NotificationWorker$a;", "", "<init>", "()V", "", OTUXParamsKeys.OT_UX_TITLE, "text", "group", "Landroidx/work/b;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/work/b;", "ARG_TITLE", "Ljava/lang/String;", "ARG_TEXT", "ARG_GROUP", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.work.b a(String title, String text, String group) {
            b.a aVar = new b.a();
            if (title != null) {
                aVar.g(OTUXParamsKeys.OT_UX_TITLE, title);
            }
            if (text != null) {
                aVar.g("text", text);
            }
            if (group != null) {
                aVar.g("group", group);
            }
            return aVar.a();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: NotificationWorker.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnl/kruidvat/customer/app/notifications/NotificationWorker$b;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lnl/kruidvat/customer/app/notifications/NotificationWorker;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Ll30/j0;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Context applicationContext;
            s.i(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                if (!s.e(action, "nl.kruidvat.customer.app.notifications.deleted")) {
                    action = null;
                }
                if (action == null) {
                    return;
                }
                e90.a aVar = e90.a.f25306a;
                String strA = NotificationWorker.this.A();
                if (strA == null) {
                    strA = NotificationWorker.this.z();
                }
                if (strA == null) {
                    strA = "";
                }
                aVar.a(new s80.b(strA, d.COUNTDOWN, "page"));
                if (context == null || (applicationContext = context.getApplicationContext()) == null) {
                    return;
                }
                applicationContext.unregisterReceiver(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        s.i(context, "context");
        s.i(workerParams, "workerParams");
        this.title = n.b(new z30.a() { // from class: oa0.b
            @Override // z30.a
            public final Object invoke() {
                return NotificationWorker.D(this.f57084a);
            }
        });
        this.text = n.b(new z30.a() { // from class: oa0.c
            @Override // z30.a
            public final Object invoke() {
                return NotificationWorker.C(this.f57085a);
            }
        });
        this.group = n.b(new z30.a() { // from class: oa0.d
            @Override // z30.a
            public final Object invoke() {
                return NotificationWorker.B(this.f57086a);
            }
        });
        b bVar = new b();
        this.notificationBroadcastReceiver = bVar;
        b7.a.m(b(), bVar, new IntentFilter("nl.kruidvat.customer.app.notifications.deleted"), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String B(NotificationWorker notificationWorker) {
        String strD = notificationWorker.f().d("group");
        return strD == null ? "Kruidvat" : strD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String C(NotificationWorker notificationWorker) {
        return notificationWorker.f().d("text");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String D(NotificationWorker notificationWorker) {
        return notificationWorker.f().d(OTUXParamsKeys.OT_UX_TITLE);
    }

    public final String A() {
        return (String) this.title.getValue();
    }

    @Override // androidx.work.c
    public void l() {
        b().unregisterReceiver(this.notificationBroadcastReceiver);
        super.l();
    }

    @Override // androidx.work.Worker
    public c.a r() {
        String str;
        Map map;
        Map map2;
        Map map3;
        Map map4;
        Set<String> setH = h();
        s.h(setH, "getTags(...)");
        String str2 = (String) u.r0(setH);
        if (A() == null && z() == null) {
            c.a aVarC = c.a.c();
            s.h(aVarC, "success(...)");
            return aVarC;
        }
        p pVarC = p.c(b());
        s.h(pVarC, "from(...)");
        if (pVarC.e(str2) == null && Build.VERSION.SDK_INT >= 26) {
            Map map5 = (Map) KVApp.INSTANCE.get().E(aa0.a.NotificationsChannels);
            if (map5 == null || (map3 = (Map) map5.get(y())) == null || (map4 = (Map) map3.get("name")) == null || (str = (String) map4.get(nl.kruidvat.customer.app.core.b.c())) == null) {
                str = "Kruidvat";
            }
            String str3 = (map5 == null || (map = (Map) map5.get(y())) == null || (map2 = (Map) map.get(OTUXParamsKeys.OT_UX_DESCRIPTION)) == null) ? null : (String) map2.get(nl.kruidvat.customer.app.core.b.c());
            if (str3 == null) {
                str3 = "";
            }
            oa0.a.a();
            NotificationChannel notificationChannelA = hq.d.a(str2, str, 3);
            notificationChannelA.setDescription(str3);
            pVarC.b(notificationChannelA);
        }
        Context contextB = b();
        MainTabActivity.Companion companion = MainTabActivity.INSTANCE;
        Context contextB2 = b();
        s.h(contextB2, "getApplicationContext(...)");
        PendingIntent activity = PendingIntent.getActivity(contextB, 0, MainTabActivity.Companion.b(companion, contextB2, null, null, null, A(), z(), 14, null), 67108864);
        Context contextB3 = b();
        Intent intent = new Intent();
        intent.setAction("nl.kruidvat.customer.app.notifications.deleted");
        j0 j0Var = j0.f45804a;
        Notification notificationB = new m.e(b(), str2).t(nl.kruidvat.voordeelkaart.R.drawable.logo_icon).j(A()).i(z()).r(0).h(activity).l(PendingIntent.getBroadcast(contextB3, 1, intent, 1140850688)).b();
        s.h(notificationB, "build(...)");
        if (Build.VERSION.SDK_INT < 33 || b7.a.a(b(), "android.permission.POST_NOTIFICATIONS") == 0) {
            p.c(b()).f(d40.c.INSTANCE.c(), notificationB);
        }
        e90.a aVar = e90.a.f25306a;
        String strA = A();
        if (strA == null) {
            strA = z();
        }
        aVar.a(new f(strA != null ? strA : "", d.COUNTDOWN, "page"));
        c.a aVarC2 = c.a.c();
        s.h(aVarC2, "success(...)");
        return aVarC2;
    }

    public final String y() {
        return (String) this.group.getValue();
    }

    public final String z() {
        return (String) this.text.getValue();
    }
}
